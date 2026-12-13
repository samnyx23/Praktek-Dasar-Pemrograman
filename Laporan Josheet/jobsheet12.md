# Jobsheet 12 – Fungsi 1

**Mata Kuliah:** Dasar Pemrograman 2026
**Nama:** Subhan Akbar Mashuri
**Kelas:** TI-1D

> Catatan: bagian `NoAbsen` pada nama class/fungsi diganti dengan nomor absen **27** (contoh: `Kafe27`, `hitungTotalHarga27`).
> Pada tiap percobaan, bagian **Kode Program** berisi kode dasar sesuai langkah jobsheet. Kode modifikasi dari pertanyaan ditulis di bagian **Jawaban Pertanyaan**.

---

## 2.1 Percobaan 1: Membuat Fungsi Tanpa Parameter

### Kode Program (`Kafe27.java`)

```java
public class Kafe27 {

    public static void Menu() {
        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("===========================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }

    public static void main(String[] args) {
        Menu();
    }
}
```

### Contoh Output

```
===== MENU RESTO KAFE =====
1. Kopi Hitam - Rp 15,000
2. Cappuccino - Rp 20,000
3. Latte - Rp 22,000
4. Teh Tarik - Rp 12,000
5. Roti Bakar - Rp 10,000
6. Mie Goreng - Rp 18,000
===========================
Silakan pilih menu yang Anda inginkan.
```

**Screenshot (Output Percobaan 1):**

