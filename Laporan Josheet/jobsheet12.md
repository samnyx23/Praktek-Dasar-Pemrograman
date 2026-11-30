# JOBSHEET 12 - FUNGSI 1

**Identitas Mahasiswa:**
* **Nama:** Subhan Akbar Mashuri
* **NIM:** 264107020214
* **Kelas / No. Presensi:** TI-1D / 27

___

## 1. TUJUAN PRAKTIKUM

Berikut adalah tujuan pelaksanaan praktikum pada bab ini:

1. Mahasiswa mampu memahami penggunaan fungsi *static* pada Java dengan parameter dan mengembalikan nilai.
2. Mahasiswa mampu membuat program menggunakan fungsi *static* dan mengeksekusi fungsi tersebut.
3. Mahasiswa mampu menggunakan parameter *varargs* dan membandingkan program yang ditulis dengan fungsi dan tanpa fungsi.
- - -

## 2. HASIL PERCOBAAN & ANALISIS
### 2.1 Percobaan 1: Membuat Fungsi Tanpa Parameter

Pada percobaan ini dibuat *package* `Jobsheet12` dan *class* `Kafe27` (nomor absen 27). Di dalamnya dibuat fungsi `Menu()` tanpa parameter yang menampilkan daftar menu kafe, kemudian fungsi tersebut dipanggil dari fungsi `main`. Setelah program dijalankan, hasilnya di-*commit* dan di-*push* ke git:
```
git add .
git commit -m "Jobsheet 12 Percobaan 1: fungsi tanpa parameter"
git push
```

#### 2.1.1 Kode Program Java
```java
package Jobsheet12;

public class Kafe27 {
    public static void Menu() {
        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("==========================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }

    public static void main(String[] args) {
        Menu();
    }
}
```
#### 2.1.2 Hasil Running / Screenshot Output
Berikut adalah contoh tampilan *output* setelah program dijalankan:

![Percobaan 1]()

#### 2.1.3 Jawaban Pertanyaan / Pertanyaan Refleksi
* **Pertanyaan 1:** Apakah fungsi tanpa parameter selalu harus bertipe `void`? Jelaskan, lalu berikan satu contoh fungsi tanpa parameter yang mengembalikan nilai dalam konteks program kafe (misalnya `jumlahMenu()` yang mengembalikan nilai 6).
    * **Jawab:** Tidak harus. Tipe fungsi ditentukan oleh nilai yang dikembalikan, bukan oleh ada atau tidaknya parameter. Fungsi tanpa parameter bertipe `void` jika hanya melakukan aksi (misalnya mencetak menu), dan dapat bertipe `int`, `double`, `String`, dan sebagainya jika mengembalikan nilai dengan `return`. Contoh `jumlahMenu()` yang mengembalikan 6:
        ```java
        public static int jumlahMenu() {
            return 6;
        }

        public static void main(String[] args) {
            Menu();
            System.out.println("Jumlah menu: " + jumlahMenu());
        }
        ```
        Output:
        ```
        ... (daftar menu kafe ditampilkan) ...
        Jumlah menu: 6
        ```
* **Pertanyaan 2:** Panggil fungsi `Menu()` sebanyak tiga kali di dalam fungsi `main`, lalu jalankan program. Bandingkan dengan cara menampilkan daftar menu tiga kali dengan menulis langsung perintahnya di `main` tanpa fungsi: berapa baris kode yang harus ditulis pada masing-masing cara? Apa keuntungan menggunakan fungsi?
    * **Jawab:** Kode pemanggilan tiga kali:
        ```java
        public static void main(String[] args) {
            Menu();
            Menu();
            Menu();
        }
        ```
        Output (daftar menu tampil tiga kali):
        ```
        ... (daftar menu kafe ditampilkan) ...
        ... (daftar menu kafe ditampilkan) ...
        ... (daftar menu kafe ditampilkan) ...
        ```
        Jika tanpa fungsi, sembilan perintah `System.out.println` pada daftar menu harus ditulis langsung di `main` dan diulang tiga kali:
        ```java
        public static void main(String[] args) {
            System.out.println("===== MENU RESTO KAFE =====");
            // ... 8 perintah println lainnya ...
            System.out.println("Silakan pilih menu yang Anda inginkan.");

            // blok 9 baris yang sama ditulis ulang untuk tampilan kedua
            // blok 9 baris yang sama ditulis ulang untuk tampilan ketiga
        }
        ```
        * Tanpa fungsi: 9 baris x 3 = **27 baris** perintah di `main`.
        * Dengan fungsi: 9 baris di dalam `Menu()` (ditulis satu kali) + 3 baris pemanggilan = **12 baris** (14 baris jika deklarasi fungsi dan kurung penutupnya ikut dihitung).
        * Keuntungan fungsi: kode tidak perlu ditulis berulang (*reusable*), program lebih ringkas dan mudah dibaca, jika isi menu berubah cukup diperbaiki di satu tempat, dan program menjadi lebih terstruktur (modular).
* **Pertanyaan 3:** Hapus kata kunci `static` pada fungsi `Menu()`, lalu kompilasi program. Pesan *error* apa yang muncul? Jelaskan mengapa *error* tersebut terjadi.
    * **Jawab:** Pesan *error* yang muncul:
        ```
        Kafe27.java:15: error: non-static method Menu() cannot be referenced from a static context
                Menu();
                ^
        1 error
        ```
        *Error* terjadi karena `main` bersifat `static` (milik *class*, dipanggil JVM tanpa membuat objek), sedangkan `Menu()` tanpa `static` adalah method milik objek (*instance*). Method non-static hanya dapat dipanggil melalui objek, padahal dari dalam `main` yang static belum ada objek `Kafe27`. Perbaikannya adalah menambahkan kembali `static`, atau membuat objek terlebih dahulu: `new Kafe27().Menu();`.
* **Pertanyaan 4:** Pindahkan deklarasi fungsi `Menu()` ke bawah fungsi `main`, lalu jalankan program. Apakah hasilnya berubah? Uraikan alur eksekusi program, mulai dari program dijalankan sampai daftar menu tampil di layar, lalu jelaskan mengapa urutan penulisan fungsi di dalam *class* tidak memengaruhi urutan eksekusinya.
    * **Jawab:** Kode dengan `Menu()` berada di bawah `main`:
        ```java
        public class Kafe27 {
            public static void main(String[] args) {
                Menu();
            }

            public static void Menu() {
                System.out.println("===== MENU RESTO KAFE =====");
                System.out.println("1. Kopi Hitam - Rp 15,000");
                System.out.println("2. Cappuccino - Rp 20,000");
                System.out.println("3. Latte - Rp 22,000");
                System.out.println("4. Teh Tarik - Rp 12,000");
                System.out.println("5. Roti Bakar - Rp 10,000");
                System.out.println("6. Mie Goreng - Rp 18,000");
                System.out.println("==========================");
                System.out.println("Silakan pilih menu yang Anda inginkan.");
            }
        }
        ```
        Hasilnya **tidak berubah**, daftar menu tetap tampil sama seperti sebelumnya:
        ```
        ... (daftar menu kafe ditampilkan) ...
        ```
        Alur eksekusi:
        1. JVM memuat *class* `Kafe27` lalu mencari fungsi `main(String[] args)` sebagai titik masuk program.
        2. Eksekusi dimulai dari baris pertama di dalam `main`, yaitu pemanggilan `Menu();`.
        3. Kontrol program berpindah ke fungsi `Menu()`, lalu kesembilan perintah `println` dijalankan berurutan sehingga daftar menu tampil di layar.
        4. Setelah perintah terakhir `Menu()` selesai, kontrol kembali ke `main` pada baris setelah pemanggilan.
        5. Tidak ada perintah lain di `main`, sehingga program berakhir.

        Urutan penulisan tidak memengaruhi eksekusi karena compiler membaca dan mendaftarkan seluruh fungsi dalam *class* terlebih dahulu sebelum program dijalankan. Urutan eksekusi ditentukan oleh titik masuk `main` dan urutan pemanggilan fungsi, bukan oleh letak penulisan fungsi.
---

### 2.2 Percobaan 2: Membuat Fungsi Dengan Parameter

Pada percobaan ini fungsi `Menu` pada `Kafe27` diubah agar menerima dua parameter, yaitu `namaPelanggan` (`String`) dan `isMember` (`boolean`), lalu dipanggil dari `main` dengan `Menu("Andi", true)`.

#### 2.2.1 Kode Program Java
```java
package Jobsheet12;

public class Kafe27 {
    public static void Menu(String namaPelanggan, boolean isMember) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }

        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("==========================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }

    public static void main(String[] args) {
        Menu("Andi", true);
    }
}
```
#### 2.2.2 Hasil Running / Screenshot Output
Berikut adalah contoh tampilan *output* setelah program dijalankan:

![Percobaan 2]()

