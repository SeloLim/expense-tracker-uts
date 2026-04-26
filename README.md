# Expense Tracker UTS

Aplikasi Android offline untuk mencatat pengeluaran pribadi dengan fitur:

- Register
- Login
- Session login dengan `SharedPreferences`
- Dashboard total pengeluaran
- CRUD transaksi
- Filter kategori
- Search transaksi
- Isolasi data per user

Tech stack utama:

- Kotlin
- XML Layout + ViewBinding
- Room Database
- RecyclerView
- Material Components

## Struktur Singkat

- `app/src/main/java/com/example/expense_tracker_uts/data`
  Lapisan database, entity, dan DAO.
- `app/src/main/java/com/example/expense_tracker_uts/session`
  Session login.
- `app/src/main/java/com/example/expense_tracker_uts/ui`
  Activity, adapter, validasi, dan util UI.
- `app/src/main/res/layout`
  XML layout semua layar.

## Cara Menjalankan Project

### Kebutuhan

Yang perlu diinstall di komputer:

- Android Studio
- Android SDK
- JDK

Paling gampang: install Android Studio versi terbaru. Biasanya JDK sudah ikut dibawa oleh Android Studio.

### Jalankan via Android Studio

1. Clone repository ini.
2. Buka folder project di Android Studio.
3. Tunggu `Gradle Sync` selesai.
4. Kalau Android Studio minta download dependency atau Android SDK, klik `Accept` / `Install`.
5. Jalankan app ke emulator atau device Android.

### Jalankan via Terminal

Windows:

```powershell
.\gradlew.bat testDebugUnitTest
.\gradlew.bat assembleDebug
```

macOS / Linux:

```bash
./gradlew testDebugUnitTest
./gradlew assembleDebug
```

Catatan:

- Jika menjalankan via terminal, `JAVA_HOME` harus terpasang benar.
- File `local.properties` tidak perlu di-commit. File itu otomatis lokal untuk masing-masing komputer.

## Kalau Teman Pull dari GitHub, Apa yang Harus Dilakukan?

Biasanya cukup:

1. `git pull` atau clone repo
2. buka project di Android Studio
3. tunggu `Gradle Sync`
4. jalankan app

Tidak ada step manual seperti `npm install`.

Yang paling mirip dengan `npm install` di Android adalah `Gradle Sync`, karena di situ dependency akan di-resolve dan di-download otomatis.

## Catatan Build System

Project ini memakai Android Gradle Plugin `9.1.1`.

Agar `Room + Kotlin` tetap lancar dengan setup project saat ini, ada compatibility flag sementara di [gradle.properties](/D:/Mobile%20App/expense-tracker-uts/gradle.properties):

- `android.builtInKotlin=false`
- `android.newDsl=false`

Ini aman untuk development tugas dan build project saat ini sudah berhasil.

## Cara Ganti Suffix `092`

PRD meminta semua nama penting menyertakan 3 digit identitas. Saat ini project memakai `092`.

Kalau mau ganti misalnya ke `123`, jangan ubah folder `build/`. Ubah hanya source code di `app/src/...`.

### Paling Aman

Gunakan Android Studio:

1. buka `Find in Files`
2. cari `092`
3. batasi pencarian ke folder `app/src`
4. ganti bertahap sambil review

Kalau rename nama file / class, lebih aman pakai `Refactor > Rename` di Android Studio supaya import ikut menyesuaikan.

### Yang Wajib Diganti

#### 1. Nama tabel Room

File:

- [User092Entity.kt](/D:/Mobile%20App/expense-tracker-uts/app/src/main/java/com/example/expense_tracker_uts/data/entity/User092Entity.kt)
- [Transaction092Entity.kt](/D:/Mobile%20App/expense-tracker-uts/app/src/main/java/com/example/expense_tracker_uts/data/entity/Transaction092Entity.kt)

Ubah:

- `user_092` -> `user_123`
- `transaction_092` -> `transaction_123`

#### 2. Nama Entity

File:

- [User092Entity.kt](/D:/Mobile%20App/expense-tracker-uts/app/src/main/java/com/example/expense_tracker_uts/data/entity/User092Entity.kt)
- [Transaction092Entity.kt](/D:/Mobile%20App/expense-tracker-uts/app/src/main/java/com/example/expense_tracker_uts/data/entity/Transaction092Entity.kt)

Ubah nama class:

- `User092Entity` -> `User123Entity`
- `Transaction092Entity` -> `Transaction123Entity`

#### 3. Nama DAO

File:

- [User092Dao.kt](/D:/Mobile%20App/expense-tracker-uts/app/src/main/java/com/example/expense_tracker_uts/data/dao/User092Dao.kt)
- [Transaction092Dao.kt](/D:/Mobile%20App/expense-tracker-uts/app/src/main/java/com/example/expense_tracker_uts/data/dao/Transaction092Dao.kt)

Ubah nama interface:

- `User092Dao` -> `User123Dao`
- `Transaction092Dao` -> `Transaction123Dao`

Sekalian ubah query yang masih memakai:

- `user_092`
- `transaction_092`

#### 4. Nama database class dan nama file DB

File:

- [AppDatabase092.kt](/D:/Mobile%20App/expense-tracker-uts/app/src/main/java/com/example/expense_tracker_uts/data/AppDatabase092.kt)

Ubah:

- `AppDatabase092` -> `AppDatabase123`
- `expense_tracker_092.db` -> `expense_tracker_123.db`
- `user092Dao()` -> `user123Dao()`
- `transaction092Dao()` -> `transaction123Dao()`

