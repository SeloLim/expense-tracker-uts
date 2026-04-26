# Guide Laporan Project Expense Tracker UTS

Dokumen ini dibuat untuk membantu penyusunan laporan akademis project **Expense Tracker UTS**. Fokus dokumen ini adalah:

- menjelaskan struktur project
- menunjukkan letak kode penting
- menjelaskan fungsi tiap bagian
- membantu menyusun isi laporan per bab/subbab

Dokumen ini bukan laporan final, tetapi panduan untuk menulis laporan.

## 1. Identitas Singkat Project

### Judul Project

Expense Tracker Android App

### Deskripsi Singkat

Expense Tracker adalah aplikasi Android offline untuk mencatat pengeluaran pribadi. Aplikasi ini mendukung:

- registrasi user
- login user
- penyimpanan session login
- tambah transaksi
- edit transaksi
- hapus transaksi
- filter transaksi berdasarkan kategori
- pencarian transaksi
- perhitungan total pengeluaran

### Teknologi yang Digunakan

- Kotlin
- Android Studio
- XML Layout
- ViewBinding
- Room Database
- SharedPreferences
- RecyclerView
- Material Components

## 2. Gambaran Arsitektur Aplikasi

Secara sederhana, alur aplikasi ini adalah:

1. User membuka aplikasi
2. User login atau register
3. Session disimpan lokal
4. User masuk ke dashboard
5. User membuka daftar transaksi
6. User menambah, mengedit, menghapus, memfilter, atau mencari transaksi
7. Semua data disimpan lokal di SQLite melalui Room

### Pola Arsitektur yang Dipakai

Project ini menggunakan pendekatan sederhana berbasis:

- `Activity` sebagai pengendali layar
- `Room` sebagai lapisan database lokal
- `DAO` untuk query database
- `Entity` untuk representasi tabel
- `SharedPreferences` untuk menyimpan session login

Karena target project adalah tugas akademik, struktur dibuat mudah dipahami dan mudah dipresentasikan.

## 3. Struktur Folder Penting

### Source Code Utama

- `app/src/main/java/com/example/expense_tracker_uts`

### Resource UI

- `app/src/main/res/layout`
- `app/src/main/res/values`
- `app/src/main/res/drawable`

### Test

- `app/src/test/java/com/example/expense_tracker_uts`

## 4. Penjelasan Bagian Kode

## 4.1 Data Layer

Bagian ini berisi definisi tabel, query, dan inisialisasi database.

### Entity User

File:

- `app/src/main/java/com/example/expense_tracker_uts/data/entity/User092Entity.kt`

Fungsi:

- merepresentasikan tabel `user_092`
- menyimpan data user
- kolom utama:
  - `id`
  - `username`
  - `password`

### Entity Transaction

File:

- `app/src/main/java/com/example/expense_tracker_uts/data/entity/Transaction092Entity.kt`

Fungsi:

- merepresentasikan tabel `transaction_092`
- menyimpan data transaksi pengeluaran
- kolom utama:
  - `id`
  - `user_id`
  - `kategori`
  - `nominal`
  - `keterangan`
  - `tanggal`

Catatan akademis:

- `user_id` menjadi foreign key yang menghubungkan transaksi dengan user
- relasi ini memastikan data transaksi hanya terkait ke user tertentu

### DAO User

File:

- `app/src/main/java/com/example/expense_tracker_uts/data/dao/User092Dao.kt`

Fungsi:

- insert user saat register
- cek apakah username sudah ada
- validasi login dengan username dan password

### DAO Transaction

File:

- `app/src/main/java/com/example/expense_tracker_uts/data/dao/Transaction092Dao.kt`

Fungsi:

- tambah transaksi
- update transaksi
- hapus transaksi
- ambil daftar transaksi berdasarkan user login
- filter berdasarkan kategori
- search berdasarkan kategori atau keterangan
- hitung total pengeluaran user

### Database Utama

File:

- `app/src/main/java/com/example/expense_tracker_uts/data/AppDatabase092.kt`