#### 2.2.3 Jawaban Pertanyaan / Pertanyaan Refleksi
* **Pertanyaan 1:** Apakah kegunaan parameter di dalam fungsi? Jelaskan dengan mengacu pada parameter `namaPelanggan` dan `isMember` pada fungsi `Menu()`: bagaimana nilai yang dikirim dari `main` memengaruhi output? Bandingkan hasil `Menu("Andi", true)` dan `Menu("Budi", false)` pada langkah 4.
    * **Jawab:** Parameter berfungsi sebagai wadah untuk menerima data dari luar fungsi, sehingga satu fungsi dapat menghasilkan keluaran yang berbeda sesuai nilai yang dikirim, tanpa harus menulis ulang fungsinya. `namaPelanggan` menentukan nama pada kalimat sapaan, sedangkan `isMember` menentukan apakah pesan diskon member ditampilkan (melalui `if (isMember)`).

        Output `Menu("Andi", true)`:
        ```
        Selamat datang, Andi!
        Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!
        ... (daftar menu kafe ditampilkan) ...
        ```
        Output `Menu("Budi", false)`:
        ```
        Selamat datang, Budi!
        ... (daftar menu kafe ditampilkan) ...
        ```
        Pada pemanggilan pertama sapaan memakai nama "Andi" dan muncul pesan diskon member karena `isMember` bernilai `true`. Pada pemanggilan kedua sapaan memakai nama "Budi" dan pesan diskon member tidak muncul karena `isMember` bernilai `false`.
* **Pertanyaan 2:** Jelaskan perbedaan antara parameter dan argumen dengan menunjuk langsung pada deklarasi `Menu(String namaPelanggan, boolean isMember)` dan pemanggilan `Menu("Andi", true)`.
    * **Jawab:** **Parameter** adalah variabel yang dituliskan pada deklarasi fungsi, yaitu `String namaPelanggan` dan `boolean isMember` pada `Menu(String namaPelanggan, boolean isMember)`. Parameter menentukan tipe dan jumlah data yang dibutuhkan fungsi. **Argumen** adalah nilai nyata yang dikirim saat fungsi dipanggil, yaitu `"Andi"` dan `true` pada `Menu("Andi", true)`. Saat dipanggil, `"Andi"` disalin ke `namaPelanggan` dan `true` disalin ke `isMember` sesuai urutannya.
* **Pertanyaan 3:** Coba dua pemanggilan berikut secara bergantian: `Menu()` dan `Menu(true, "Andi")`. Tuliskan pesan *error* yang muncul untuk masing-masing pemanggilan. Berdasarkan kedua *error* tersebut, aturan apa saja yang harus dipenuhi argumen ketika memanggil sebuah fungsi?
    * **Jawab:** Pemanggilan `Menu()`:
        ```
        Kafe27.java:23: error: method Menu in class Kafe27 cannot be applied to given types;
                Menu();
                ^
          required: String,boolean
          found:    no arguments
          reason: actual and formal argument lists differ in length
        1 error
        ```
        Pemanggilan `Menu(true, "Andi")`:
        ```
        Kafe27.java:23: error: method Menu in class Kafe27 cannot be applied to given types;
                Menu(true, "Andi");
                ^
          required: String,boolean
          found:    boolean,String
          reason: argument mismatch; boolean cannot be converted to String
        1 error
        ```
        (Teks pesan dapat sedikit berbeda tergantung compiler atau IDE yang digunakan.) Aturan yang harus dipenuhi argumen saat memanggil fungsi:
        1. **Jumlah** argumen harus sama dengan jumlah parameter (`Menu()` error karena argumen kurang).
        2. **Urutan** argumen harus sesuai dengan urutan parameter (`Menu(true, "Andi")` error karena urutannya terbalik).
        3. **Tipe data** setiap argumen harus cocok atau dapat dikonversi ke tipe parameternya (`boolean` tidak dapat dikonversi ke `String`).
* **Pertanyaan 4:** Modifikasi program sebagai berikut: (a) Tambahkan parameter `jamKunjung` (int) pada fungsi `Menu()`. Jika `jamKunjung` bernilai 14 sampai 16, tampilkan pesan "Happy Hour! Diskon 20% untuk semua minuman". (b) Ubah fungsi `main` agar nama pelanggan, status member (y/n), dan jam kunjung dibaca dari *keyboard* menggunakan `Scanner`, lalu dikirim sebagai argumen ke `Menu()`. (c) Uji program untuk pelanggan "Budi" yang merupakan member dan datang pukul 15.
    * **Jawab:** (a) Fungsi `Menu()` diberi parameter ketiga `jamKunjung` dan pesan Happy Hour ditampilkan jika `jamKunjung >= 14 && jamKunjung <= 16`. (b) Fungsi `main` membaca nama, status member (y/n), dan jam kunjung dengan `Scanner`, lalu mengirimnya sebagai argumen ke `Menu()` (tambahkan `import java.util.Scanner;` di baris paling atas file):
        ```java
        public static void Menu(String namaPelanggan, boolean isMember, int jamKunjung) {
            System.out.println("Selamat datang, " + namaPelanggan + "!");

            if (isMember) {
                System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
            }

            if (jamKunjung >= 14 && jamKunjung <= 16) {
                System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
            }

            System.out.println("===== MENU RESTO KAFE =====");
            System.out.println("1. Kopi Hitam - Rp 15,000");
            System.out.println("2. Cappuccino - Rp 20,000");
            System.out.println("3. Latte - Rp 22,000");
            System.out.println("4. Teh Tarik - Rp 12,000");
            System.out.println("5. Roti Bakar - Rp 10,000");
            System.out.println("6. Mie Goreng - Rp 18,000");
            System.out.println("==========================");
            System.out.println("Silakan pilih menu yang Anda inginkan.");
        }
        ```
        ```java
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Masukkan nama pelanggan: ");
            String nama = sc.nextLine();
            System.out.print("Apakah member? (y/n): ");
            boolean isMember = sc.nextLine().equalsIgnoreCase("y");
            System.out.print("Masukkan jam kunjung: ");
            int jam = sc.nextInt();

            Menu(nama, isMember, jam);
        }
        ```
        (c) Output pengujian untuk pelanggan "Budi" yang merupakan member dan datang pukul 15:
        ```
        Masukkan nama pelanggan: Budi
        Apakah member? (y/n): y
        Masukkan jam kunjung: 15
        Selamat datang, Budi!
        Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!
        Happy Hour! Diskon 20% untuk semua minuman
        ... (daftar menu kafe ditampilkan) ...
        ```
* **Pertanyaan 5:** Perhatikan potongan kode `ubahNama()`. Tuliskan output yang dihasilkan, lalu jelaskan mengapa perubahan nilai `nama` di dalam fungsi `ubahNama()` tidak memengaruhi variabel `nama` di fungsi `main`. Berdasarkan hasil tersebut, apakah parameter sama dengan variabel di `main`? Jelaskan.
    * **Jawab:** Kode yang dijalankan:
        ```java
        public static void ubahNama(String nama) {
            nama = "Tamu";
            System.out.println("Di dalam fungsi: " + nama);
        }

        public static void main(String[] args) {
            String nama = "Andi";
            ubahNama(nama);
            System.out.println("Di main: " + nama);
        }
        ```
        Output:
        ```
        Di dalam fungsi: Tamu
        Di main: Andi
        ```
        Perubahan di dalam fungsi tidak memengaruhi `main` karena Java memakai *pass by value*: saat fungsi dipanggil, nilai argumen disalin ke parameter. Parameter `nama` pada `ubahNama()` adalah variabel lokal tersendiri, terpisah dari variabel `nama` di `main`, dan hanya berlaku di dalam fungsinya. Perintah `nama = "Tamu"` hanya mengubah variabel lokal tersebut, sementara variabel `nama` di `main` tetap bernilai "Andi". Jadi, parameter **tidak sama** dengan variabel di `main`. Keduanya hanya kebetulan memiliki nama yang sama, tetapi merupakan variabel berbeda dengan ruang lingkup (*scope*) berbeda.
---

### 2.3 Percobaan 3: Membuat Fungsi dengan Nilai Kembalian

Pada percobaan ini ditambahkan fungsi `hitungTotalHarga27` yang menerima `pilihanMenu` dan `banyakItem` dan mengembalikan total harga (daftar harga disimpan dalam array `hargaItems`). Fungsi `main` meminta input pesanan dengan `Scanner`, memanggil fungsi tersebut, dan menampilkan `totalBayar`.

#### 2.3.1 Kode Program Java
```java
package Jobsheet12;

import java.util.Scanner;

public class Kafe27 {
    public static void Menu(String namaPelanggan, boolean isMember) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }

        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("==========================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }

    public static int hitungTotalHarga27(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Menu("Andi", true);

        System.out.print("\nMasukkan nomor menu yang ingin Anda pesan: ");
        int pilihanMenu = sc.nextInt();
        System.out.print("Masukkan jumlah item yang ingin dipesan: ");
        int banyakItem = sc.nextInt();

        int totalBayar = hitungTotalHarga27(pilihanMenu, banyakItem);

        System.out.println("Total harga untuk pesanan Anda: Rp" + totalBayar);
    }
}
```
#### 2.3.2 Hasil Running / Screenshot Output
Berikut adalah contoh tampilan *output* setelah program dijalankan (contoh: menu 1 sebanyak 2 porsi):