![Output Percobaan 1](https://github.com/samnyx23/Praktek-Dasar-Pemrograman/blob/374785ab250c8f16b31ef313cd4b191fc5873ddd/screenshot/Jobsheet%2012/p1-output.png)

### Jawaban Pertanyaan

**1. Apakah fungsi tanpa parameter selalu harus bertipe `void`?**

Tidak. Tipe fungsi ditentukan oleh **ada atau tidaknya nilai yang dikembalikan**, bukan oleh ada atau tidaknya parameter. Fungsi `void` tidak mengembalikan nilai. Fungsi tanpa parameter boleh bertipe `int`, `double`, `String`, dan lainnya selama ada perintah `return`.

Contoh fungsi tanpa parameter yang mengembalikan nilai:

```java
public static int jumlahMenu() {
    return 6;
}

public static void main(String[] args) {
    int n = jumlahMenu();
    System.out.println("Jumlah menu di kafe: " + n);
}
```

Output:

```
Jumlah menu di kafe: 6
```

**2. Memanggil `Menu()` tiga kali, perbandingan jumlah baris, dan keuntungan fungsi**

Kode pemanggilan:

```java
public static void main(String[] args) {
    Menu();
    Menu();
    Menu();
}
```

Hasilnya, daftar menu tampil tiga kali berturut-turut.

| Cara | Jumlah baris di `main` |
|---|---|
| Dengan fungsi | 3 baris (`Menu();` x3), ditambah 11 baris definisi fungsi yang ditulis **sekali** |
| Tanpa fungsi | 9 baris `println` x 3 = **27 baris** |

Keuntungan menggunakan fungsi:
- Kode lebih ringkas karena tidak perlu menulis ulang perintah yang sama.
- Dapat dipanggil berulang kali (*reusable*).
- Mudah dirawat. Jika isi menu berubah, cukup mengubah di satu tempat.
- `main` lebih mudah dibaca karena dipecah menjadi bagian-bagian yang bernama.

**3. Menghapus kata kunci `static` pada `Menu()`**

Error yang muncul saat kompilasi:

```
error: non-static method Menu() cannot be referenced from a static context
```

Penyebab: `main` bersifat `static`, artinya dijalankan tanpa membuat objek dari class. Fungsi tanpa `static` adalah fungsi milik **objek** (*instance method*), sehingga hanya bisa dipanggil lewat objek. Fungsi non-static tidak bisa dipanggil langsung dari konteks static. Solusinya adalah menambahkan `static` kembali, atau memanggilnya melalui objek (`new Kafe27().Menu();`).

**4. Memindahkan `Menu()` ke bawah `main`**

Hasilnya **tidak berubah**, menu tetap tampil.

Alur eksekusi:
1. Program dijalankan, JVM mencari fungsi `main(String[] args)` sebagai titik awal.
2. Eksekusi dimulai dari baris pertama di dalam `main`, yaitu `Menu();`.
3. Eksekusi melompat ke deklarasi fungsi `Menu()` dan menjalankan semua `println` di dalamnya.
4. Setelah selesai, eksekusi kembali ke `main`, tidak ada baris lagi, program berhenti.

Urutan penulisan tidak memengaruhi urutan eksekusi karena kompiler membaca seluruh isi class lebih dulu, sehingga semua fungsi sudah dikenal. Urutan eksekusi ditentukan oleh **titik awal `main` dan urutan pemanggilan**, bukan oleh letak penulisan fungsi.

---

## 2.2 Percobaan 2: Membuat Fungsi Dengan Parameter

### Kode Program (`Kafe27.java`)

```java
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
        System.out.println("===========================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }

    public static void main(String[] args) {
        Menu("Andi", true);
    }
}
```

### Contoh Output (`Menu("Andi", true)`)


**Screenshot (Output Percobaan 2):**

![Output Percobaan 2](https://github.com/samnyx23/Praktek-Dasar-Pemrograman/blob/374785ab250c8f16b31ef313cd4b191fc5873ddd/screenshot/Jobsheet%2012/p2-output.png)

### Jawaban Pertanyaan

**1. Kegunaan parameter dan pengaruh nilai dari `main`**

Parameter berguna untuk **menerima data dari luar fungsi** sehingga satu fungsi dapat menghasilkan perilaku berbeda tergantung data yang dikirim, tanpa harus menulis fungsi baru.

- `namaPelanggan` menentukan nama yang muncul pada kalimat sapaan.
- `isMember` menentukan kondisi `if`. Jika `true`, pesan diskon member ditampilkan. Jika `false`, pesan tersebut dilewati.

Perbandingan hasil:

| Pemanggilan | Output |
|---|---|
| `Menu("Andi", true)` | `Selamat datang, Andi!` lalu muncul pesan diskon member, kemudian daftar menu |
| `Menu("Budi", false)` | `Selamat datang, Budi!` **tanpa** pesan diskon member, langsung daftar menu |

Output `Menu("Budi", false)`:

```
Selamat datang, Budi!
===== MENU RESTO KAFE =====
...
```

**2. Perbedaan parameter dan argumen**

- **Parameter** adalah variabel yang ditulis pada **deklarasi** fungsi, yaitu `String namaPelanggan` dan `boolean isMember` pada `Menu(String namaPelanggan, boolean isMember)`. Parameter berfungsi sebagai wadah/penampung.
- **Argumen** adalah **nilai sebenarnya** yang dikirim saat **pemanggilan**, yaitu `"Andi"` dan `true` pada `Menu("Andi", true)`.

Saat fungsi dipanggil, `"Andi"` disalin ke `namaPelanggan` dan `true` disalin ke `isMember`.

**3. Pemanggilan `Menu()` dan `Menu(true, "Andi")`**

`Menu()`:

```
error: method Menu in class Kafe27 cannot be applied to given types;
  required: String,boolean
  found:    no arguments
  reason: actual and formal argument lists differ in length
```

`Menu(true, "Andi")`:

```
error: incompatible types: boolean cannot be converted to String
```

(Pada beberapa versi Java, pesannya berbentuk `cannot be applied to given types ... reason: argument mismatch; boolean cannot be converted to String`.)

Aturan yang harus dipenuhi argumen saat memanggil fungsi:
1. **Jumlah** argumen harus sama dengan jumlah parameter.
2. **Tipe data** tiap argumen harus sesuai (atau dapat dikonversi) dengan tipe parameternya.
3. **Urutan** argumen harus sama dengan urutan parameter pada deklarasi.

**4. Modifikasi: parameter `jamKunjung`, input Scanner, dan uji**

```java
import java.util.Scanner;

public class Kafe27 {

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
        System.out.println("===========================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nama pelanggan : ");
        String nama = sc.nextLine();
        System.out.print("Member (y/n)   : ");
        boolean member = sc.nextLine().equalsIgnoreCase("y");
        System.out.print("Jam kunjung    : ");
        int jam = sc.nextInt();

        Menu(nama, member, jam);
    }
}
```

Output uji (Budi, member, pukul 15):

```
Nama pelanggan : Budi
Member (y/n)   : y
Jam kunjung    : 15
Selamat datang, Budi!
Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!
Happy Hour! Diskon 20% untuk semua minuman
===== MENU RESTO KAFE =====
1. Kopi Hitam - Rp 15,000
2. Cappuccino - Rp 20,000
3. Latte - Rp 22,000
4. Teh Tarik - Rp 12,000
5. Roti Bakar - Rp 10,000
6. Mie Goreng - Rp 18,000
===========================
Silakan pilih menu yang Anda inginkan.
```

**5. Potongan kode `ubahNama()`**

Output:

```
Di dalam fungsi: Tamu
Di main: Andi
```

Perubahan `nama` di dalam `ubahNama()` tidak memengaruhi `nama` di `main` karena Java menggunakan **pass by value**. Saat fungsi dipanggil, yang dikirim adalah **salinan nilai** dari variabel `nama` di `main`. Parameter `nama` pada `ubahNama()` adalah variabel lokal terpisah. Mengisi ulang `nama = "Tamu"` hanya mengubah variabel lokal tersebut, dan variabel di `main` tidak tersentuh.

Jadi, **parameter tidak sama dengan variabel di `main`**. Keduanya variabel berbeda yang kebetulan bernama sama dan hanya berisi nilai awal yang sama. Masing-masing hanya dikenal di dalam fungsinya sendiri (*scope* lokal).

---

## 2.3 Percobaan 3: Membuat Fungsi dengan Nilai Kembalian

### Kode Program (`Kafe27.java`)

```java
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
        System.out.println("===========================");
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

### Contoh Output

```
Selamat datang, Andi!
Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!
===== MENU RESTO KAFE =====
1. Kopi Hitam - Rp 15,000
2. Cappuccino - Rp 20,000
3. Latte - Rp 22,000
4. Teh Tarik - Rp 12,000
5. Roti Bakar - Rp 10,000
6. Mie Goreng - Rp 18,000
===========================
Silakan pilih menu yang Anda inginkan.

Masukkan nomor menu yang ingin Anda pesan: 2
Masukkan jumlah item yang ingin dipesan: 3
Total harga untuk pesanan Anda: Rp60000
```

**Screenshot (Output Percobaan 3):**

![Output Percobaan 3](https://github.com/samnyx23/Praktek-Dasar-Pemrograman/blob/374785ab250c8f16b31ef313cd4b191fc5873ddd/screenshot/Jobsheet%2012/p3-output.png)

Pengecekan: Cappuccino Rp20.000 x 3 = Rp60.000 (sesuai).

### Jawaban Pertanyaan

**1. Tipe data kembalian, parameter, dan kapan fungsi butuh nilai kembalian**

| Bagian | Tipe | Arti dalam program kafe |
|---|---|---|
| Nilai kembalian | `int` | Total harga pesanan dalam rupiah |
| `pilihanMenu` | `int` | Nomor menu yang dipilih (1-6), dipakai sebagai indeks `hargaItems[pilihanMenu - 1]` |
| `banyakItem` | `int` | Jumlah porsi yang dipesan |

`Menu()` bertipe `void` karena tugasnya hanya **menampilkan** daftar menu dan tidak ada hasil yang perlu dibawa kembali ke pemanggil. Sedangkan `hitungTotalHarga27` bertipe `int` karena hasilnya **dibutuhkan lagi** oleh `main` (disimpan ke `totalBayar` lalu ditampilkan).

Fungsi **membutuhkan** nilai kembalian jika hasilnya akan dipakai lagi oleh pemanggil (disimpan, dihitung lanjut, atau dikirim ke fungsi lain). Fungsi **tidak membutuhkan** nilai kembalian jika hanya melakukan aksi, seperti mencetak ke layar.

**2. Dua percobaan**

| Percobaan | Hasil |
|---|---|
| a. Memanggil `hitungTotalHarga27(...)` tanpa menyimpan ke `totalBayar` | **Tidak error**. Program tetap berjalan, tetapi nilai kembalian dibuang sehingga totalnya tidak bisa ditampilkan atau dipakai. |
| b. Menghapus `return hargaTotal;` | **Error** saat kompilasi: `error: missing return statement` |


Kesimpulan aturan `return`:
- Fungsi yang bertipe bukan `void` **wajib** mengembalikan nilai (`return`) pada setiap jalur eksekusinya.
- Pemanggil **boleh** mengabaikan nilai kembalian, tetapi fungsinya tetap harus menyediakan `return`.

**3. Memasukkan nomor menu 7 dan 0**

Error yang muncul:

```
Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 6 out of bounds for length 6     (menu 7)
Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index -1 out of bounds for length 6    (menu 0)
```

**Screenshot (Error P3 Pertanyaan 3):**

![Error P3 Pertanyaan 3](https://github.com/samnyx23/Praktek-Dasar-Pemrograman/blob/374785ab250c8f16b31ef313cd4b191fc5873ddd/screenshot/Jobsheet%2012/p3-q3-error-index.png)

Penyebab: array `hargaItems` hanya punya 6 elemen dengan indeks 0-5. Menu 7 diakses sebagai `hargaItems[6]` dan menu 0 sebagai `hargaItems[-1]`, keduanya di luar batas array.

**Modifikasi:** pesan lebih dari satu menu, dan tolak nomor di luar 1-6.

```java
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    Menu("Andi", true);

    int totalSemua = 0;
    String lagi;

    do {
        System.out.print("\nMasukkan nomor menu yang ingin Anda pesan: ");
        int pilihanMenu = sc.nextInt();

        if (pilihanMenu < 1 || pilihanMenu > 6) {
            System.out.println("Menu tidak tersedia");
        } else {
            System.out.print("Masukkan jumlah item yang ingin dipesan: ");
            int banyakItem = sc.nextInt();
            totalSemua += hitungTotalHarga27(pilihanMenu, banyakItem);
        }

        System.out.print("Pesan menu lain? (y/n): ");
        lagi = sc.next();
    } while (lagi.equalsIgnoreCase("y"));

    System.out.println("Total keseluruhan pesanan: Rp" + totalSemua);
}
```

Contoh output (daftar menu di bagian atas tidak ditampilkan ulang):

```
Masukkan nomor menu yang ingin Anda pesan: 1
Masukkan jumlah item yang ingin dipesan: 2
Pesan menu lain? (y/n): y

Masukkan nomor menu yang ingin Anda pesan: 7
Menu tidak tersedia
Pesan menu lain? (y/n): y

Masukkan nomor menu yang ingin Anda pesan: 3
Masukkan jumlah item yang ingin dipesan: 1
Pesan menu lain? (y/n): n
Total keseluruhan pesanan: Rp52000
```

Pengecekan: (15.000 x 2) + (22.000 x 1) = 30.000 + 22.000 = Rp52.000.

**4. Fungsi `hitungDiskon`**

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

    int diskon = total * persen / 100;      // kali dulu, baru bagi

    if (isMember) {
        diskon += total * 10 / 100;         // tambahan diskon member 10%
    }

    return diskon;
}

public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    Menu("Andi", true);

    System.out.print("\nMasukkan nomor menu yang ingin Anda pesan: ");
    int pilihanMenu = sc.nextInt();
    System.out.print("Masukkan jumlah item yang ingin dipesan: ");
    int banyakItem = sc.nextInt();
    System.out.print("Kode promo: ");
    String kodePromo = sc.next();
    System.out.print("Member (y/n): ");
    boolean isMember = sc.next().equalsIgnoreCase("y");

    int total = hitungTotalHarga27(pilihanMenu, banyakItem);
    int diskon = hitungDiskon(total, kodePromo, isMember);
    int totalBayar = total - diskon;

    System.out.println("Total harga      : Rp" + total);
    System.out.println("Besar diskon     : Rp" + diskon);
    System.out.println("Total yang dibayar: Rp" + totalBayar);
}
```

Contoh output (menu 3, 2 porsi, kode `DISKON30`, member):

```
Masukkan nomor menu yang ingin Anda pesan: 3
Masukkan jumlah item yang ingin dipesan: 2
Kode promo: DISKON30
Member (y/n): y
Total harga      : Rp44000
Besar diskon     : Rp17600
Total yang dibayar: Rp26400
```

Perhitungan: 44.000 x 30 / 100 = 13.200, ditambah 44.000 x 10 / 100 = 4.400, sehingga diskon = 17.600 dan total bayar = 44.000 - 17.600 = 26.400.

Alasan perkalian ditulis lebih dulu: pada tipe `int`, `persen / 100` bernilai `0` (pembagian bilangan bulat membuang pecahan), sehingga `persen / 100 * total` selalu menghasilkan 0. Dengan `total * persen / 100`, perkalian dilakukan dulu sehingga hasilnya tidak terpotong.

---

## 2.4 Percobaan 4: Fungsi Varargs

### Kode Program (`PengunjungCafe27.java`)

```java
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

### Contoh Output

**Screenshot (Output Percobaan 4):**

![Output Percobaan 4](https://github.com/samnyx23/Praktek-Dasar-Pemrograman/blob/374785ab250c8f16b31ef313cd4b191fc5873ddd/screenshot/Jobsheet%2012/p4-output.png)

Perbedaan output: jumlah baris nama mengikuti banyaknya argumen yang dikirim (3, 1, dan 4 nama), padahal fungsinya sama.

### Jawaban Pertanyaan

**1. Arti `String... namaPengunjung`**

Tanda `...` menandakan **varargs** (*variable-length arguments*): fungsi dapat menerima **jumlah argumen bertipe `String` yang tidak tetap**, yaitu nol, satu, atau banyak argumen. Tidak ada batas jumlah tertentu yang ditulis pada deklarasi.

Pembuktian dengan `daftarPengunjung();` (tanpa argumen):

- Kompilasi: **tidak error**.
- Saat dijalankan: **tidak error**, program tetap berjalan.
- Output:

```
Daftar Nama Pengunjung:
```

Hanya judulnya yang tampil karena `namaPengunjung` berupa array kosong (`length = 0`) sehingga perulangan tidak dijalankan.

**2. `namaPengunjung` diperlakukan sebagai array**

a. Versi `for-each`:

```java
static void daftarPengunjung(String... namaPengunjung) {
    System.out.println("Daftar Nama Pengunjung:");
    for (String nama : namaPengunjung) {
        System.out.println("- " + nama);
    }
}
```

Output sama seperti versi `for` biasa. `for-each` hanya bisa dipakai pada array atau koleksi, sehingga terbukti `namaPengunjung` adalah array.

b. Pemanggilan dengan array:

```java
String[] tamu = {"Ali", "Budi", "Citra"};
daftarPengunjung(tamu);
```

Output:

```
Daftar Nama Pengunjung:
- Ali
- Budi
- Citra
```

Kesimpulan: parameter varargs pada dasarnya adalah **array** di dalam fungsi (`String...` setara dengan `String[]`), dan fungsi varargs boleh dipanggil dengan beberapa argumen terpisah **atau** dengan langsung mengirim sebuah array.

**3. Menambah `nomorMeja` dan percobaan urutan varargs**

```java
static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
    System.out.println("Meja nomor " + nomorMeja);
    System.out.println("Daftar Nama Pengunjung:");
    for (String nama : namaPengunjung) {
        System.out.println("- " + nama);
    }
}

