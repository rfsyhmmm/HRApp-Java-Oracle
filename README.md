# HRApp — Human Resources API (Java OOP Case Study)

Proyek latihan pemrograman berorientasi objek (OOP) menggunakan **Java** untuk membangun API sederhana sistem *Human Resources* (HR). Aplikasi ini memodelkan hubungan antara departemen (`Department`) dan karyawan (`Employee`), serta menguji seluruh fungsionalitasnya melalui kelas utama (`HrApp`).

## UML Class Diagram

![UML Class Diagram](docs/uml-hrapp.png)

## Ketentuan & Spesifikasi Studi Kasus

Studi kasus ini bertujuan melatih perancangan kelas, enkapsulasi, penggunaan *constructor*, pengelolaan array objek, serta pengujian metode secara aman tanpa menyebabkan program *crash*.

### 1. Kelas `Employee`
Kelas untuk memodelkan data individu karyawan dengan ketentuan:
- Memiliki atribut:
  - `id` (`int`) — nomor identifikasi karyawan
  - `name` (`String`) — nama karyawan
  - `salary` (`double`) — gaji karyawan
- Seluruh field harus menerapkan **enkapsulasi penuh** (`private`) dan menyediakan metode *getter* serta *setter* untuk setiap field.
- Menggunakan *constructor* untuk menginisialisasi atribut objek `Employee`.
- Meng-*override* metode `toString()` agar informasi individu karyawan dapat dicetak dalam format yang mudah dibaca.

### 2. Kelas `Department`
Kelas untuk memodelkan departemen yang menampung sekumpulan karyawan dengan ketentuan:
- Setiap departemen memiliki **nama (`name`)** yang dapat diambil (*retrieve*) dan dicetak melalui `toString()`.
- Seluruh field harus bersifat **`private`**, termasuk array `Employee[]` untuk menyimpan daftar karyawan dengan kapasitas default **10 karyawan**.
- Seluruh metode pemrosesan data departemen harus dirancang aman agar **tidak menyebabkan *crash*** (misalnya *NullPointerException*, *ArrayIndexOutOfBoundsException*, atau pembagian dengan nol).
- Metode yang harus disediakan:
  1. **Menambahkan karyawan (`addEmployee`)**: menambahkan objek `Employee` ke departemen dan memastikan jumlah karyawan tidak melebihi kapasitas departemen.
  2. **Mengambil daftar karyawan (`getEmployees`)**: mengembalikan array berisi seluruh `Employee` yang terdaftar di departemen **tanpa mengandung elemen `null`**.
  3. **Menghitung jumlah karyawan (`getCountEmployees`)**: mengembalikan jumlah karyawan yang saat ini ada di departemen.
  4. **Mencari karyawan berdasarkan ID (`getEmployeeById`)**: mencari dan mengembalikan objek `Employee` sesuai `id` yang diberikan jika ditemukan.
  5. **Menghitung total gaji (`getTotalSalary`)**: mengembalikan total gaji seluruh karyawan dalam departemen.
  6. **Menghitung rata-rata gaji (`getAverageSalary`)**: mengembalikan rata-rata gaji karyawan dalam departemen.

### 3. Kelas `HrApp` (Main / Pengujian)
Kelas dengan satu metode `main` yang bertugas menguji seluruh API yang dibuat, termasuk skenario yang berpotensi menimbulkan error:
1. Mencetak pesan bahwa aplikasi mulai berjalan.
2. Membuat objek `Department` baru.
3. Memanggil `toString()` untuk menampilkan informasi departemen.
4. Membuat beberapa objek `Employee` dan memasukkannya ke dalam `Department`.
5. Mencari salah satu karyawan berdasarkan ID, lalu memanggil `toString()` untuk mencetak detail karyawan tersebut.
6. Mengambil seluruh karyawan di departemen dan mencetak informasi masing-masing karyawan.
7. Mencetak total gaji seluruh karyawan di departemen.
8. Mencetak rata-rata gaji karyawan di departemen.

## Struktur Proyek

```text
HRApp/
├── docs/
│   └── uml-hrapp.png
├── src/
│   └── main/
│       └── java/com/rfsyhmmm/hrapp/
│           ├── Employee.java
│           ├── Department.java
│           └── HrApp.java
├── pom.xml
└── README.md
```

## Cara Menjalankan

### Prasyarat
- Java 17+
- Maven (atau gunakan Maven Wrapper `./mvnw` / `mvnw.cmd`)

### Compile & Jalankan
```bash
# Compile proyek
./mvnw compile

# Jalankan kelas utama HrApp
java -cp target/classes com.rfsyhmmm.hrapp.HrApp
```

## Contoh Output

```text
HR App is Starting
Department: Department Education

 Find employee by ID 102:
Employee: 102 Bob 1200.34

 Employee List:
Employee: 101 Ann 1234.56
Employee: 102 Bob 1200.34
Employee: 103 Ray 1122.33

Total Department Salary: 3557.2299999999996
Average Department Salary: 1185.7433333333331
```