![Percobaan 3]()

#### 2.3.3 Jawaban Pertanyaan / Pertanyaan Refleksi
* **Pertanyaan 1:** Sebutkan tipe data nilai kembalian dan parameter fungsi `hitungTotalHarga27` serta arti masing-masing parameter dalam konteks program kafe. Bandingkan dengan fungsi `Menu()` yang bertipe `void`. Kapan suatu fungsi membutuhkan nilai kembalian dan kapan tidak?
    * **Jawab:** Tipe nilai kembaliannya `int` (total harga dalam rupiah). Parameternya: `pilihanMenu` (`int`), yaitu nomor menu yang dipilih pelanggan (1 sampai 6, dikurangi 1 untuk menjadi indeks array `hargaItems`), dan `banyakItem` (`int`), yaitu jumlah porsi yang dipesan. `Menu()` bertipe `void` karena hanya menampilkan daftar menu ke layar dan tidak menghasilkan nilai untuk dipakai lagi. Fungsi membutuhkan nilai kembalian jika hasilnya akan dipakai oleh pemanggil (disimpan ke variabel, dihitung lagi, atau dibandingkan), seperti `totalBayar`. Fungsi tidak membutuhkannya jika tugasnya hanya melakukan aksi, seperti mencetak ke layar.
* **Pertanyaan 2:** Lakukan dua percobaan berikut, lalu bandingkan hasilnya: (a) Panggil `hitungTotalHarga27` tanpa menyimpan nilai kembaliannya ke variabel `totalBayar`. (b) Hapus baris `return hargaTotal;` lalu kompilasi. Mana yang menimbulkan *error* dan mana yang tidak? Apa yang dapat disimpulkan tentang aturan penggunaan `return`?
    * **Jawab:** (a) Pemanggilan tanpa menampung hasil, di `main`:
        ```java
        hitungTotalHarga27(pilihanMenu, banyakItem);
        System.out.println("Selesai");
        ```
        Output:
        ```
        Selamat datang, Andi!
        Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!
        ... (daftar menu kafe ditampilkan) ...

        Masukkan nomor menu yang ingin Anda pesan: 1
        Masukkan jumlah item yang ingin dipesan: 2
        Selesai
        ```
        Tidak terjadi *error*. Program tetap berjalan, tetapi nilai kembaliannya terbuang sehingga total harga tidak bisa ditampilkan atau dipakai.

        (b) Baris `return hargaTotal;` dihapus:
        ```
        Kafe27.java:26: error: missing return statement
            }
            ^
        1 error
        ```
        Terjadi *error* kompilasi `missing return statement`. Kesimpulan: fungsi yang bertipe selain `void` **wajib** mengembalikan nilai dengan `return` (bertipe sesuai) pada setiap jalur eksekusinya, sedangkan pemanggil **tidak wajib** menyimpan nilai kembalian tersebut.
* **Pertanyaan 3:** Jalankan program lalu masukkan nomor menu 7, kemudian 0. *Error* apa yang muncul dan apa penyebabnya? Selanjutnya, modifikasi program agar: (a) pengguna dapat memesan lebih dari satu jenis menu (misalnya menu 1 dan 3 sekaligus) dan program menampilkan total keseluruhan pesanan; (b) nomor menu di luar 1 sampai 6 ditolak dengan pesan "Menu tidak tersedia".
    * **Jawab:** Input menu 7:
        ```
        Selamat datang, Andi!
        Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!
        ... (daftar menu kafe ditampilkan) ...

        Masukkan nomor menu yang ingin Anda pesan: 7
        Masukkan jumlah item yang ingin dipesan: 2
        Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 6 out of bounds for length 6
        ```
        Input menu 0:
        ```
        Selamat datang, Andi!
        Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!
        ... (daftar menu kafe ditampilkan) ...

        Masukkan nomor menu yang ingin Anda pesan: 0
        Masukkan jumlah item yang ingin dipesan: 2
        Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index -1 out of bounds for length 6
        ```
        Yang muncul adalah `ArrayIndexOutOfBoundsException`. Penyebabnya, array `hargaItems` hanya memiliki indeks 0 sampai 5, sedangkan program mengakses `hargaItems[pilihanMenu - 1]`. Menu 7 menjadi indeks 6 dan menu 0 menjadi indeks -1, keduanya di luar rentang array karena tidak ada validasi nomor menu.

        Modifikasi `main` untuk (a) memesan lebih dari satu jenis menu dengan perulangan `do-while` dan menampilkan total keseluruhan, serta (b) menolak nomor menu di luar 1 sampai 6 dengan pesan "Menu tidak tersedia":
        ```java
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            Menu("Andi", true);

            int totalBayar = 0;
            String lagi;

            do {
                System.out.print("\nMasukkan nomor menu yang ingin Anda pesan: ");
                int pilihanMenu = sc.nextInt();

                if (pilihanMenu < 1 || pilihanMenu > 6) {
                    System.out.println("Menu tidak tersedia");
                } else {
                    System.out.print("Masukkan jumlah item yang ingin dipesan: ");
                    int banyakItem = sc.nextInt();
                    totalBayar += hitungTotalHarga27(pilihanMenu, banyakItem);
                }

                sc.nextLine();
                System.out.print("Pesan menu lain? (y/n): ");
                lagi = sc.nextLine();
            } while (lagi.equalsIgnoreCase("y"));

            System.out.println("Total keseluruhan pesanan Anda: Rp" + totalBayar);
        }
        ```
        Contoh output (menu 7 ditolak, lalu memesan menu 1 sebanyak 2 porsi dan menu 3 sebanyak 1 porsi):
        ```
        Selamat datang, Andi!
        Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!
        ... (daftar menu kafe ditampilkan) ...

        Masukkan nomor menu yang ingin Anda pesan: 7
        Menu tidak tersedia
        Pesan menu lain? (y/n): y

        Masukkan nomor menu yang ingin Anda pesan: 1
        Masukkan jumlah item yang ingin dipesan: 2
        Pesan menu lain? (y/n): y

        Masukkan nomor menu yang ingin Anda pesan: 3
        Masukkan jumlah item yang ingin dipesan: 1
        Pesan menu lain? (y/n): n
        Total keseluruhan pesanan Anda: Rp52000
        ```
* **Pertanyaan 4:** Buat fungsi baru `hitungDiskon(int total, String kodePromo, boolean isMember)` yang mengembalikan nominal diskon. (a) Jika `kodePromo` adalah "DISKON50", diskonnya 50%. Jika "DISKON30", diskonnya 30%. Selain itu, tampilkan "Kode promo invalid" dan tidak ada diskon dari kode promo. (b) Pelanggan member mendapat tambahan diskon 10%. (c) Fungsi `main` menampilkan total harga, besar diskon, dan total yang harus dibayar. (Petunjuk: perhatikan urutan operasi perkalian dan pembagian pada tipe int agar hasil diskon tidak terpotong.)
    * **Jawab:** (a) dan (b) dikerjakan di fungsi `hitungDiskon`, sedangkan (c) dikerjakan di `main`. Fungsi `Menu()` dan `hitungTotalHarga27()` tidak berubah:
        ```java
        public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
            int persen = 0;

            if (kodePromo.equals("DISKON50")) {
                persen = 50;
            } else if (kodePromo.equals("DISKON30")) {
                persen = 30;
            } else {
                System.out.println("Kode promo invalid");
            }

            if (isMember) {
                persen += 10;
            }

            // dikali dulu baru dibagi 100 agar tidak terpotong pada tipe int
            return total * persen / 100;
        }

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            boolean isMember = true;
            Menu("Andi", isMember);

            int totalHarga = 0;
            String lagi;

            do {
                System.out.print("\nMasukkan nomor menu yang ingin Anda pesan: ");
                int pilihanMenu = sc.nextInt();

                if (pilihanMenu < 1 || pilihanMenu > 6) {
                    System.out.println("Menu tidak tersedia");
                } else {
                    System.out.print("Masukkan jumlah item yang ingin dipesan: ");
                    int banyakItem = sc.nextInt();
                    totalHarga += hitungTotalHarga27(pilihanMenu, banyakItem);
                }

                sc.nextLine();
                System.out.print("Pesan menu lain? (y/n): ");
                lagi = sc.nextLine();
            } while (lagi.equalsIgnoreCase("y"));

            System.out.print("Masukkan kode promo: ");
            String kodePromo = sc.nextLine();

            int diskon = hitungDiskon(totalHarga, kodePromo, isMember);
            int totalBayar = totalHarga - diskon;

            System.out.println("Total harga   : Rp" + totalHarga);
            System.out.println("Diskon        : Rp" + diskon);
            System.out.println("Total dibayar : Rp" + totalBayar);
        }
        ```
        Perkalian dilakukan lebih dulu (`total * persen / 100`). Jika ditulis `total / 100 * persen`, pembagian bertipe `int` akan memotong desimal lebih awal. Contohnya total 15050 dan diskon 50% menghasilkan 150 x 50 = 7500, padahal seharusnya 7525. Perbandingan *String* memakai `equals()`, bukan `==`.

        Contoh output dengan kode `DISKON50` (pelanggan member, sehingga total diskon 50% + 10% = 60%):
        ```
        Selamat datang, Andi!
        Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!
        ... (daftar menu kafe ditampilkan) ...

        Masukkan nomor menu yang ingin Anda pesan: 1
        Masukkan jumlah item yang ingin dipesan: 2
        Pesan menu lain? (y/n): y

        Masukkan nomor menu yang ingin Anda pesan: 3
        Masukkan jumlah item yang ingin dipesan: 1
        Pesan menu lain? (y/n): n
        Masukkan kode promo: DISKON50
        Total harga   : Rp52000
        Diskon        : Rp31200
        Total dibayar : Rp20800
        ```
        Contoh output dengan kode tidak valid (hanya diskon member 10%):
        ```
        Selamat datang, Andi!
        Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!
        ... (daftar menu kafe ditampilkan) ...

        Masukkan nomor menu yang ingin Anda pesan: 1
        Masukkan jumlah item yang ingin dipesan: 2
        Pesan menu lain? (y/n): y

        Masukkan nomor menu yang ingin Anda pesan: 3
        Masukkan jumlah item yang ingin dipesan: 1
        Pesan menu lain? (y/n): n
        Masukkan kode promo: ABC
        Kode promo invalid
        Total harga   : Rp52000
        Diskon        : Rp5200
        Total dibayar : Rp46800
        ```