public static void main(String[] args) {
    daftarPengunjung(5, "Ali", "Budi", "Citra");
}
```

Output:

```
Meja nomor 5
Daftar Nama Pengunjung:
- Ali
- Budi
- Citra
```

Percobaan deklarasi lain:

| Deklarasi | Hasil kompilasi |
|---|---|
| a. `(String... namaPengunjung, int nomorMeja)` | `error: varargs parameter must be the last parameter` |
| b. `(String... namaPengunjung, int... nomorMeja)` | `error: varargs parameter must be the last parameter` |

Dua aturan penulisan parameter varargs:
1. Parameter varargs **harus berada di posisi paling akhir** dalam daftar parameter.
2. Dalam satu fungsi hanya boleh ada **satu** parameter varargs.

**4. Fungsi `hitungTotalBelanja(int... harga)`**

```java
static int hitungTotalBelanja(int... harga) {
    int total = 0;
    for (int h : harga) {
        total += h;
    }
    return total;
}

public static void main(String[] args) {
    System.out.println("1 argumen : " + hitungTotalBelanja(15000));
    System.out.println("3 argumen : " + hitungTotalBelanja(15000, 20000, 22000));
    System.out.println("5 argumen : " + hitungTotalBelanja(15000, 20000, 22000, 12000, 10000));
}
```

Output:

```
1 argumen : 15000
3 argumen : 57000
5 argumen : 79000
```

---

## 2.5 Percobaan 5: Kode Program dengan Fungsi versus Tanpa Fungsi

### Kode Program Tanpa Fungsi (`HitungBalok27.java`)

```java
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