Fungsi:

- mendaftarkan semua entity
- menyediakan akses ke DAO
- membuat database SQLite lokal
- nama file database lokal:
  - `expense_tracker_092.db`

## 4.2 Session Management

File:

- `app/src/main/java/com/example/expense_tracker_uts/session/SessionManager092.kt`

Fungsi:

- menyimpan `user_id` user yang login
- menyimpan username user yang login
- mengecek apakah session masih aktif
- menghapus session saat logout

Penjelasan akademis:

Bagian ini menggunakan `SharedPreferences`, yaitu penyimpanan lokal sederhana untuk data kecil seperti status login.

## 4.3 Validasi dan Utilitas

### Validasi Form

File:

- `app/src/main/java/com/example/expense_tracker_uts/ui/ValidationUtils092.kt`

Fungsi:

- validasi form login
- validasi form register
- validasi form transaksi

Contoh validasi:

- username tidak boleh kosong
- password minimal 6 karakter
- nominal harus angka dan lebih dari 0
- tanggal wajib diisi

### Util UI

File:

- `app/src/main/java/com/example/expense_tracker_uts/ui/UiUtils092.kt`

Fungsi:

- format nominal ke bentuk rupiah
- format tanggal untuk penyimpanan
- format tanggal untuk tampilan

## 4.4 Layer Antarmuka / Activity

Bagian ini adalah inti interaksi user dengan aplikasi.

### LoginActivity

File:

- `app/src/main/java/com/example/expense_tracker_uts/ui/auth/LoginActivity.kt`

Fungsi:

- menampilkan form login
- validasi input login
- memeriksa data login ke Room Database
- menyimpan session jika login berhasil
- redirect ke dashboard

### RegisterActivity

File:

- `app/src/main/java/com/example/expense_tracker_uts/ui/auth/RegisterActivity.kt`

Fungsi:

- menampilkan form registrasi
- validasi username dan password
- memastikan username unik
- menyimpan user baru ke database

### DashboardActivity

File:

- `app/src/main/java/com/example/expense_tracker_uts/ui/dashboard/DashboardActivity.kt`

Fungsi:

- menampilkan sapaan user login
- menampilkan total pengeluaran
- menampilkan jumlah transaksi
- tombol ke daftar transaksi
- tombol logout

### TransactionListActivity

File:

- `app/src/main/java/com/example/expense_tracker_uts/ui/transaction/TransactionListActivity.kt`

Fungsi:

- menampilkan semua transaksi milik user login
- menampilkan total transaksi hasil filter
- menampilkan filter kategori
- menampilkan search
- membuka form tambah transaksi
- membuka edit transaksi
- menghapus transaksi

### TransactionFormActivity

File:

- `app/src/main/java/com/example/expense_tracker_uts/ui/transaction/TransactionFormActivity.kt`

Fungsi:

- dipakai untuk tambah transaksi
- dipakai juga untuk edit transaksi
- validasi nominal, keterangan, dan tanggal
- menyimpan perubahan ke database

## 4.5 Adapter dan Komponen Pendukung

### Adapter RecyclerView

File:

- `app/src/main/java/com/example/expense_tracker_uts/ui/transaction/Transaction092Adapter.kt`

Fungsi:

- menghubungkan data transaksi ke tampilan list
- menampilkan item transaksi pada `RecyclerView`
- menyediakan aksi edit dan hapus di tiap item

### Daftar Kategori

File:

- `app/src/main/java/com/example/expense_tracker_uts/ui/transaction/ExpenseCategories092.kt`

Fungsi:

- menyimpan daftar kategori default
- dipakai pada spinner form transaksi dan filter transaksi

### Listener Spinner

File:

- `app/src/main/java/com/example/expense_tracker_uts/ui/transaction/SimpleItemSelectedListener092.kt`

Fungsi:

- membantu mendeteksi saat user memilih kategori di spinner

## 5. Penjelasan Resource UI

## 5.1 Layout XML

Folder:

- `app/src/main/res/layout`

File penting:

- `activity_login.xml`
- `activity_register.xml`
- `activity_dashboard.xml`
- `activity_transaction_list.xml`
- `activity_transaction_form.xml`
- `item_transaction_092.xml`

Fungsi:

- mendefinisikan tampilan layar aplikasi
- memisahkan tampilan dari logic Kotlin

### Penjelasan per Layout

`activity_login.xml`

- form login
- tombol login
- link ke register

`activity_register.xml`

- form registrasi
- input username, password, konfirmasi password

`activity_dashboard.xml`

- sapaan user
- total pengeluaran
- jumlah transaksi
- tombol navigasi ke list transaksi
- tombol logout

`activity_transaction_list.xml`

- spinner filter kategori
- search bar
- `RecyclerView`
- tombol tambah transaksi

`activity_transaction_form.xml`

- spinner kategori
- input nominal
- input keterangan
- input tanggal
- tombol simpan

`item_transaction_092.xml`

- tampilan satu item transaksi di list
- menampilkan kategori, nominal, tanggal, keterangan
- tombol edit dan hapus

## 5.2 Values

Folder:

- `app/src/main/res/values`

File penting:

- `strings.xml`
- `colors.xml`
- `themes.xml`

Fungsi:

- `strings.xml` menyimpan teks aplikasi
- `colors.xml` menyimpan warna
- `themes.xml` menyimpan tema visual aplikasi

## 6. Alur Fungsional Sistem

Bagian ini bisa langsung dipakai di laporan sebagai penjelasan alur sistem.

### Alur Register

1. User membuka halaman register
2. User mengisi username, password, dan konfirmasi password
3. Sistem memvalidasi input
4. Sistem mengecek apakah username sudah digunakan
5. Jika valid, data user disimpan ke tabel `user_092`

### Alur Login

1. User membuka halaman login
2. User mengisi username dan password
3. Sistem memvalidasi input
4. Sistem mencocokkan data ke tabel `user_092`
5. Jika berhasil, session disimpan di `SharedPreferences`
6. User diarahkan ke dashboard

### Alur Tambah Transaksi

1. User membuka halaman daftar transaksi
2. User menekan tombol tambah transaksi
3. User mengisi kategori, nominal, keterangan, dan tanggal
4. Sistem memvalidasi form
5. Data disimpan ke tabel `transaction_092`

### Alur Edit Transaksi

1. User memilih tombol edit pada item transaksi
2. Data lama ditampilkan di form
3. User mengubah data
4. Sistem menyimpan perubahan ke database

### Alur Hapus Transaksi

1. User menekan tombol hapus
2. Sistem menampilkan konfirmasi
3. Jika disetujui, data dihapus dari database

### Alur Filter dan Search

1. User memilih kategori atau mengetik kata kunci
2. Sistem menjalankan query transaksi berdasarkan:
   - `user_id`
   - kategori
   - keterangan
3. Hasil ditampilkan di `RecyclerView`

## 7. Hubungan Project dengan PRD

Bagian ini cocok dipakai untuk bab analisis implementasi terhadap kebutuhan sistem.

### Fitur Wajib yang Sudah Diimplementasikan

- register user
- login user
- session login
- logout
- dashboard
- daftar transaksi
- tambah transaksi
- edit transaksi
- hapus transaksi
- validasi form
- isolasi transaksi per user

### Fitur Bonus yang Sudah Diimplementasikan

- filter kategori
- search kategori atau keterangan
- total pengeluaran
- ViewBinding

## 8. Pengujian

### Test Unit

File:

- `app/src/test/java/com/example/expense_tracker_uts/ValidationUtils092Test.kt`

Fungsi:

- menguji validasi register
- menguji validasi login
- menguji validasi transaksi

### Contoh Hal yang Diuji

- password kurang dari 6 karakter ditolak
- login tanpa username ditolak
- nominal 0 ditolak
- input transaksi valid diterima

### Build Verification

Project sudah berhasil diuji dengan command:

```powershell
.\gradlew.bat testDebugUnitTest
```

## 9. Contoh Struktur Penulisan Laporan

Berikut contoh struktur laporan yang bisa dipakai.

### BAB 1 Pendahuluan

Isi yang bisa ditulis:

- latar belakang kebutuhan pencatatan pengeluaran
- rumusan masalah
- tujuan pembuatan aplikasi
- manfaat aplikasi

### BAB 2 Landasan Teori

Isi yang bisa ditulis:

- pengertian aplikasi mobile
- pengertian Android
- pengertian Kotlin
- pengertian Room Database
- pengertian SQLite
- pengertian SharedPreferences
- pengertian RecyclerView

### BAB 3 Analisis dan Perancangan Sistem

Isi yang bisa ditulis:

- kebutuhan fungsional
- kebutuhan non-fungsional
- alur sistem
- struktur database
- desain navigasi
- desain layar

Bagian yang sangat cocok diambil dari project:

- entity user dan transaction
- relasi tabel
- flow login sampai transaksi

### BAB 4 Implementasi Sistem

Isi yang bisa ditulis:

- implementasi tampilan login
- implementasi tampilan register
- implementasi dashboard
- implementasi list transaksi
- implementasi form transaksi
- implementasi database Room
- implementasi session login

Pada bab ini, teman Anda bisa mengutip file-file utama yang dijelaskan pada dokumen ini.

### BAB 5 Pengujian dan Pembahasan

Isi yang bisa ditulis:

- skenario pengujian login
- skenario pengujian register
- skenario pengujian tambah/edit/hapus transaksi
- pengujian filter dan search
- pembahasan hasil

### BAB 6 Penutup

Isi yang bisa ditulis:

- kesimpulan
- saran pengembangan

## 10. Contoh Kalimat Akademis yang Bisa Dipakai

### Untuk Database

"Aplikasi ini menggunakan Room Database sebagai lapisan abstraksi di atas SQLite untuk mempermudah pengelolaan data lokal pada perangkat Android."

### Untuk Session

"Mekanisme session login diimplementasikan menggunakan SharedPreferences untuk menyimpan identitas user yang sedang aktif tanpa membutuhkan koneksi internet."

### Untuk Isolasi Data

"Setiap data transaksi dihubungkan dengan `user_id` sehingga transaksi yang ditampilkan hanya milik user yang sedang login."

### Untuk UI

"Antarmuka aplikasi dibangun menggunakan XML Layout dan dihubungkan ke kode Kotlin melalui ViewBinding agar akses komponen UI menjadi lebih aman dan terstruktur."

## 11. Hal yang Sebaiknya Masuk ke Screenshot Laporan

Teman Anda sebaiknya mengambil screenshot:

- halaman login
- halaman register
- dashboard
- daftar transaksi
- form tambah transaksi
- hasil filter transaksi
- dialog hapus transaksi

Kalau perlu, tambahkan juga screenshot:

- struktur tabel database di Room/Database Inspector
- hasil test / build berhasil

## 12. Catatan Penting untuk Penulisan Laporan

- Gunakan istilah yang konsisten: user, transaksi, kategori, nominal, session.
- Jelaskan bahwa database bersifat lokal/offline.
- Jelaskan bahwa project menggunakan 2 tabel utama sesuai PRD.
- Jelaskan bahwa suffix `092` dipakai untuk memenuhi aturan identitas tugas.
- Jika suffix diganti nanti, sesuaikan seluruh penyebutan pada laporan.

## 13. Ringkasan Inti untuk Presenter

Kalau teman Anda perlu versi singkat saat presentasi, inti penjelasannya adalah:

- aplikasi ini adalah expense tracker offline berbasis Android
- login dan register disimpan di Room Database
- session login disimpan di SharedPreferences
- transaksi hanya muncul sesuai user yang login
- fitur utama mencakup CRUD transaksi, filter, search, dan total pengeluaran
- struktur project dipisahkan menjadi data layer, session layer, dan UI layer