---

### 2.4 Percobaan 4: Fungsi Varargs

Pada percobaan ini dibuat class `PengunjungCafe27` dengan fungsi `daftarPengunjung` bertipe `void` yang memakai parameter *varargs* (`String...`), lalu dipanggil dengan jumlah argumen yang berbeda-beda.

#### 2.4.1 Kode Program Java
```java
package Jobsheet12;

public class PengunjungCafe27 {
    static void daftarPengunjung(String... namaPengunjung) {
        System.out.println("Daftar Nama Pengunjung:");
        for (int i = 0; i < namaPengunjung.length; i++) {
            System.out.println("- " + namaPengunjung[i]);
        }
    }

    public static void main(String[] args) {
        daftarPengunjung("Ali", "Budi", "Citra");
        daftarPengunjung("Andi");
        daftarPengunjung("Doni", "Eti", "Fahmi", "Galih");
    }
}
```
#### 2.4.2 Hasil Running / Screenshot Output
Berikut adalah contoh tampilan *output* setelah program dijalankan:

![Percobaan 4]()

#### 2.4.3 Jawaban Pertanyaan / Pertanyaan Refleksi
* **Pertanyaan 1:** Jelaskan arti penulisan parameter `String... namaPengunjung` pada Percobaan 4. Berapa banyak argumen yang boleh dikirim ke fungsi tersebut? Buktikan dengan memanggil `daftarPengunjung()` tanpa argumen: apakah program *error* saat kompilasi, *error* saat dijalankan, atau tetap berjalan? Bagaimana outputnya?
    * **Jawab:** `String...` adalah *varargs* (*variable-length arguments*), artinya fungsi dapat menerima nol, satu, atau banyak argumen bertipe `String` sekaligus. Java otomatis menampung semua argumen tersebut dalam array `String[]` bernama `namaPengunjung`. Jumlah argumen yang boleh dikirim tidak dibatasi (0 sampai banyak). Pembuktian pemanggilan tanpa argumen:
        ```java
        public static void main(String[] args) {
            daftarPengunjung();
        }
        ```
        Output:
        ```
        Daftar Nama Pengunjung:
        ```
        Program tidak *error* saat kompilasi maupun saat dijalankan, tetap berjalan normal. `namaPengunjung` menjadi array kosong (`length` = 0) sehingga perulangan tidak dijalankan dan hanya judul "Daftar Nama Pengunjung:" yang tampil.
* **Pertanyaan 2:** Di dalam fungsi, `namaPengunjung` diperlakukan sebagai array. Buktikan hal tersebut dengan dua cara berikut: (a) Modifikasi fungsi `daftarPengunjung` menggunakan perulangan *for-each*. (b) Jalankan pemanggilan pada potongan kode berikut: `String[] tamu = {"Ali", "Budi", "Citra"}; daftarPengunjung(tamu);` Apa yang dapat disimpulkan tentang hubungan antara parameter varargs dan array?
    * **Jawab:** (a) Fungsi dengan *for-each*:
        ```java
        static void daftarPengunjung(String... namaPengunjung) {
            System.out.println("Daftar Nama Pengunjung:");
            for (String nama : namaPengunjung) {
                System.out.println("- " + nama);
            }
        }
        ```
        Output pemanggilan pada Percobaan 4 tetap sama:
        ```
        Daftar Nama Pengunjung:
        - Ali
        - Budi
        - Citra
        Daftar Nama Pengunjung:
        - Andi
        Daftar Nama Pengunjung:
        - Doni
        - Eti
        - Fahmi
        - Galih
        ```
        (b) Pemanggilan dengan array:
        ```java
        public static void main(String[] args) {
            String[] tamu = {"Ali", "Budi", "Citra"};
            daftarPengunjung(tamu);
            System.out.println("Jumlah tamu: " + tamu.length);
        }
        ```
        Output:
        ```
        Daftar Nama Pengunjung:
        - Ali
        - Budi
        - Citra
        Jumlah tamu: 3
        ```
        Kesimpulan: parameter *varargs* pada dasarnya adalah array. Di dalam fungsi ia dapat memakai `length`, diakses dengan indeks, dan ditelusuri dengan *for-each*. Fungsi dengan *varargs* juga dapat langsung menerima sebuah array sebagai argumen. Bedanya, *varargs* membuat pemanggilan lebih fleksibel karena argumen dapat ditulis satu per satu tanpa membuat array terlebih dahulu.
* **Pertanyaan 3:** Ubah fungsi menjadi `daftarPengunjung(int nomorMeja, String... namaPengunjung)` sehingga dapat menampilkan nomor meja beserta daftar pengunjungnya. Kemudian coba ubah deklarasinya menjadi kedua bentuk berikut, lalu kompilasi: (a) `(String... namaPengunjung, int nomorMeja)` (b) `(String... namaPengunjung, int... nomorMeja)` Berdasarkan hasilnya, sebutkan dua aturan penulisan parameter varargs di Java.
    * **Jawab:** Fungsi dengan nomor meja beserta pemanggilannya:
        ```java
        static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
            System.out.println("Nomor Meja: " + nomorMeja);
            System.out.println("Daftar Nama Pengunjung:");
            for (String nama : namaPengunjung) {
                System.out.println("- " + nama);
            }
        }

        public static void main(String[] args) {
            daftarPengunjung(5, "Ali", "Budi", "Citra");
            daftarPengunjung(2, "Andi");
        }
        ```
        Output:
        ```
        Nomor Meja: 5
        Daftar Nama Pengunjung:
        - Ali
        - Budi
        - Citra
        Nomor Meja: 2
        Daftar Nama Pengunjung:
        - Andi
        ```
        Deklarasi (a) `(String... namaPengunjung, int nomorMeja)`:
        ```
        PengunjungCafe27.java:4: error: varargs parameter must be the last parameter
            static void daftarPengunjung(String... namaPengunjung, int nomorMeja) {
                                                   ^
        1 error
        ```
        Deklarasi (b) `(String... namaPengunjung, int... nomorMeja)`:
        ```
        PengunjungCafe27.java:4: error: varargs parameter must be the last parameter
            static void daftarPengunjung(String... namaPengunjung, int... nomorMeja) {
                                                   ^
        1 error
        ```
        Dua aturan penulisan parameter *varargs*:
        1. Parameter *varargs* harus berada di **posisi paling akhir** pada daftar parameter (bentuk (a) *error*).
        2. Dalam satu fungsi hanya boleh ada **satu** parameter *varargs* (bentuk (b) *error*).
* **Pertanyaan 4:** Buat fungsi `hitungTotalBelanja(int... harga)` yang mengembalikan jumlah seluruh harga yang dikirimkan. Uji fungsi tersebut dengan 1, 3, dan 5 argumen, lalu tampilkan hasilnya di fungsi `main`.
    * **Jawab:**
        ```java
        static int hitungTotalBelanja(int... harga) {
            int total = 0;
            for (int h : harga) {
                total += h;
            }
            return total;
        }

        public static void main(String[] args) {
            System.out.println("Total 1 argumen : Rp" + hitungTotalBelanja(15000));
            System.out.println("Total 3 argumen : Rp" + hitungTotalBelanja(15000, 20000, 22000));
            System.out.println("Total 5 argumen : Rp" + hitungTotalBelanja(15000, 20000, 22000, 12000, 10000));
        }
        ```
        Output:
        ```
        Total 1 argumen : Rp15000
        Total 3 argumen : Rp57000
        Total 5 argumen : Rp79000
        ```