### Kode Program Dengan Fungsi (`HitungBalok27.java`)

```java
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

### Contoh Output (validasi dengan input p = 4, l = 3, t = 5)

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

**Screenshot (Output Percobaan 5):**

![Output Percobaan 5](https://github.com/samnyx23/Praktek-Dasar-Pemrograman/blob/374785ab250c8f16b31ef313cd4b191fc5873ddd/screenshot/Jobsheet%2012/p5-output.png)

Validasi manual: luas = 4 x 3 = 12 dan volume = 4 x 3 x 5 = 60 (sesuai).

### Jawaban Pertanyaan

**1. Perbandingan output dan urutan eksekusi versi dengan fungsi**

Output kedua versi **sama**: luas = 12 dan volume = 60. Perbedaan hanya pada cara kodenya disusun.

Urutan eksekusi versi dengan fungsi:
1. Program dijalankan dari `main`.
2. `Scanner` dibuat, lalu pengguna memasukkan `p = 4`, `l = 3`, `t = 5`.
3. `L = hitungLuas(p, l)`: eksekusi melompat ke `hitungLuas` dengan `pjg = 4`, `lb = 3`, menghitung `Luas = 12`, lalu `return 12`. Nilai 12 disimpan di `L` dan ditampilkan.
4. `vol = hitungVolume(t, p, l)`: eksekusi melompat ke `hitungVolume` dengan `tinggi = 5`, `a = 4`, `b = 3`.
5. Di dalam `hitungVolume`, ekspresi `hitungLuas(a, b)` dipanggil. Eksekusi melompat ke `hitungLuas` dengan `pjg = 4`, `lb = 3`, lalu `return 12` kembali ke `hitungVolume`.
6. `hitungVolume` menghitung `12 * 5 = 60`, lalu `return 60` ke `main`.
7. Nilai 60 disimpan di `vol` dan ditampilkan, `input.close()` dijalankan, program selesai.

Urutan pemanggilan: `main` -> `hitungVolume` -> `hitungLuas`. Fungsi yang dipanggil paling akhir selesai paling awal.

**2. Program `LacakFungsi`**

Output yang dihasilkan (ada spasi di akhir tiap baris):

```
8 6 4 2 
3 1 
```

Urutan pemanggilan:
- Baris 18: `kali2(3)` menghasilkan 6, sehingga `a = 6`.
- Baris 19: argumen dihitung lebih dulu. `kali2(1)` = 2, lalu `tambah(6, 2)` = 8, sehingga `b = 8`.
- Baris 20: `cetak(8)` mencetak dari 8 turun dengan selisih 2 selama `i > 0`, yaitu `8 6 4 2`, lalu pindah baris.
- Baris 21: pemanggilan dihitung dari yang terdalam. `-a` = -6, `tambah(8, -6)` = 2, lalu `+ 1` = 3, kemudian `cetak(3)` mencetak `3 1` (karena berikutnya `i = -1` sehingga berhenti) lalu pindah baris.

**3. Menukar urutan argumen `hitungVolume`**

Jika diubah menjadi `hitungVolume(p, l, t)`, maka `tinggi = p = 4`, `a = l = 3`, `b = t = 5`, sehingga hasilnya `hitungLuas(3, 5) * 4 = 15 * 4 = 60`. Hasilnya **tidak berbeda** karena volume adalah hasil perkalian tiga bilangan dan perkalian bersifat komutatif (urutan tidak memengaruhi hasil).

Contoh fungsi yang hasilnya salah jika urutan argumen tertukar:

```java
static int selisih(int a, int b) {
    return a - b;
}
```

`selisih(10, 3)` = 7, sedangkan `selisih(3, 10)` = -7. Contoh lain: `hitungTotalHarga27(2, 3)` (menu 2 sebanyak 3 porsi = Rp60.000) berbeda dengan `hitungTotalHarga27(3, 2)` (menu 3 sebanyak 2 porsi = Rp44.000).

**Compiler tidak dapat mendeteksi** kesalahan tersebut karena kedua argumen bertipe sama (`int`, `int`), sehingga pemanggilannya sah secara tipe data. Ini kesalahan **logika**, bukan kesalahan sintaks. Berbeda dengan `Menu(true, "Andi")` di Percobaan 2, yang langsung ditolak compiler karena tipe `boolean` dan `String` tidak sesuai dengan urutan parameternya. Compiler hanya memeriksa kesesuaian tipe, bukan makna argumen.

**4. Fungsi `hitungLuasPermukaanBalok` untuk 3 balok**

```java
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

    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        return 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        for (int i = 1; i <= 3; i++) {
            System.out.println("\nBalok ke-" + i);
            System.out.print("Masukkan panjang : ");
            int p = input.nextInt();
            System.out.print("Masukkan lebar   : ");
            int l = input.nextInt();
            System.out.print("Masukkan tinggi  : ");
            int t = input.nextInt();

            System.out.println("Luas permukaan   : " + hitungLuasPermukaanBalok(p, l, t));
            System.out.println("Volume           : " + hitungVolume(t, p, l));
        }
        input.close();
    }
}
```

Contoh output:

```
Balok ke-1
Masukkan panjang : 4
Masukkan lebar   : 3
Masukkan tinggi  : 5
Luas permukaan   : 94
Volume           : 60

