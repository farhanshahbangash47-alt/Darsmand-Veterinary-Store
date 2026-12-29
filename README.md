
# Assignment 4 – Advanced Android Application Development (Java + XML)
## Darsmand Veterinary Store (`com.example.drsamandveternierystore`)

A comprehensive, production-grade Android application developed in **Java and XML** for **Darsmand Veterinary Store**, implementing advanced Android architecture patterns including Offline SQLite Persistence, SharedPreferences, REST API Web Services, Embedded WebView, Google Maps Location Services, System Notifications, and Google ML Kit AI OCR Prescription Recognition.

---

## 📋 Comprehensive Assignment 4 Features

### 1. **Offline Persistence & Session Management**
* **`SessionManager.java` (SharedPreferences):** Stores user authentication tokens, active login sessions, user profiles, and app preference states locally.
* **`DatabaseHelper.java` (SQLite OpenHelper):** Full local relational database storage on device disk for offline use. Stores product inventory, codes, stock levels, prices, and sales records.
* **`ProductRepository.java`:** Data repository layer seamlessly bridging UI components with SQLite database storage.

### 2. **REST Web Services & API Integration**
* **`NetworkSyncService.java`:** Asynchronous background service utilizing multi-threading executors to make HTTP REST API calls (`HttpURLConnection`) and serialize/parse JSON responses.
* **Postman API Testing Compatible:** Formatted endpoint contracts for remote catalog synchronization and order placement.

### 3. **Embedded Mini Browser (`WebView`)**
* **`activity_webview.xml`:** Custom embedded browser with JavaScript support, progress indicator (`webProgressBar`), back button, and page reload actions.
* Loads online veterinary medicine databases, drug reference portals, and store terms directly inside the mobile app.

### 4. **Location Services & Map Integration**
* **`activity_map.xml`:** Interactive store locator displaying **Darsmand Veterinary Store HQ** coordinates (`23.8103° N, 90.4125° E`).
* Direct Google Maps Intent integration for turn-by-turn navigation and nearby veterinary clinic listings.

### 5. **Instant In-App Alerts & Notification System**
* **`NotificationHelper.java`:** Implements Android `NotificationChannel` (`pharmacy_alerts_channel`) with high-priority system bar notifications for low stock alerts, order completions, and security events.

### 6. **AI Prescription OCR Scanner (Google ML Kit)**
* **`activity_scanner.xml`:** Integrated **Google ML Kit Text Recognition (`com.google.mlkit:text-recognition:16.0.1`)**.
* Uses machine learning vision models to automatically extract text, medicine names, and dosage information from prescription photos.

---

## 📁 Complete Folder & Code Structure

```text
Drsamandveternierystore/
├── app/
│   ├── build.gradle.kts                        # Build Script & ML Kit Dependencies
│   └── src/
│       ├── main/
│       │   ├── AndroidManifest.xml             # Manifest & Permissions (Internet, Notifications)
│       │   ├── java/com/example/drsamandveternierystore/
│       │   │   ├── adapter/
│       │   │   │   └── ProductAdapter.java     # RecyclerView Adapter + Context/Popup Menus
│       │   │   ├── data/
│       │   │   │   ├── DatabaseHelper.java     # SQLite Database Helper (Offline Engine)
│       │   │   │   ├── NetworkSyncService.java # REST API Web Services Sync
│       │   │   │   ├── ProductRepository.java  # Repository Pattern Layer
│       │   │   │   └── SessionManager.java     # SharedPreferences Session Manager
│       │   │   ├── model/
│       │   │   │   └── Product.java            # Product Domain Model
│       │   │   ├── util/
│       │   │   │   └── NotificationHelper.java # System Bar Notifications Utility
│       │   │   └── MainActivity.java           # Main Navigation & Activity Controller
│       │   └── res/
│       │       ├── color/
│       │       │   └── bottom_nav_color_selector.xml
│       │       ├── drawable/                   # Vector Drawables & Pharmacy Logo
│       │       ├── layout/
│       │       │   ├── activity_dashboard.xml  # Inventory Management & Stat Cards
│       │       │   ├── activity_products.xml   # Product Catalog & Search
│       │       │   ├── activity_profile.xml    # Profile & Settings Sheet
│       │       │   ├── activity_sales.xml      # Sales Order Calculator
│       │       │   ├── activity_webview.xml    # Mini Browser Layout
│       │       │   ├── activity_map.xml        # Map & Store Locator Layout
│       │       │   ├── activity_scanner.xml    # AI Prescription Scanner Layout
│       │       │   ├── activity_main_drawer.xml# Navigation Shell Layout
│       │       │   ├── item_product.xml        # Product Card Item Layout
│       │       │   └── dialog_product.xml      # Add / Edit Product Dialog
│       │       ├── menu/                       # Options, Popup, Drawer, & Bottom Nav Menus
│       │       ├── mipmap/                     # Application Icons
│       │       └── values/                     # Colors, Strings, Dimensions, Themes
```

---

## 📡 Postman API Testing Contract Specs

### 1. **GET `/api/v1/products` (Fetch Catalog)**
* **Method:** `GET`
* **Response Payload (JSON):**
```json
{
  "status": "success",
  "code": 200,
  "products": [
    {
      "id": 101,
      "name": "Cefalexin Vet 250mg",
      "category": "Medicines",
      "salePrice": 18.50
    }
  ]
}
```

### 2. **POST `/api/v1/orders` (Sync Sales Order)**
* **Method:** `POST`
* **Request Payload (JSON):**
```json
{
  "invoiceNo": "01",
  "customerName": "City Vet Clinic",
  "totalAmount": 60.00,
  "items": [
    { "productId": 1, "qty": 30, "price": 1.00 }
  ]
}
```

---

## 🎓 Submission Document Checklist (2–3 Pages)

1. **Section 1: Code Screenshots**
   * SQLite Database Helper (`DatabaseHelper.java`).
   * REST API Web Service (`NetworkSyncService.java`).
   * Google ML Kit OCR AI integration (`MainActivity.java`).
2. **Section 2: Output Screenshots**
   * Product Catalog & Search (`activity_products.xml`).
   * Inventory Stat Dashboard (`activity_dashboard.xml`).
   * Sales Order Screen (`activity_sales.xml`).
   * Profile Screen & Bottom Navigation (`activity_profile.xml`).
   * Mini Browser (`WebView`) & Store Map Location.
   * AI Prescription Scanner Output.
3. **Section 3: GitHub Link & Repository Status**
   * Repository Link: `https://github.com/your-username/Drsamandveternierystore`

---

## 🚀 Execution Instructions

1. Open project in **Android Studio**.
2. Sync project with Gradle files.
3. Run on an Android Device / Emulator (Android 7.0 / Min SDK 24+).

# Darsmand-Veterinary-Store
Veterinary Store Android Application