---

### 2.5 Percobaan 5: Pembuatan Kode Program dengan Fungsi versus Tanpa Fungsi

Pada percobaan ini dibuat program `HitungBalok27` untuk menghitung luas persegi panjang dan volume balok dalam dua versi, yaitu tanpa fungsi dan dengan fungsi (`hitungLuas` dan `hitungVolume`). Kedua versi memakai nama *class* yang sama sehingga dijalankan secara bergantian.

#### 2.5.1 Kode Program Java
**Versi tanpa fungsi:**
```java
package Jobsheet12;

import java.util.Scanner;

public class HitungBalok27 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int p, l, t, L, vol;

        System.out.println("Masukkan panjang");
        p = input.nextInt();

        System.out.println("Masukkan lebar");
        l = input.nextInt();

        System.out.println("Masukkan tinggi");
        t = input.nextInt();

        L = p * l;
        System.out.println("Luas persegi panjang adalah " + L);
        vol = p * l * t;
        System.out.println("Volume balok adalah " + vol);

        input.close();
    }
}
```
**Versi dengan fungsi:**
```java
package Jobsheet12;

import java.util.Scanner;

public class HitungBalok27 {
    static int hitungLuas(int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int p, l, t, L, vol;

        System.out.println("Masukkan panjang");
        p = input.nextInt();

        System.out.println("Masukkan lebar");
        l = input.nextInt();

        System.out.println("Masukkan tinggi");
        t = input.nextInt();

        L = hitungLuas(p, l);
        System.out.println("Luas Persegi Panjang adalah " + L);

        vol = hitungVolume(t, p, l);
        System.out.println("Volume Balok adalah " + vol);
        input.close();
    }
}
```
#### 2.5.2 Hasil Running / Screenshot Output
Validasi hasil dengan contoh input panjang = 4, lebar = 3, tinggi = 5 (perhitungan manual: luas = 4 x 3 = 12, volume = 12 x 5 = 60). Output versi tanpa fungsi:
```
Masukkan panjang
4
Masukkan lebar
3
Masukkan tinggi
5
Luas persegi panjang adalah 12
Volume balok adalah 60
```
Output versi dengan fungsi:
```
Masukkan panjang
4
Masukkan lebar
3
Masukkan tinggi
5
Luas Persegi Panjang adalah 12
Volume Balok adalah 60
```
Contoh input kedua: panjang = 10, lebar = 2, tinggi = 3 (luas = 20, volume = 20 x 3 = 60):
```
Masukkan panjang
10
Masukkan lebar
2
Masukkan tinggi
3
Luas Persegi Panjang adalah 20
Volume Balok adalah 60
```
Berikut adalah contoh tampilan *output* setelah program dijalankan:

![Percobaan 5]()

#### 2.5.3 Jawaban Pertanyaan / Pertanyaan Refleksi
* **Pertanyaan 1:** Jalankan program `HitungBalok27` versi tanpa fungsi dan versi dengan fungsi menggunakan input panjang = 4, lebar = 3, dan tinggi = 5. Apakah outputnya sama? Uraikan urutan eksekusi pada versi dengan fungsi, mulai dari program dijalankan sampai luas persegi panjang dan volume balok tampil, termasuk saat fungsi `hitungLuas` dipanggil dari dalam `hitungVolume`.
    * **Jawab:** Nilai output kedua versi **sama**, yaitu luas = 12 dan volume = 60 (lihat output pada 2.5.2). Urutan eksekusi versi dengan fungsi:
        1. JVM menjalankan `main`, membuat `Scanner`, lalu membaca `p = 4`, `l = 3`, dan `t = 5`.
        2. Pada `L = hitungLuas(p, l);` kontrol berpindah ke `hitungLuas` dengan `pjg = 4` dan `lb = 3`. Fungsi menghitung `Luas = 12` lalu `return 12`, sehingga `L = 12` di `main`, kemudian luas ditampilkan.
        3. Pada `vol = hitungVolume(t, p, l);` kontrol berpindah ke `hitungVolume` dengan `tinggi = 5`, `a = 4`, dan `b = 3`.
        4. Di dalam `hitungVolume`, pemanggilan `hitungLuas(a, b)` membuat kontrol berpindah lagi ke `hitungLuas(4, 3)`, yang mengembalikan 12 ke `hitungVolume` (`main` dan `hitungVolume` sama-sama masih menunggu).
        5. `hitungVolume` menghitung `volume = 12 * 5 = 60` lalu `return 60` ke `main`, sehingga `vol = 60`.
        6. `main` menampilkan volume, menutup `Scanner`, dan program selesai.
* **Pertanyaan 2:** Perhatikan program berikut. Tanpa menjalankannya, tuliskan output program tersebut, lalu jalankan untuk memeriksa jawaban Anda. Jelaskan urutan pemanggilan fungsi yang terjadi pada baris 18 sampai 21.
    * **Jawab:** Program yang diuji:
        ```java
        static int kali2(int x) {
            return x * 2;
        }

        static int tambah(int a, int b) {
            return a + b;
        }

        static void cetak(int n) {
            for (int i = n; i > 0; i -= 2) {
                System.out.print(i + " ");
            }
            System.out.println();
        }

        public static void main(String[] args) {
            int a = kali2(3);
            int b = tambah(a, kali2(1));
            cetak(b);
            cetak(tambah(b, -a) + 1);
        }
        ```
        Output:
        ```
        8 6 4 2 
        3 1 
        ```
        Urutan pemanggilan fungsi pada `main`:
        1. **Baris 18**, `int a = kali2(3);` memanggil `kali2(3)` yang mengembalikan 6, sehingga `a = 6`.
        2. **Baris 19**, `int b = tambah(a, kali2(1));` argumen dievaluasi dahulu: `a` bernilai 6 dan `kali2(1)` dipanggil menghasilkan 2. Setelah itu `tambah(6, 2)` dipanggil dan mengembalikan 8, sehingga `b = 8`.
        3. **Baris 20**, `cetak(b);` memanggil `cetak(8)`. Perulangan mencetak 8, 6, 4, 2 (turun 2 setiap kali) lalu pindah baris.
        4. **Baris 21**, `cetak(tambah(b, -a) + 1);` fungsi paling dalam dijalankan dahulu: `tambah(8, -6)` menghasilkan 2, lalu ditambah 1 menjadi 3, baru `cetak(3)` dipanggil dan mencetak 3, 1.
* **Pertanyaan 3:** Fungsi `hitungVolume` dideklarasikan dengan urutan parameter `(int tinggi, int a, int b)` dan dipanggil dengan `hitungVolume(t, p, l)`. Jika pemanggilan diubah menjadi `hitungVolume(p, l, t)`, apakah hasilnya berbeda? Mengapa? Berikan satu contoh fungsi lain yang hasilnya menjadi salah jika urutan argumennya tertukar. Apakah *compiler* dapat mendeteksi kesalahan tersebut? Bandingkan dengan pemanggilan `Menu(true, "Andi")` di Percobaan 2.
    * **Jawab:** Percobaan dengan kedua urutan argumen serta contoh fungsi `kurang`:
        ```java
        static int hitungLuas(int pjg, int lb) {
            return pjg * lb;
        }

        static int hitungVolume(int tinggi, int a, int b) {
            return hitungLuas(a, b) * tinggi;
        }

        static int kurang(int a, int b) {
            return a - b;
        }

        public static void main(String[] args) {
            int p = 4, l = 3, t = 5;
            System.out.println(hitungVolume(t, p, l));
            System.out.println(hitungVolume(p, l, t));
            System.out.println(kurang(10, 3));
            System.out.println(kurang(3, 10));
        }
        ```
        Output:
        ```
        60
        60
        7
        -7
        ```
        Hasil `hitungVolume(p, l, t)` **tidak berbeda** (tetap 60) karena rumus volume balok adalah perkalian tiga nilai (`a * b * tinggi`) dan perkalian bersifat komutatif, sehingga urutannya tidak memengaruhi hasil. Meski begitu, urutan tetap sebaiknya diikuti agar makna parameter (`tinggi`, `a`, `b`) tetap benar.

        Contoh fungsi yang hasilnya salah jika argumen tertukar adalah `kurang(int a, int b)`: `kurang(10, 3)` menghasilkan 7, sedangkan `kurang(3, 10)` menghasilkan -7. *Compiler* **tidak dapat** mendeteksi kesalahan ini karena kedua argumen bertipe sama (`int`), sehingga tidak ada pelanggaran tipe data. *Compiler* hanya memeriksa jumlah dan tipe argumen, bukan makna argumen. Berbeda dengan `Menu(true, "Andi")` pada Percobaan 2, yang langsung *error* karena tipe argumennya berbeda (`boolean` dan `String`) sehingga tidak cocok dengan parameter `(String, boolean)`.
