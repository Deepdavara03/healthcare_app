# 24*7 Healthcare Android Application (Enterprise & Academic Edition)

A native Android Healthcare application developed in **Java** and **SQLite**, inspired by the architecture featured in the Nilesh Technology tutorial ([YouTube: 9CkpMm-n5iA](https://www.youtube.com/watch?v=9CkpMm-n5iA)) and upgraded to an **academic-grade M.Sc. IT Semester 9 Project standard**.

---

## 🚀 Key Architectural & Security Upgrades

| Feature | Original Tutorial Standard | Upgraded Enterprise Standard |
| :--- | :--- | :--- |
| **Password Storage** | Plain-text in SQLite | **SHA-256 Cryptographic Hashing** via `PasswordUtils` |
| **Data Parsing** | Raw string concatenation with `$` (`split("\\$")`) | **Type-Safe OOP Model Classes** (`CartItem`, `OrderModel`, `DoctorModel`, `MedicineModel`, `LabTestModel`) |
| **List Components** | Deprecated `ListView` + `SimpleAdapter` | High-performance **`RecyclerView` + `ViewHolder`** pattern |
| **Search & Filtering** | None | Real-time **`SearchView` filtering** in Doctor & Medicine directories |
| **Cart Management** | Fixed quantity = 1, clear-only | **Quantity controls (`+` / `-`)** & individual item deletion |
| **Session Control** | Always prompts login | **Auto-Login** session verification on app startup |
| **Pickers** | Deprecated `THEME_HOLO_LIGHT` | Modern Android **Material Date/Time Pickers** |
| **Order Status** | Unchangeable static text | **Live Status Tracking** (`CONFIRMED`, `CANCELLED`) with cancellation dialog |
| **Admin View** | Not implemented | **Admin & Doctor Portal** with metrics and cross-user order monitoring |

---

## 🛠️ Technology Stack

* **Programming Language:** Java (`JDK 8+` / `JDK 17`)
* **Platform:** Native Android SDK (`compileSdk 34`, `minSdk 21`, `targetSdk 34`)
* **IDE:** Android Studio (Ladybug / Koala / Hedgehog or newer)
* **Local Database:** SQLite via native Android `SQLiteOpenHelper`
* **Session Management:** `SharedPreferences`
* **UI & Layouts:** Android XML (`CardView`, `RecyclerView`, Material Dialogs, and custom vector drawables)
* **Build System:** Gradle (AGP 8.2.0)

---

## 📂 Project Structure

```text
app/src/main/
├── java/com/example/healthcare/
│   ├── adapter/
│   │   ├── ArticleAdapter.java         # RecyclerView adapter for health articles
│   │   ├── CartAdapter.java            # Cart adapter with quantity & delete callbacks
│   │   ├── DoctorAdapter.java          # Doctor listing adapter
│   │   ├── LabTestAdapter.java         # Diagnostic package adapter
│   │   ├── MedicineAdapter.java        # Filterable medicine catalog adapter
│   │   └── OrderAdapter.java           # Order history adapter with cancellation support
│   ├── model/
│   │   ├── CartItem.java               # Cart data model with subtotal calculation
│   │   ├── DoctorModel.java            # Doctor profile data model
│   │   ├── HealthArticleModel.java     # Health article data model
│   │   ├── LabTestModel.java           # Diagnostic test package model
│   │   ├── MedicineModel.java          # Medicine catalog model
│   │   └── OrderModel.java             # Order & appointment data model
│   ├── util/
│   │   └── PasswordUtils.java          # SHA-256 cryptographic hashing utility
│   ├── AdminActivity.java              # Admin & Doctor portal with live metrics
│   ├── BookAppointmentActivity.java    # Interactive appointment scheduling
│   ├── BuyMedicineActivity.java        # Medicine browsing with live search filter
│   ├── BuyMedicineBookActivity.java    # Medicine shipping address checkout
│   ├── BuyMedicineDetailsActivity.java # Dosage & indication viewer
│   ├── CartBuyMedicineActivity.java    # Medicine cart with delivery scheduler
│   ├── CartLabActivity.java            # Lab test cart with specimen collection scheduler
│   ├── Database.java                   # SQLiteOpenHelper with typed CRUD operations
│   ├── DoctorDetailsActivity.java      # Doctor directory with live search filter
│   ├── FindDoctorActivity.java         # Specialty category selection
│   ├── HealthArticlesActivity.java     # Wellness guide catalog
│   ├── HealthArticlesDetailsActivity.java # Full article reader
│   ├── HomeActivity.java               # Dashboard with 7 functional modules
│   ├── LabTestActivity.java            # Diagnostic package browsing
│   ├── LabTestBookActivity.java        # Lab test checkout
│   ├── LabTestDetailsActivity.java     # Package test inclusion viewer
│   ├── LoginActivity.java              # Authentication with Auto-Login check
│   ├── OrderDetailsActivity.java       # User order history with cancellation
│   └── RegisterActivity.java           # Registration with email regex & password rules
└── res/
    ├── drawable/                       # Vector assets, gradient buttons & badges
    ├── layout/                         # Modern XML layouts with RecyclerView & CardViews
    └── values/                         # Colors, strings, and Material theme definitions
```

---

## 🗄️ Database Architecture (`Database.java`)

* **Database File:** `healthcare.db` (Schema Version: `2`)
* **Tables:**
  1. **`users`**:
     * `id INTEGER PRIMARY KEY AUTOINCREMENT`
     * `username TEXT UNIQUE`
     * `email TEXT`
     * `password TEXT` (SHA-256 hash)
     * `role TEXT DEFAULT 'patient'`
  2. **`cart`**:
     * `id INTEGER PRIMARY KEY AUTOINCREMENT`
     * `username TEXT`
     * `product TEXT`
     * `price REAL`
     * `quantity INTEGER DEFAULT 1`
     * `otype TEXT` (`lab` or `medicine`)
  3. **`orderplace`**:
     * `id INTEGER PRIMARY KEY AUTOINCREMENT`
     * `username TEXT`
     * `fullname TEXT`
     * `address TEXT`
     * `contactno TEXT`
     * `pincode INTEGER`
     * `date TEXT`
     * `time TEXT`
     * `amount REAL`
     * `otype TEXT` (`appointment`, `lab`, or `medicine`)
     * `status TEXT DEFAULT 'CONFIRMED'` (`CONFIRMED`, `CANCELLED`, `COMPLETED`)

---

## 📱 Features Walkthrough

### 1. Authentication & Security
* **Auto-Login:** If a user session is active in `SharedPreferences`, the app opens straight to `HomeActivity`.
* **Registration:** Validates standard email patterns (`Patterns.EMAIL_ADDRESS`), minimum 8-character password with letters, numbers, and symbols. Passwords are encrypted with SHA-256 before insertion.

### 2. Main Dashboard
* Access 7 integrated portals: **Lab Test**, **Buy Medicine**, **Find Doctor**, **Health Articles**, **My Orders**, **Admin & Doctor Portal**, and **Log Out**.

### 3. Doctor Consultation & Appointments
* Browse 5 specialties: Family Physicians, Dieticians, Dentists, Surgeons, and Cardiologists.
* **Instant Search:** Filter doctors by name or clinic location.
* **Appointment Scheduling:** Select date and time using standard modern Android date/time pickers. Prevents double-booking slots.

### 4. Online Pharmacy
* Browse pharmaceuticals with detailed indications.
* **Live Search Filter:** Search medicines by brand name or condition.
* **Smart Cart:** Adjust order quantities (`+` / `-`), remove items, and select delivery date.

### 5. Diagnostic Laboratory Packages
* Browse packages: Full Body Checkup, Blood Glucose Fasting, COVID-19 IgG, Thyroid Profile, Immunity Check.
* Book home sample collection date and time.

### 6. Order Tracking & Cancellation
* View booking history with status badges (`CONFIRMED` in green, `CANCELLED` in red).
* Patients can cancel any active booking directly with an interactive confirmation dialog.

### 7. Hospital Admin & Doctor Portal
* Designed for academic evaluation to showcase the administrative perspective:
  * Metric summary cards for **Total Orders**, **Active Appointments**, and **Medicine Orders**.
  * Filter bookings across all patients by category (`All`, `Doctors`, `Lab`, `Meds`).
  * Administrative booking cancellation authority.

---

## 🚀 How to Open and Run in Android Studio

1. Open **Android Studio**.
2. Select **File > Open...** and navigate to:
   ```text
   AntiGravityProject
   ```
3. Wait for Gradle sync to complete.
4. Select an Android Emulator (API 24 to 34) or a physical Android phone.
5. Click **Run** (`Shift + F10`).