Balok ke-2
Masukkan panjang : 2
Masukkan lebar   : 2
Masukkan tinggi  : 2
Luas permukaan   : 24
Volume           : 8

Balok ke-3
Masukkan panjang : 6
Masukkan lebar   : 5
Masukkan tinggi  : 3
Luas permukaan   : 126
Volume           : 90
```

Perbandingan dengan versi tanpa fungsi:

| Aspek | Dengan fungsi | Tanpa fungsi |
|---|---|---|
| Panjang kode | Lebih ringkas, rumus ditulis **sekali** lalu dipanggil berkali-kali | Rumus harus disalin untuk tiap balok, kode memanjang |
| Memperbaiki rumus yang salah | Cukup ubah di **satu tempat** (dalam fungsi), semua pemanggilan ikut benar | Harus mengubah di **setiap salinan**, rawan ada yang terlewat |
| Keterbacaan | `main` jelas karena memakai nama seperti `hitungVolume` | `main` penuh rumus berulang |

Jadi, **versi dengan fungsi** lebih ringkas dan lebih mudah diperbaiki karena logika perhitungan terpusat di satu tempat.

---

## 3. Tugas

> Nomor absen **27** (ganjil), sehingga Tugas 1 memakai varian **TabungKerucut**.
> Jika muncul `InputMismatchException` saat mengetik bilangan desimal, ketik dengan koma (misalnya `12,5`), tergantung pengaturan bahasa komputer.

### Tugas 1: Program Bangun Ruang (`TabungKerucut27.java`)

Fungsi yang dibuat: `luasLingkaran`, `volumeTabung` (memanggil `luasLingkaran`), `luasPermukaanTabung`, dan `volumeKerucut` (memanggil `volumeTabung` lalu membagi dengan 3). Fungsi `main` menampilkan menu berulang dengan `do-while` dan berhenti saat pengguna memilih `0`.

```java
import java.util.Scanner;

public class TabungKerucut27 {

    static double luasLingkaran(double r) {
        return Math.PI * r * r;
    }

    static double volumeTabung(double r, double t) {
        return luasLingkaran(r) * t;          // memanggil luasLingkaran
    }

    static double luasPermukaanTabung(double r, double t) {
        return 2 * Math.PI * r * (r + t);
    }