* **Pertanyaan 4:** Tambahkan fungsi `hitungLuasPermukaanBalok(int p, int l, int t)` yang memanfaatkan fungsi `hitungLuas`. Kemudian gunakan program tersebut untuk menghitung luas permukaan dan volume 3 balok dengan ukuran berbeda. Bandingkan jika hal yang sama dilakukan pada versi tanpa fungsi: versi mana yang kodenya lebih ringkas dan lebih mudah diperbaiki jika ada rumus yang salah? Jelaskan alasannya.
    * **Jawab:** Rumus luas permukaan balok adalah 2 x (pl + pt + lt):
        ```java
        static int hitungLuas(int pjg, int lb) {
            int Luas = pjg * lb;
            return Luas;
        }

        static int hitungVolume(int tinggi, int a, int b) {
            int volume = hitungLuas(a, b) * tinggi;
            return volume;
        }

        static int hitungLuasPermukaanBalok(int p, int l, int t) {
            return 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
        }

        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);

            for (int i = 1; i <= 3; i++) {
                System.out.println("Balok ke-" + i);

                System.out.println("Masukkan panjang");
                int p = input.nextInt();
                System.out.println("Masukkan lebar");
                int l = input.nextInt();
                System.out.println("Masukkan tinggi");
                int t = input.nextInt();

                System.out.println("Luas Permukaan Balok adalah " + hitungLuasPermukaanBalok(p, l, t));
                System.out.println("Volume Balok adalah " + hitungVolume(t, p, l));
            }

            input.close();
        }
        ```
        Output untuk tiga balok (4 x 3 x 5, 2 x 2 x 2, dan 10 x 5 x 3):
        ```
        Balok ke-1
        Masukkan panjang
        4
        Masukkan lebar
        3
        Masukkan tinggi
        5
        Luas Permukaan Balok adalah 94
        Volume Balok adalah 60
        Balok ke-2
        Masukkan panjang
        2
        Masukkan lebar
        2
        Masukkan tinggi
        2
        Luas Permukaan Balok adalah 24
        Volume Balok adalah 8
        Balok ke-3
        Masukkan panjang
        10
        Masukkan lebar
        5
        Masukkan tinggi
        3
        Luas Permukaan Balok adalah 190
        Volume Balok adalah 150
        ```
        Versi **dengan fungsi** lebih ringkas dan lebih mudah diperbaiki. Rumus luas, volume, dan luas permukaan cukup ditulis satu kali lalu dipanggil untuk setiap balok. Jika ada rumus yang salah, perbaikan hanya dilakukan di satu fungsi dan berlaku untuk semua pemanggilan. Pada versi **tanpa fungsi**, rumus harus disalin untuk masing-masing dari 3 balok (rumus luas permukaan yang panjang ikut diulang), sehingga kode lebih panjang. Jika ada rumus salah, harus diperbaiki di 3 tempat dan ada risiko ada yang terlewat atau salah ketik.
---

## 3. TUGAS
### 3.1 Tugas 1: Program Bangun Ruang (Tabung dan Kerucut)

Nomor absen 27 adalah **ganjil**, sehingga dibuat class `TabungKerucut27` dengan fungsi `luasLingkaran`, `volumeTabung` (memanggil `luasLingkaran`), `luasPermukaanTabung` (memanggil `luasLingkaran`), dan `volumeKerucut` (memanggil `volumeTabung` lalu dibagi 3). Fungsi `main` menampilkan menu berulang dan berhenti ketika pengguna memilih 0.

**Soal:** Buatlah program bangun ruang sesuai nomor absen Anda. Pada setiap varian, minimal ada satu fungsi yang memanggil fungsi lain.
> a. Nomor absen **ganjil**: buat class `TabungKerucutNoAbsen` dengan fungsi `luasLingkaran(double r)` yang mengembalikan luas lingkaran, `volumeTabung(double r, double t)` yang memanggil fungsi `luasLingkaran`, `luasPermukaanTabung(double r, double t)`, dan `volumeKerucut(double r, double t)` yang memanggil fungsi `volumeTabung` lalu membaginya dengan 3.
> b. Nomor absen genap: buat class `KubusLimasNoAbsen` (tidak dikerjakan karena nomor absen 27 ganjil).
> c. Fungsi `main` menampilkan menu pilihan perhitungan secara berulang, membaca input yang diperlukan, memanggil fungsi yang sesuai, dan berhenti ketika pengguna memilih 0.

#### 3.1.1 Kode Program Java
```java
package Jobsheet12;

import java.util.Locale;
import java.util.Scanner;

public class TabungKerucut27 {
    static double luasLingkaran(double r) {
        return Math.PI * r * r;
    }

    static double volumeTabung(double r, double t) {
        return luasLingkaran(r) * t;
    }

    static double luasPermukaanTabung(double r, double t) {
        return 2 * luasLingkaran(r) + 2 * Math.PI * r * t;
    }

    static double volumeKerucut(double r, double t) {
        return volumeTabung(r, t) / 3;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);
        int pilihan;

        do {
            System.out.println("\n===== MENU PERHITUNGAN =====");
            System.out.println("1. Luas lingkaran");
            System.out.println("2. Volume tabung");
            System.out.println("3. Luas permukaan tabung");
            System.out.println("4. Volume kerucut");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = sc.nextInt();

            if (pilihan >= 1 && pilihan <= 4) {
                System.out.print("Masukkan jari-jari: ");
                double r = sc.nextDouble();
                double t = 0;

                if (pilihan != 1) {
                    System.out.print("Masukkan tinggi: ");
                    t = sc.nextDouble();
                }

                switch (pilihan) {
                    case 1:
                        System.out.printf("Luas lingkaran = %.2f%n", luasLingkaran(r));
                        break;
                    case 2:
                        System.out.printf("Volume tabung = %.2f%n", volumeTabung(r, t));
                        break;
                    case 3:
                        System.out.printf("Luas permukaan tabung = %.2f%n", luasPermukaanTabung(r, t));
                        break;
                    case 4:
                        System.out.printf("Volume kerucut = %.2f%n", volumeKerucut(r, t));
                        break;
                }
            } else if (pilihan != 0) {
                System.out.println("Menu tidak tersedia");
            }
        } while (pilihan != 0);

        System.out.println("Program selesai.");
        sc.close();
    }
}
```
#### 3.1.2 Hasil Running / Screenshot Output
Berikut contoh *output* untuk jari-jari 7 dan tinggi 10 (termasuk pilihan menu yang tidak tersedia dan keluar dengan 0):
```
===== MENU PERHITUNGAN =====
1. Luas lingkaran
2. Volume tabung
3. Luas permukaan tabung
4. Volume kerucut
0. Keluar
Pilih menu: 1
Masukkan jari-jari: 7
Luas lingkaran = 153.94

... (menu ditampilkan kembali) ...
Pilih menu: 2
Masukkan jari-jari: 7
Masukkan tinggi: 10
Volume tabung = 1539.38

... (menu ditampilkan kembali) ...
Pilih menu: 3
Masukkan jari-jari: 7
Masukkan tinggi: 10
Luas permukaan tabung = 747.70

... (menu ditampilkan kembali) ...
Pilih menu: 4
Masukkan jari-jari: 7
Masukkan tinggi: 10
Volume kerucut = 513.13

... (menu ditampilkan kembali) ...
Pilih menu: 9
Menu tidak tersedia

... (menu ditampilkan kembali) ...
Pilih menu: 0
Program selesai.
```
![Tugas 1]()

---

### 3.2 Tugas 2: Bank Sampah

Class `BankSampah27` berisi fungsi `inputSetoran` (mengembalikan `double[]`), `tampilSetoran`, `totalSetoran`, `hitungSaldo` (harga Rp3.000 per kg), dan `nasabahTerbanyak` (mengembalikan indeks). Fungsi `main` membaca jumlah nasabah N lalu memanggil seluruh fungsi tersebut.

**Soal:** Sebuah bank sampah mencatat berat setoran sampah (kg) dari **N** nasabah. Buatlah class `BankSampahNoAbsen` yang di dalamnya terdapat fungsi-fungsi berikut:
> a. `inputSetoran`: menerima parameter `n` (jumlah nasabah), membaca berat setoran tiap nasabah dari input pengguna, dan mengembalikan array berisi data setoran (return tipe `double[]`).
> b. `tampilSetoran`: menerima parameter berupa array setoran dan menampilkan berat setoran setiap nasabah.
> c. `totalSetoran`: menerima parameter berupa array setoran, menghitung dan mengembalikan total berat setoran seluruh nasabah (return tipe `double`).
> d. `hitungSaldo`: menerima parameter berat setoran (kg) dan harga per kg, mengembalikan saldo dalam rupiah (return tipe `double`). Gunakan harga Rp3.000 per kg dan tampilkan saldo setiap nasabah.
> e. `nasabahTerbanyak`: menerima parameter berupa array setoran dan mengembalikan indeks nasabah dengan setoran terbesar (return tipe `int`).
> f. `main`: membaca nilai N (jumlah nasabah) dari input pengguna, memanggil seluruh fungsi di atas dan menampilkan hasilnya.

