# Pemrograman 2-25183207041-Studi-Kasus1
# Studi Kasus 1 – Abstract Class: Sistem Rental Kendaraan

**Nama:** [Nyidia Mariska Arizona Ashari]  
**NIM:** [25183207041]  
**Kelas:** [PTI - 3A]

## Deskripsi
Program Java berbasis console untuk menghitung biaya sewa mobil dan motor dengan menerapkan abstract class, subclass, abstract method, dan polymorphism.

## Class
- `Kendaraan`: abstract class dengan atribut private `platNomor`, `merk`, dan `tarifPerHari`; constructor, getter, method `tampilkanInfo()`, serta abstract method `hitungBiayaSewa(int hari)`.
- `Mobil`: turunan `Kendaraan`. Jika memakai sopir, biaya ditambah Rp150.000 per hari.
- `Motor`: turunan `Kendaraan`. Mendapat diskon 10% jika disewa minimal 3 hari.
- `Main`: membuat objek, menyimpannya dalam `ArrayList<Kendaraan>`, lalu menghitung biaya menggunakan perulangan.

## Pertanyaan Analisis

### 1. Mengapa class Kendaraan dibuat abstract? Apa yang terjadi jika Anda menulis `new Kendaraan(...)`?
Class `Kendaraan` dibuat abstract karena merupakan class umum yang menjadi dasar untuk class Mobil dan Motor. Class ini memiliki data dan perilaku umum kendaraan, tetapi perhitungan biaya sewanya harus disesuaikan dengan jenis kendaraan. Jika menulis `new Kendaraan(...)`, program akan mengalami error karena abstract class tidak dapat dibuat objek secara langsung. Objek harus dibuat dari class turunannya, seperti Mobil atau Motor.

### 2. Apa keuntungan menyimpan Mobil dan Motor dalam satu list bertipe Kendaraan?
Mobil dan Motor dapat disimpan dalam satu list karena keduanya merupakan turunan dari Kendaraan. Dengan demikian, program dapat mengelola berbagai jenis kendaraan melalui satu list, melakukan perulangan, dan memanggil method yang sama. Method `hitungBiayaSewa()` akan menjalankan perhitungan sesuai jenis objeknya. Hal ini menerapkan polymorphism dan membuat pengelolaan data lebih sederhana.

## Screenshot Output
<img width="683" height="405" alt="image" src="https://github.com/user-attachments/assets/22732f4d-36b4-4272-a53f-5d88c322a053" />