    static double volumeKerucut(double r, double t) {
        return volumeTabung(r, t) / 3;        // memanggil volumeTabung
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pilih;

        do {
            System.out.println("\n===== MENU BANGUN RUANG =====");
            System.out.println("1. Luas Lingkaran");
            System.out.println("2. Volume Tabung");
            System.out.println("3. Luas Permukaan Tabung");
            System.out.println("4. Volume Kerucut");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilih = sc.nextInt();

            if (pilih >= 1 && pilih <= 4) {
                System.out.print("Masukkan jari-jari (r): ");
                double r = sc.nextDouble();
                double t = 0;
                if (pilih != 1) {
                    System.out.print("Masukkan tinggi (t): ");
                    t = sc.nextDouble();
                }

                double hasil;
                String nama;
                if (pilih == 1) {
                    hasil = luasLingkaran(r);
                    nama = "Luas lingkaran";
                } else if (pilih == 2) {
                    hasil = volumeTabung(r, t);
                    nama = "Volume tabung";
                } else if (pilih == 3) {
                    hasil = luasPermukaanTabung(r, t);
                    nama = "Luas permukaan tabung";
                } else {
                    hasil = volumeKerucut(r, t);
                    nama = "Volume kerucut";
                }
                System.out.printf("%s = %.2f%n", nama, hasil);
            } else if (pilih != 0) {
                System.out.println("Menu tidak tersedia");
            }
        } while (pilih != 0);

        System.out.println("Program selesai.");
    }
}
```

Contoh output (memilih menu 2, menu 4, lalu 0, dengan r = 7 dan t = 10):

```

===== MENU BANGUN RUANG =====
1. Luas Lingkaran
2. Volume Tabung
3. Luas Permukaan Tabung
4. Volume Kerucut
0. Keluar
Pilih menu: 2
Masukkan jari-jari (r): 7
Masukkan tinggi (t): 10
Volume tabung = 1539.38

===== MENU BANGUN RUANG =====
1. Luas Lingkaran
2. Volume Tabung
3. Luas Permukaan Tabung
4. Volume Kerucut
0. Keluar
Pilih menu: 4
Masukkan jari-jari (r): 7
Masukkan tinggi (t): 10
Volume kerucut = 513.13

===== MENU BANGUN RUANG =====
1. Luas Lingkaran
2. Volume Tabung
3. Luas Permukaan Tabung
4. Volume Kerucut
0. Keluar
Pilih menu: 0
Program selesai.
```

**Screenshot (Output Tugas 1):**

![Output Tugas 1](https://github.com/samnyx23/Praktek-Dasar-Pemrograman/blob/374785ab250c8f16b31ef313cd4b191fc5873ddd/screenshot/Jobsheet%2012/t1-output.png)

Pengecekan: volume tabung = 3,14159 x 7 x 7 x 10 = 1539,38, dan volume kerucut = 1539,38 / 3 = 513,13.

---

### Tugas 2: Bank Sampah (`BankSampah27.java`)

| Fungsi | Parameter | Return | Tugas |
|---|---|---|---|
| `inputSetoran` | `int n` | `double[]` | Membaca setoran tiap nasabah |
| `tampilSetoran` | `double[] setoran` | `void` | Menampilkan setoran tiap nasabah |
| `totalSetoran` | `double[] setoran` | `double` | Menjumlahkan seluruh setoran |
| `hitungSaldo` | `double berat, double hargaPerKg` | `double` | Menghitung saldo (berat x harga) |
| `nasabahTerbanyak` | `double[] setoran` | `int` | Mencari indeks setoran terbesar |

```java
import java.util.Scanner;

public class BankSampah27 {

    static Scanner sc = new Scanner(System.in);

    static double[] inputSetoran(int n) {
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = sc.nextDouble();
        }
        return setoran;
    }

    static void tampilSetoran(double[] setoran) {
        for (int i = 0; i < setoran.length; i++) {
            System.out.printf("Nasabah ke-%d : %.2f kg%n", i + 1, setoran[i]);
        }
    }

    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (double s : setoran) {
            total += s;
        }
        return total;
    }

    static double hitungSaldo(double berat, double hargaPerKg) {
        return berat * hargaPerKg;
    }

    static int nasabahTerbanyak(double[] setoran) {
        int idxMax = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[idxMax]) {
                idxMax = i;
            }
        }
        return idxMax;
    }

    public static void main(String[] args) {
        System.out.print("Jumlah nasabah (N): ");
        int n = sc.nextInt();

        double[] setoran = inputSetoran(n);

        System.out.println("\n--- Data Setoran ---");
        tampilSetoran(setoran);

        System.out.printf("%nTotal setoran: %.2f kg%n", totalSetoran(setoran));

        System.out.println("\n--- Saldo Nasabah (Rp3.000 per kg) ---");
        for (int i = 0; i < setoran.length; i++) {
            System.out.printf("Nasabah ke-%d : Rp%.0f%n", i + 1, hitungSaldo(setoran[i], 3000));
        }

        int idx = nasabahTerbanyak(setoran);
        System.out.printf("%nSetoran terbanyak: nasabah ke-%d (indeks %d) = %.2f kg%n",
                idx + 1, idx, setoran[idx]);
    }
}
```

Contoh output (N = 3, setoran 12,5 kg; 8 kg; 20,25 kg):

```
Jumlah nasabah (N): 3
Setoran nasabah ke-1 (kg): 12.5
Setoran nasabah ke-2 (kg): 8
Setoran nasabah ke-3 (kg): 20.25

--- Data Setoran ---
Nasabah ke-1 : 12.50 kg
Nasabah ke-2 : 8.00 kg
Nasabah ke-3 : 20.25 kg

Total setoran: 40.75 kg

--- Saldo Nasabah (Rp3.000 per kg) ---
Nasabah ke-1 : Rp37500
Nasabah ke-2 : Rp24000
Nasabah ke-3 : Rp60750