#### 5. Session manager

File:

- [SessionManager092.kt](/D:/Mobile%20App/expense-tracker-uts/app/src/main/java/com/example/expense_tracker_uts/session/SessionManager092.kt)

Ubah:

- `SessionManager092` -> `SessionManager123`
- `expense_tracker_092_session` -> `expense_tracker_123_session`

`session_user_id` dan `session_username` boleh tetap, karena itu key session umum. Tidak wajib mengandung 3 digit.

#### 6. Helper / util / adapter / listener yang masih pakai suffix

File:

- [ValidationUtils092.kt](/D:/Mobile%20App/expense-tracker-uts/app/src/main/java/com/example/expense_tracker_uts/ui/ValidationUtils092.kt)
- [UiUtils092.kt](/D:/Mobile%20App/expense-tracker-uts/app/src/main/java/com/example/expense_tracker_uts/ui/UiUtils092.kt)
- [ExpenseCategories092.kt](/D:/Mobile%20App/expense-tracker-uts/app/src/main/java/com/example/expense_tracker_uts/ui/transaction/ExpenseCategories092.kt)
- [Transaction092Adapter.kt](/D:/Mobile%20App/expense-tracker-uts/app/src/main/java/com/example/expense_tracker_uts/ui/transaction/Transaction092Adapter.kt)
- [SimpleItemSelectedListener092.kt](/D:/Mobile%20App/expense-tracker-uts/app/src/main/java/com/example/expense_tracker_uts/ui/transaction/SimpleItemSelectedListener092.kt)

Ubah nama class supaya konsisten ke suffix baru.

#### 7. Semua referensi pemakaian class-class di Activity

File:

- [LoginActivity.kt](/D:/Mobile%20App/expense-tracker-uts/app/src/main/java/com/example/expense_tracker_uts/ui/auth/LoginActivity.kt)
- [RegisterActivity.kt](/D:/Mobile%20App/expense-tracker-uts/app/src/main/java/com/example/expense_tracker_uts/ui/auth/RegisterActivity.kt)
- [DashboardActivity.kt](/D:/Mobile%20App/expense-tracker-uts/app/src/main/java/com/example/expense_tracker_uts/ui/dashboard/DashboardActivity.kt)
- [TransactionListActivity.kt](/D:/Mobile%20App/expense-tracker-uts/app/src/main/java/com/example/expense_tracker_uts/ui/transaction/TransactionListActivity.kt)
- [TransactionFormActivity.kt](/D:/Mobile%20App/expense-tracker-uts/app/src/main/java/com/example/expense_tracker_uts/ui/transaction/TransactionFormActivity.kt)

Contoh:

- `AppDatabase092` -> `AppDatabase123`
- `SessionManager092` -> `SessionManager123`
- `ValidationUtils092` -> `ValidationUtils123`
- `UiUtils092` -> `UiUtils123`
- `Transaction092Entity` -> `Transaction123Entity`

#### 8. Nama file layout item adapter

File:

- [item_transaction_092.xml](/D:/Mobile%20App/expense-tracker-uts/app/src/main/res/layout/item_transaction_092.xml)

Ubah jadi:

- `item_transaction_123.xml`

Lalu sesuaikan generated binding usage:

- `ItemTransaction092Binding` -> `ItemTransaction123Binding`

Ini akan mengikuti otomatis kalau file layout direname dan project di-sync ulang.

#### 9. Unit test

File:

- [ValidationUtils092Test.kt](/D:/Mobile%20App/expense-tracker-uts/app/src/test/java/com/example/expense_tracker_uts/ValidationUtils092Test.kt)

Ubah:

- `ValidationUtils092Test` -> `ValidationUtils123Test`
- referensi `ValidationUtils092` -> `ValidationUtils123`

### Yang Opsional Diganti

#### App name

File:

- [strings.xml](/D:/Mobile%20App/expense-tracker-uts/app/src/main/res/values/strings.xml)

Ubah:

- `Expense Tracker 092` -> sesuai nama yang diinginkan

#### Contoh data test

Di test ada username contoh:

- `alex092`

Ini tidak wajib diganti, tapi boleh supaya konsisten.

## Setelah Ganti `092`, Lakukan Ini

1. Sync project di Android Studio
2. Build ulang project
3. Jalankan test

Perintah:

```powershell
.\gradlew.bat testDebugUnitTest
.\gradlew.bat assembleDebug
```

Kalau ada error setelah rename, biasanya penyebabnya salah satu dari ini:

- ada import lama yang belum ikut berubah
- ada nama file class yang belum di-rename
- ada query Room yang masih memakai `user_092` atau `transaction_092`
- ada binding layout lama yang masih tertinggal

## File yang Tidak Perlu Diubah Manual

- `local.properties`
- `.gradle/`
- `build/`
- `app/build/`

Folder dan file di atas adalah file lokal atau hasil generate.

## Verifikasi yang Sudah Pernah Jalan

Build dan test unit sudah berhasil dengan:

```powershell
.\gradlew.bat testDebugUnitTest
```

## Saran untuk GitHub

Pastikan yang di-push:

- source code
- `gradlew`
- `gradlew.bat`
- folder `gradle/wrapper`
- file Gradle config

Jangan push:

- `local.properties`
- folder `build`
- folder `.gradle`

`.gitignore` project ini sudah mengarah ke pola tersebut.
