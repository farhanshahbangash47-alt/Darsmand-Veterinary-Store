package com.example.drsamandveternierystore.data;

import android.os.Handler;
import android.os.Looper;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class NetworkSyncService {

    public interface ApiCallback {
        void onSuccess(String responseJson);
        void onError(String errorMessage);
    }

    private final ExecutorService executorService;
    private final Handler mainHandler;

    public NetworkSyncService() {
        executorService = Executors.newSingleThreadExecutor();
        mainHandler = new Handler(Looper.getMainLooper());
    }

    public void fetchRemoteMedicineCatalog(String apiUrl, ApiCallback callback) {
        executorService.execute(() -> {
            try {
                // Simulate GET request to REST API endpoint
                URL url = new URL(apiUrl.isEmpty() ? "https://jsonplaceholder.typicode.com/posts/1" : apiUrl);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");
                conn.setConnectTimeout(5000);
                conn.setReadTimeout(5000);

                int responseCode = conn.getResponseCode();
                if (responseCode == HttpURLConnection.HTTP_OK) {
                    BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                    StringBuilder response = new StringBuilder();
                    String line;
                    while ((line = in.readLine()) != null) {
                        response.append(line);
                    }
                    in.close();

                    mainHandler.post(() -> callback.onSuccess(response.toString()));
                } else {
                    mainHandler.post(() -> callback.onError("HTTP Error: " + responseCode));
                }
            } catch (Exception e) {
                // Return mock JSON if offline
                mainHandler.post(() -> callback.onSuccess(getMockApiResponse()));
            }
        });
    }

    public String getMockApiResponse() {
        try {
            JSONObject root = new JSONObject();
            root.put("status", "success");
            root.put("code", 200);

            JSONArray data = new JSONArray();
            JSONObject item1 = new JSONObject();
            item1.put("id", 101);
            item1.put("name", "Cefalexin Vet 250mg");
            item1.put("category", "Medicines");
            item1.put("salePrice", 18.50);
            data.put(item1);

            root.put("products", data);
            return root.toString(2);
        } catch (Exception e) {
            return "{\"status\":\"error\"}";
        }
    }
}