Setoran terbanyak: nasabah ke-3 (indeks 2) = 20.25 kg
```

**Screenshot (Output Tugas 2):**

![Output Tugas 2](https://github.com/samnyx23/Praktek-Dasar-Pemrograman/blob/374785ab250c8f16b31ef313cd4b191fc5873ddd/screenshot/Jobsheet%2012/t2-output.png)

Pengecekan: total = 12,5 + 8 + 20,25 = 40,75 kg. Saldo nasabah ke-3 = 20,25 x 3.000 = Rp60.750. Setoran terbesar ada di indeks 2.

---

### Tugas 3: Rekap Laundry Pak Rudi

#### 3(a) `RekapLaundry27.java`

Data disimpan dengan array 2 dimensi `int[][] data` (baris = layanan, kolom = hari), serta array 1 dimensi `String[] layanan`, `int[] harga`, dan `String[] hari`. Semua fungsi memakai `data.length` dan `data[i].length`, tidak ada angka ukuran yang ditulis tetap, sehingga bisa dipakai ulang untuk 3(b).

| Fungsi | Keterangan |
|---|---|
| `inputData` | Membaca berat cucian tiap layanan untuk tiap hari (satu baris per layanan) |
| `tampilData` | Menampilkan seluruh data dalam bentuk tabel |
| `totalPerLayanan(int[][] data, int idxLayanan)` | Mengembalikan total berat satu layanan |
| `layananTertinggi` | Menampilkan nama dan total layanan terbanyak (memanggil `totalPerLayanan`) |
| `hariTersibuk(int[][] data)` | Mengembalikan indeks hari dengan total terbesar |
| `tampilPendapatan` | Menampilkan pendapatan tiap layanan dan total pendapatan (memanggil `totalPerLayanan`) |

```java
import java.util.Scanner;

public class RekapLaundry27 {

    static Scanner sc = new Scanner(System.in);

    static void inputData(String[] layanan, String[] hari, int[][] data) {
        for (int i = 0; i < data.length; i++) {
            System.out.print("Berat " + layanan[i] + " (" + hari[0] + " s/d "
                    + hari[hari.length - 1] + ", pisahkan spasi): ");
            for (int j = 0; j < data[i].length; j++) {
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void tampilData(String[] layanan, int[] harga, String[] hari, int[][] data) {
        System.out.printf("%-14s%-10s", "Layanan", "Harga/kg");
        for (String h : hari) {
            System.out.printf("%-10s", h);
        }
        System.out.println();
        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-14s%-10d", layanan[i], harga[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-10d", data[i][j]);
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

    static void layananTertinggi(String[] layanan, int[][] data) {
        int idxMax = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, idxMax)) {
                idxMax = i;
            }
        }
        System.out.println("Layanan dengan cucian terbanyak: " + layanan[idxMax]
                + " (" + totalPerLayanan(data, idxMax) + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int idxMax = 0;
        int totalMax = 0;
        for (int j = 0; j < data[0].length; j++) {
            int total = 0;
            for (int i = 0; i < data.length; i++) {
                total += data[i][j];
            }
            if (total > totalMax) {
                totalMax = total;
                idxMax = j;
            }
        }
        return idxMax;
    }

    static void tampilPendapatan(String[] layanan, int[] harga, int[][] data) {
        long totalSemua = 0;
        for (int i = 0; i < data.length; i++) {
            long pendapatan = (long) totalPerLayanan(data, i) * harga[i];
            System.out.println(layanan[i] + " : " + "Rp" + pendapatan);
            totalSemua += pendapatan;
        }
        System.out.println("Total pendapatan : " + "Rp" + totalSemua);
    }

    public static void main(String[] args) {
        String[] layanan = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
        int[] harga = {6000, 8000, 5000, 12000};
        String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};
        int[][] data = new int[layanan.length][hari.length];

        inputData(layanan, hari, data);

        System.out.println("\n--- Data Cucian (kg) ---");
        tampilData(layanan, harga, hari, data);

        System.out.println("\n--- Total per Layanan ---");
        for (int i = 0; i < layanan.length; i++) {
            System.out.println(layanan[i] + " : " + totalPerLayanan(data, i) + " kg");
        }

        System.out.println();
        layananTertinggi(layanan, data);

        int idxHari = hariTersibuk(data);
        System.out.println("Hari tersibuk: " + hari[idxHari]);

        System.out.println("\n--- Pendapatan ---");
        tampilPendapatan(layanan, harga, data);
    }
}
```

Contoh output (data sesuai tabel pada soal):

```
Berat Cuci Kering (Senin s/d Sabtu, pisahkan spasi): 12 15 10 18 20 25
Berat Cuci Setrika (Senin s/d Sabtu, pisahkan spasi): 20 18 22 15 30 35
Berat Setrika Saja (Senin s/d Sabtu, pisahkan spasi): 8 5 10 7 6 12
Berat Express (Senin s/d Sabtu, pisahkan spasi): 3 6 2 5 8 10

--- Data Cucian (kg) ---
Layanan       Harga/kg  Senin     Selasa    Rabu      Kamis     Jumat     Sabtu     
Cuci Kering   6000      12        15        10        18        20        25        
Cuci Setrika  8000      20        18        22        15        30        35        
Setrika Saja  5000      8         5         10        7         6         12        
Express       12000     3         6         2         5         8         10        

--- Total per Layanan ---
Cuci Kering : 100 kg
Cuci Setrika : 140 kg
Setrika Saja : 48 kg
Express : 34 kg

Layanan dengan cucian terbanyak: Cuci Setrika (140 kg)
Hari tersibuk: Sabtu