#### 3.2.1 Kode Program Java
```java
package Jobsheet12;

import java.util.Locale;
import java.util.Scanner;

public class BankSampah27 {
    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    static double[] inputSetoran(int n) {
        double[] setoran = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = sc.nextDouble();
        }

        return setoran;
    }

    static void tampilSetoran(double[] setoran) {
        System.out.println("\n=== DATA SETORAN ===");
        for (int i = 0; i < setoran.length; i++) {
            System.out.printf("Nasabah ke-%d : %.2f kg%n", (i + 1), setoran[i]);
        }
    }

    static double totalSetoran(double[] setoran) {
        double total = 0;

        for (double berat : setoran) {
            total += berat;
        }

        return total;
    }

    static double hitungSaldo(double berat, double hargaPerKg) {
        return berat * hargaPerKg;
    }

    static int nasabahTerbanyak(double[] setoran) {
        int idxTerbesar = 0;

        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[idxTerbesar]) {
                idxTerbesar = i;
            }
        }

        return idxTerbesar;
    }

    public static void main(String[] args) {
        final double HARGA_PER_KG = 3000;

        System.out.print("Masukkan jumlah nasabah: ");
        int n = sc.nextInt();

        double[] setoran = inputSetoran(n);
        tampilSetoran(setoran);

        System.out.printf("%nTotal setoran seluruh nasabah : %.2f kg%n", totalSetoran(setoran));

        System.out.println("\n=== SALDO NASABAH (Rp3.000 per kg) ===");
        for (int i = 0; i < setoran.length; i++) {
            System.out.printf("Nasabah ke-%d : Rp%.0f%n", (i + 1), hitungSaldo(setoran[i], HARGA_PER_KG));
        }

        int idx = nasabahTerbanyak(setoran);
        System.out.printf("%nNasabah dengan setoran terbanyak : nasabah ke-%d (%.2f kg)%n", (idx + 1), setoran[idx]);
    }
}
```
#### 3.2.2 Hasil Running / Screenshot Output
Contoh *output* untuk 3 nasabah dengan setoran 12,5 kg, 8 kg, dan 20 kg:
```
Masukkan jumlah nasabah: 3
Berat setoran nasabah ke-1 (kg): 12.5
Berat setoran nasabah ke-2 (kg): 8
Berat setoran nasabah ke-3 (kg): 20

=== DATA SETORAN ===
Nasabah ke-1 : 12.50 kg
Nasabah ke-2 : 8.00 kg
Nasabah ke-3 : 20.00 kg

Total setoran seluruh nasabah : 40.50 kg

=== SALDO NASABAH (Rp3.000 per kg) ===
Nasabah ke-1 : Rp37500
Nasabah ke-2 : Rp24000
Nasabah ke-3 : Rp60000

Nasabah dengan setoran terbanyak : nasabah ke-3 (20.00 kg)
```
![Tugas 2]()

---

### 3.3 Tugas 3: Rekap Laundry Pak Rudi

Class `RekapLaundry27` menyimpan berat cucian dalam array 2 dimensi `data` (baris = layanan, kolom = hari), serta array 1 dimensi untuk nama layanan, nama hari, dan harga per kg. Fungsi yang dibuat: `inputData`, `tampilTabel`, `totalPerLayanan`, `tampilLayananTertinggi`, `hariTersibuk`, dan `tampilPendapatan`.

**Soal:** Pak Rudi mengelola usaha laundry. Berikut adalah rekap berat cucian (kg) untuk 4 jenis layanan selama 6 hari:

| Layanan | Harga/kg | Senin | Selasa | Rabu | Kamis | Jumat | Sabtu |
|---|---|---|---|---|---|---|---|
| Cuci Kering | Rp6.000 | 12 | 15 | 10 | 18 | 20 | 25 |
| Cuci Setrika | Rp8.000 | 20 | 18 | 22 | 15 | 30 | 35 |
| Setrika Saja | Rp5.000 | 8 | 5 | 10 | 7 | 6 | 12 |
| Express | Rp12.000 | 3 | 6 | 2 | 5 | 8 | 10 |

> a. Buatlah class `RekapLaundryNoAbsen` yang digunakan untuk menyimpan dan mengolah data di atas menggunakan array 2 dimensi, serta array 1 dimensi untuk nama layanan dan harga per kg. Di dalam class tersebut, buat dan gunakan fungsi untuk menginputkan data berat cucian setiap layanan untuk setiap hari, menampilkan seluruh data dalam bentuk tabel, `totalPerLayanan(int[][] data, int idxLayanan)` yang mengembalikan total berat cucian satu layanan selama 6 hari, menampilkan layanan dengan total berat cucian tertinggi (nama layanan dan totalnya), `hariTersibuk(int[][] data)` yang mengembalikan indeks hari dengan total berat cucian terbesar, serta menghitung dan menampilkan pendapatan setiap layanan dan total pendapatan selama 6 hari. Gunakan fungsi `main` untuk memanggil seluruh fungsi tersebut dan menampilkan hasilnya.
> b. Modifikasi program pada 3 (a) sehingga jumlah layanan dan jumlah hari dibaca dari input pengguna. Untuk setiap layanan, nama layanan dan harga per kg juga dibaca dari input pengguna, sedangkan hari cukup ditampilkan sebagai Hari ke-1, Hari ke-2, dan seterusnya. Sesuaikan ukuran array dan proses perhitungan agar tetap berjalan dengan benar.

#### 3.3.1 Kode Program Java (a)
```java
package Jobsheet12;

import java.util.Scanner;

public class RekapLaundry27 {
    static Scanner sc = new Scanner(System.in);

    static String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};
    static String[] layanan = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
    static int[] harga = {6000, 8000, 5000, 12000};

    static void inputData(int[][] data) {
        for (int i = 0; i < data.length; i++) {
            System.out.println("Layanan " + layanan[i] + ":");
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("  Berat cucian hari " + hari[j] + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void tampilTabel(int[][] data) {
        System.out.printf("%-15s", "Layanan");
        for (String h : hari) {
            System.out.printf("%8s", h);
        }
        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-15s", layanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%8d", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;

        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }

        return total;
    }

    static void tampilLayananTertinggi(int[][] data) {
        int idxTertinggi = 0;

        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, idxTertinggi)) {
                idxTertinggi = i;
            }
        }

        System.out.println("Layanan dengan total cucian tertinggi: " + layanan[idxTertinggi]
                + " (" + totalPerLayanan(data, idxTertinggi) + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int idxTersibuk = 0;
        int totalTerbesar = -1;

        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;

            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }

            if (totalHari > totalTerbesar) {
                totalTerbesar = totalHari;
                idxTersibuk = j;
            }
        }

        return idxTersibuk;
    }

    static void tampilPendapatan(int[][] data) {
        int totalPendapatan = 0;

        System.out.println("Pendapatan setiap layanan:");
        for (int i = 0; i < data.length; i++) {
            int pendapatan = totalPerLayanan(data, i) * harga[i];
            totalPendapatan += pendapatan;
            System.out.printf("%-15s: %3d kg x Rp%d = Rp%d%n", layanan[i], totalPerLayanan(data, i), harga[i], pendapatan);
        }
        System.out.println("Total pendapatan selama " + data[0].length + " hari: Rp" + totalPendapatan);
    }

    public static void main(String[] args) {
        int[][] data = new int[layanan.length][hari.length];

        inputData(data);

        System.out.println("\n=== REKAP BERAT CUCIAN (kg) ===");
        tampilTabel(data);

        System.out.println();
        tampilLayananTertinggi(data);

        int idxHari = hariTersibuk(data);
        int totalHari = 0;
        for (int i = 0; i < data.length; i++) {
            totalHari += data[i][idxHari];
        }
        System.out.println("Hari tersibuk: " + hari[idxHari] + " (" + totalHari + " kg)");

        System.out.println();
        tampilPendapatan(data);
    }
}
```
#### 3.3.2 Hasil Running / Screenshot Output (a)
Contoh *output* dengan memasukkan data pada tabel soal (24 angka):
```
Layanan Cuci Kering:
  Berat cucian hari Senin (kg): 12
  Berat cucian hari Selasa (kg): 15
  Berat cucian hari Rabu (kg): 10
  Berat cucian hari Kamis (kg): 18
  Berat cucian hari Jumat (kg): 20
  Berat cucian hari Sabtu (kg): 25
Layanan Cuci Setrika:
  Berat cucian hari Senin (kg): 20
  Berat cucian hari Selasa (kg): 18
  Berat cucian hari Rabu (kg): 22
  Berat cucian hari Kamis (kg): 15
  Berat cucian hari Jumat (kg): 30
  Berat cucian hari Sabtu (kg): 35
Layanan Setrika Saja:
  Berat cucian hari Senin (kg): 8
  Berat cucian hari Selasa (kg): 5
  Berat cucian hari Rabu (kg): 10
  Berat cucian hari Kamis (kg): 7
  Berat cucian hari Jumat (kg): 6
  Berat cucian hari Sabtu (kg): 12
Layanan Express:
  Berat cucian hari Senin (kg): 3
  Berat cucian hari Selasa (kg): 6
  Berat cucian hari Rabu (kg): 2
  Berat cucian hari Kamis (kg): 5
  Berat cucian hari Jumat (kg): 8
  Berat cucian hari Sabtu (kg): 10

=== REKAP BERAT CUCIAN (kg) ===
Layanan           Senin  Selasa    Rabu   Kamis   Jumat   Sabtu
Cuci Kering          12      15      10      18      20      25
Cuci Setrika         20      18      22      15      30      35
Setrika Saja          8       5      10       7       6      12
Express               3       6       2       5       8      10

Layanan dengan total cucian tertinggi: Cuci Setrika (140 kg)
Hari tersibuk: Sabtu (82 kg)

Pendapatan setiap layanan:
Cuci Kering    : 100 kg x Rp6000 = Rp600000
Cuci Setrika   : 140 kg x Rp8000 = Rp1120000
Setrika Saja   :  48 kg x Rp5000 = Rp240000
Express        :  34 kg x Rp12000 = Rp408000
Total pendapatan selama 6 hari: Rp2368000
```
![Tugas 3a]()

Hasil sesuai perhitungan manual: total Cuci Setrika 20+18+22+15+30+35 = 140 kg (tertinggi), hari Sabtu 25+35+12+10 = 82 kg (tersibuk), dan total pendapatan 600.000 + 1.120.000 + 240.000 + 408.000 = Rp2.368.000.

#### 3.3.3 Kode Program Java (b)
Pada modifikasi ini jumlah layanan, jumlah hari, nama layanan, dan harga per kg dibaca dari input pengguna. Ukuran array dibuat setelah jumlahnya diketahui, semua perulangan memakai `length`, dan hari ditampilkan sebagai "Hari ke-1", "Hari ke-2", dan seterusnya. Versi ini menggantikan versi (a).
```java
package Jobsheet12;

import java.util.Scanner;

public class RekapLaundry27 {
    static Scanner sc = new Scanner(System.in);

    static void inputLayanan(String[] layanan, int[] harga) {
        for (int i = 0; i < layanan.length; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + ": ");
            layanan[i] = sc.nextLine();
            System.out.print("Harga per kg " + layanan[i] + ": ");
            harga[i] = sc.nextInt();
            sc.nextLine();
        }
    }

    static void inputData(int[][] data, String[] layanan) {
        for (int i = 0; i < data.length; i++) {
            System.out.println("Layanan " + layanan[i] + ":");
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("  Berat cucian Hari ke-" + (j + 1) + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void tampilTabel(int[][] data, String[] layanan) {
        System.out.printf("%-15s", "Layanan");
        for (int j = 0; j < data[0].length; j++) {
            System.out.printf("%11s", "Hari ke-" + (j + 1));
        }
        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-15s", layanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%11d", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;

        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }

        return total;
    }

    static void tampilLayananTertinggi(int[][] data, String[] layanan) {
        int idxTertinggi = 0;

        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, idxTertinggi)) {
                idxTertinggi = i;
            }
        }

        System.out.println("Layanan dengan total cucian tertinggi: " + layanan[idxTertinggi]
                + " (" + totalPerLayanan(data, idxTertinggi) + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int idxTersibuk = 0;
        int totalTerbesar = -1;

        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;

            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }

            if (totalHari > totalTerbesar) {
                totalTerbesar = totalHari;
                idxTersibuk = j;
            }
        }

        return idxTersibuk;
    }

    static void tampilPendapatan(int[][] data, String[] layanan, int[] harga) {
        int totalPendapatan = 0;

        System.out.println("Pendapatan setiap layanan:");
        for (int i = 0; i < data.length; i++) {
            int pendapatan = totalPerLayanan(data, i) * harga[i];
            totalPendapatan += pendapatan;
            System.out.printf("%-15s: %3d kg x Rp%d = Rp%d%n", layanan[i], totalPerLayanan(data, i), harga[i], pendapatan);
        }
        System.out.println("Total pendapatan selama " + data[0].length + " hari: Rp" + totalPendapatan);
    }

    public static void main(String[] args) {
        System.out.print("Masukkan jumlah layanan: ");
        int jumlahLayanan = sc.nextInt();
        System.out.print("Masukkan jumlah hari: ");
        int jumlahHari = sc.nextInt();
        sc.nextLine();

        String[] layanan = new String[jumlahLayanan];
        int[] harga = new int[jumlahLayanan];
        int[][] data = new int[jumlahLayanan][jumlahHari];

        inputLayanan(layanan, harga);
        inputData(data, layanan);

        System.out.println("\n=== REKAP BERAT CUCIAN (kg) ===");
        tampilTabel(data, layanan);

        System.out.println();
        tampilLayananTertinggi(data, layanan);

        int idxHari = hariTersibuk(data);
        int totalHari = 0;
        for (int i = 0; i < data.length; i++) {
            totalHari += data[i][idxHari];
        }
        System.out.println("Hari tersibuk: Hari ke-" + (idxHari + 1) + " (" + totalHari + " kg)");

        System.out.println();
        tampilPendapatan(data, layanan, harga);
    }
}
```
#### 3.3.4 Hasil Running / Screenshot Output (b)
Contoh *output* dengan 2 layanan dan 3 hari:
```
Masukkan jumlah layanan: 2
Masukkan jumlah hari: 3
Nama layanan ke-1: Cuci Kering
Harga per kg Cuci Kering: 6000
Nama layanan ke-2: Express
Harga per kg Express: 12000
Layanan Cuci Kering:
  Berat cucian Hari ke-1 (kg): 12
  Berat cucian Hari ke-2 (kg): 15
  Berat cucian Hari ke-3 (kg): 10
Layanan Express:
  Berat cucian Hari ke-1 (kg): 3
  Berat cucian Hari ke-2 (kg): 6
  Berat cucian Hari ke-3 (kg): 2

=== REKAP BERAT CUCIAN (kg) ===
Layanan          Hari ke-1  Hari ke-2  Hari ke-3
Cuci Kering             12         15         10
Express                  3          6          2

Layanan dengan total cucian tertinggi: Cuci Kering (37 kg)
Hari tersibuk: Hari ke-2 (21 kg)

Pendapatan setiap layanan:
Cuci Kering    :  37 kg x Rp6000 = Rp222000
Express        :  11 kg x Rp12000 = Rp132000
Total pendapatan selama 3 hari: Rp354000
```
![Tugas 3b]()

---

## 4. KESIMPULAN
* Fungsi adalah blok kode bernama yang dapat dipanggil berulang kali sehingga program lebih ringkas, terstruktur, dan mudah diperbaiki karena logika cukup ditulis di satu tempat.
* Fungsi yang dipanggil dari `main` (fungsi static) harus dideklarasikan `static`. Urutan penulisan fungsi di dalam *class* tidak memengaruhi urutan eksekusi, karena eksekusi dimulai dari `main` dan mengikuti pemanggilan.
* Parameter adalah variabel pada deklarasi fungsi, sedangkan argumen adalah nilai yang dikirim saat pemanggilan. Argumen harus sesuai dengan parameter dalam hal jumlah, urutan, dan tipe data. Java memakai *pass by value* sehingga perubahan pada parameter tidak memengaruhi variabel asalnya.
* Fungsi yang bertipe selain `void` wajib memakai `return` untuk mengembalikan nilai, dan pemanggil dapat menyimpan nilai tersebut ke variabel untuk dipakai lebih lanjut.
* Parameter *varargs* (`tipe...`) memungkinkan fungsi menerima nol sampai banyak argumen dan diperlakukan sebagai array. Parameter ini harus berada di posisi terakhir dan hanya boleh satu per fungsi.
* Fungsi dapat memanggil fungsi lain (misalnya `hitungVolume` memanggil `hitungLuas`) sehingga rumus dapat dipakai ulang. Compiler hanya memeriksa jumlah dan tipe argumen, bukan makna, sehingga urutan argumen yang tertukar pada tipe sama tidak terdeteksi.
* Array dan array 2 dimensi dapat dikirim sebagai parameter dan dikembalikan dari fungsi (misalnya `double[]` pada bank sampah dan `int[][]` pada rekap laundry).