--- Pendapatan ---
Cuci Kering : Rp600000
Cuci Setrika : Rp1120000
Setrika Saja : Rp240000
Express : Rp408000
Total pendapatan : Rp2368000
```

**Screenshot (Output Tugas 3a):**

![Output Tugas 3a](https://github.com/samnyx23/Praktek-Dasar-Pemrograman/blob/374785ab250c8f16b31ef313cd4b191fc5873ddd/screenshot/Jobsheet%2012/t3a-output.png)

Pengecekan: total Cuci Setrika = 20+18+22+15+30+35 = 140 kg (tertinggi). Total hari Sabtu = 25+35+12+10 = 82 kg (tersibuk). Pendapatan Cuci Setrika = 140 x 8.000 = Rp1120000.

#### 3(b) Jumlah layanan dan hari dari input pengguna

Fungsi-fungsi tidak perlu diubah karena sudah memakai `data.length` dan `data[i].length`. Yang berubah hanya `main`: jumlah layanan dan jumlah hari dibaca lebih dulu, lalu array dibuat dengan ukuran tersebut (`new String[nLayanan]`, `new int[nLayanan]`, `new int[nLayanan][nHari]`). Nama hari dibuat otomatis menjadi `Hari ke-1`, `Hari ke-2`, dan seterusnya.

Bagian yang berubah (fungsi lain sama dengan 3(a)):

```java
    public static void main(String[] args) {
        System.out.print("Jumlah layanan : ");
        int nLayanan = sc.nextInt();
        System.out.print("Jumlah hari    : ");
        int nHari = sc.nextInt();
        sc.nextLine();                         // buang sisa baris

        String[] layanan = new String[nLayanan];
        int[] harga = new int[nLayanan];
        for (int i = 0; i < nLayanan; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + " : ");
            layanan[i] = sc.nextLine();
            System.out.print("Harga per kg " + layanan[i] + " : ");
            harga[i] = sc.nextInt();
            sc.nextLine();
        }

        String[] hari = new String[nHari];
        for (int j = 0; j < nHari; j++) {
            hari[j] = "Hari ke-" + (j + 1);
        }

        int[][] data = new int[nLayanan][nHari];
        System.out.println();
        inputData(layanan, hari, data);

        System.out.println("\n--- Data Cucian (kg) ---");
        tampilData(layanan, harga, hari, data);

        System.out.println("\n--- Total per Layanan ---");
        for (int i = 0; i < layanan.length; i++) {
            System.out.println(layanan[i] + " : " + totalPerLayanan(data, i) + " kg");
        }

        System.out.println();
        layananTertinggi(layanan, data);

        int idxHari = hariTersibuk(data);
        System.out.println("Hari tersibuk: " + hari[idxHari]);

        System.out.println("\n--- Pendapatan ---");
        tampilPendapatan(layanan, harga, data);
    }
}
```

Contoh output (2 layanan, 3 hari):

```
Jumlah layanan : 2
Jumlah hari    : 3
Nama layanan ke-1 : Cuci Kering
Harga per kg Cuci Kering : 6000
Nama layanan ke-2 : Express
Harga per kg Express : 12000

Berat Cuci Kering (Hari ke-1 s/d Hari ke-3, pisahkan spasi): 10 20 30
Berat Express (Hari ke-1 s/d Hari ke-3, pisahkan spasi): 5 5 5

--- Data Cucian (kg) ---
Layanan       Harga/kg  Hari ke-1 Hari ke-2 Hari ke-3 
Cuci Kering   6000      10        20        30        
Express       12000     5         5         5         

--- Total per Layanan ---
Cuci Kering : 60 kg
Express : 15 kg

Layanan dengan cucian terbanyak: Cuci Kering (60 kg)
Hari tersibuk: Hari ke-3

--- Pendapatan ---
Cuci Kering : Rp360000
Express : Rp180000
Total pendapatan : Rp540000
```

**Screenshot (Output Tugas 3b):**

![Output Tugas 3b](https://github.com/samnyx23/Praktek-Dasar-Pemrograman/blob/374785ab250c8f16b31ef313cd4b191fc5873ddd/screenshot/Jobsheet%2012/t3b-output.png)

Pengecekan: Cuci Kering = 10+20+30 = 60 kg x 6.000 = Rp360000. Express = 5+5+5 = 15 kg x 12.000 = Rp180000. Hari ke-3 paling sibuk (30 + 5 = 35 kg).

---

## Kesimpulan

1. Fungsi `static` adalah blok kode bernama yang dapat dipanggil dari `main` dan dipakai berulang kali, sehingga kode lebih ringkas, rapi, dan mudah dirawat.
2. Fungsi `void` hanya menjalankan aksi, sedangkan fungsi dengan tipe kembalian (`int`, dll.) wajib memiliki `return` dan hasilnya dapat dipakai pemanggil.
3. Parameter adalah variabel pada deklarasi fungsi, argumen adalah nilai yang dikirim saat pemanggilan. Jumlah, tipe, dan urutan argumen harus sesuai dengan parameter. Java memakai *pass by value*, sehingga perubahan parameter tidak memengaruhi variabel asal di `main`.
4. Varargs (`tipe...`) memungkinkan jumlah argumen yang fleksibel (0 sampai banyak), diperlakukan sebagai array, harus berada di posisi terakhir parameter, dan hanya boleh satu per fungsi.
5. Fungsi dapat memanggil fungsi lain (contoh `hitungVolume` memanggil `hitungLuas`). Compiler hanya memeriksa tipe argumen, sehingga kesalahan urutan argumen bertipe sama menjadi kesalahan logika yang harus diperhatikan sendiri.
6. Array dapat dikirim ke fungsi sebagai parameter dan dikembalikan sebagai nilai `return` (contoh `double[] inputSetoran(int n)`). Fungsi yang memakai `array.length` tidak bergantung pada ukuran tertentu, sehingga dapat dipakai ulang untuk data berukuran berbeda.