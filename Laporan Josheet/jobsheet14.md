# Jobsheet 14 – Fungsi Rekursif

**Mata Kuliah:** Dasar Pemrograman 2026 – Politeknik Negeri Malang
**Nama:** Subhan Akbar Mashuri
**Kelas:** TI-1D

---

## Percobaan 1: Fungsi Faktorial secara Rekursif dan Iteratif

### Kode Program (`Percobaan1.java`)

```java
public class Percobaan1 {

    static int faktorialRekursif(int n) {
        if (n == 0) {
            return (1);
        } else {
            return (n * faktorialRekursif(n - 1));
        }
    }

    static int faktorialIteratif(int n) {
        int faktor = 1;
        for (int i = n; i >= 1; i--) {
            faktor = faktor * i;
        }
        return faktor;
    }

    public static void main(String[] args) {
        System.out.println(faktorialRekursif(5));
        System.out.println(faktorialIteratif(5));
    }
}
```

### Contoh Output

```
120
120
```

**Screenshot:**

![Screenshot output Percobaan 1](https://github.com/samnyx23/Praktek-Dasar-Pemrograman/blob/772fb8ab399228b886871d367c34137e5b9a5ee3/screenshot/Jobsheet%2014/percobaan1.png)

### Pertanyaan

**1. Apa yang dimaksud dengan fungsi rekursif? Tunjukkan bagian Base Case dan Recursion Call pada fungsi `faktorialRekursif()` serta jelaskan kegunaan masing-masing.**

Fungsi rekursif adalah fungsi yang **memanggil dirinya sendiri** untuk menyelesaikan suatu masalah dengan cara memecahnya menjadi masalah yang lebih kecil dan serupa, sampai mencapai kondisi yang bisa diselesaikan langsung.

```java
static int faktorialRekursif(int n) {
    if (n == 0) {
        return (1);                            // <-- BASE CASE
    } else {
        return (n * faktorialRekursif(n - 1)); // <-- RECURSION CALL
    }
}
```

| Bagian | Kode | Kegunaan |
|---|---|---|
| **Base Case** | `if (n == 0) { return (1); }` | Kondisi berhenti. Saat `n == 0` fungsi langsung mengembalikan nilai 1 tanpa memanggil dirinya lagi, sehingga rekursi tidak berjalan tanpa akhir. Nilai 1 juga sesuai definisi matematika 0! = 1. |
| **Recursion Call** | `return (n * faktorialRekursif(n - 1));` | Fungsi memanggil dirinya sendiri dengan nilai `n` yang makin kecil (`n - 1`), sehingga masalah makin sederhana dan bergerak menuju base case. Hasil pemanggilan dikalikan `n` untuk membentuk hasil akhir. |

**2. Jalankan program dengan nilai n = 0, 1, dan 5. Bandingkan hasil dari `faktorialRekursif()` dan `faktorialIteratif()`. Jelaskan perbedaan alur eksekusi kedua fungsi tersebut.**

Kode pengujian pada `main`:

```java
public static void main(String[] args) {
    int[] uji = {0, 1, 5};
    for (int n : uji) {
        System.out.println("n = " + n);
        System.out.println("Rekursif : " + faktorialRekursif(n));
        System.out.println("Iteratif : " + faktorialIteratif(n));
        System.out.println();
    }
}
```

Contoh output:

```
n = 0
Rekursif : 1
Iteratif : 1

n = 1
Rekursif : 1
Iteratif : 1

n = 5
Rekursif : 120
Iteratif : 120
```

**Screenshot:**

![Screenshot Percobaan 1 pertanyaan 2](https://github.com/samnyx23/Praktek-Dasar-Pemrograman/blob/772fb8ab399228b886871d367c34137e5b9a5ee3/screenshot/Jobsheet%2014/percobaan1_perbaikan.png)

| n | `faktorialRekursif(n)` | `faktorialIteratif(n)` |
|---|---|---|
| 0 | 1 | 1 |
| 1 | 1 | 1 |
| 5 | 120 | 120 |

Hasil kedua fungsi **sama**. Perbedaannya ada pada alur eksekusi:

- **Rekursif**: fungsi memanggil dirinya sendiri berulang kali (fase ekspansi) sampai mencapai base case `n == 0`, lalu hasilnya dikembalikan satu per satu ke pemanggil sebelumnya (fase substitusi). Setiap pemanggilan disimpan di *call stack*, sehingga memakai memori lebih banyak.
- **Iteratif**: memakai perulangan `for` dan variabel `faktor` yang diperbarui di setiap putaran (`faktor = faktor * i`). Tidak ada pemanggilan fungsi berulang sehingga lebih hemat memori. Untuk `n = 0`, perulangan tidak dijalankan sama sekali dan langsung mengembalikan nilai awal `faktor = 1`.

**3. Tanpa menjalankan program, jabarkan trace fase ekspansi dan fase substitusi dari pemanggilan `faktorialRekursif(4)`. Kemudian jalankan program untuk memeriksa hasilnya.**

**Fase ekspansi** (fungsi terus memanggil dirinya sampai base case):

```
faktorialRekursif(4)
= 4 * faktorialRekursif(3)
= 4 * (3 * faktorialRekursif(2))
= 4 * (3 * (2 * faktorialRekursif(1)))
= 4 * (3 * (2 * (1 * faktorialRekursif(0))))
= 4 * (3 * (2 * (1 * 1)))        <-- base case: faktorialRekursif(0) = 1
```

**Fase substitusi** (hasil dikembalikan dari pemanggilan terdalam ke luar):

```
faktorialRekursif(0) = 1
faktorialRekursif(1) = 1 * 1  = 1
faktorialRekursif(2) = 2 * 1  = 2
faktorialRekursif(3) = 3 * 2  = 6
faktorialRekursif(4) = 4 * 6  = 24
```

Pemeriksaan dengan program:

```java
System.out.println(faktorialRekursif(4));
```

Contoh output:

```
24
```

**Screenshot:**

![Screenshot Percobaan 1 pertanyaan 3](https://github.com/samnyx23/Praktek-Dasar-Pemrograman/blob/772fb8ab399228b886871d367c34137e5b9a5ee3/screenshot/Jobsheet%2014/percobaan1_pertanyaan2.png)

Hasil program (24) sesuai dengan hasil trace.

**4. Ubah Recursion Call dari `faktorialRekursif(n-1)` menjadi `faktorialRekursif(n+1)`, lalu jalankan program dengan n = 5. Jelaskan mengapa terjadi `StackOverflowError` dan perbaiki kode program tersebut.**

Kode yang diubah (salah):

```java
static int faktorialRekursif(int n) {
    if (n == 0) {
        return (1);
    } else {
        return (n * faktorialRekursif(n + 1));   // n+1, bukan n-1
    }
}
```

Contoh output:

```
Exception in thread "main" java.lang.StackOverflowError
    at Percobaan1.faktorialRekursif(Percobaan1.java:7)
    at Percobaan1.faktorialRekursif(Percobaan1.java:7)
    at Percobaan1.faktorialRekursif(Percobaan1.java:7)
    ...
```

**Screenshot (error):**

![Screenshot Percobaan 1 StackOverflowError](https://github.com/samnyx23/Praktek-Dasar-Pemrograman/blob/772fb8ab399228b886871d367c34137e5b9a5ee3/screenshot/Jobsheet%2014/percobaan1_stackoverflow.png)

**Penyebab:** dengan `n + 1`, nilai `n` justru bertambah (5 → 6 → 7 → 8 → ...) sehingga **tidak pernah mencapai base case `n == 0`**. Fungsi terus memanggil dirinya tanpa henti, dan setiap pemanggilan menambah satu frame ke *call stack*. Ketika memori stack habis, Java melempar `StackOverflowError`.

**Perbaikan:** kembalikan recursion call menjadi `n - 1` agar `n` bergerak menuju base case.

```java
static int faktorialRekursif(int n) {
    if (n == 0) {
        return (1);
    } else {
        return (n * faktorialRekursif(n - 1));   // sudah diperbaiki
    }
}
```

Contoh output setelah diperbaiki:

```
120
```

---

## Percobaan 2: Fungsi Perpangkatan secara Rekursif

### Kode Program (`Percobaan2.java`)

```java
import java.util.Scanner;

public class Percobaan2 {

    static int hitungPangkat(int x, int y) {
        if (y == 0) {
            return (1);
        } else {
            return (x * hitungPangkat(x, y - 1));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Bilangan yang dihitung: ");
        int bilangan = sc.nextInt();
        System.out.print("Pangkat: ");
        int pangkat = sc.nextInt();

        System.out.println(hitungPangkat(bilangan, pangkat));
    }
}
```

### Contoh Output

```
Bilangan yang dihitung: 2
Pangkat: 5
32
```

**Screenshot:**

![Screenshot output Percobaan 2](https://github.com/samnyx23/Praktek-Dasar-Pemrograman/blob/772fb8ab399228b886871d367c34137e5b9a5ee3/screenshot/Jobsheet%2014/percobaan2.png)

### Pertanyaan

**1. Pada Percobaan2, jelaskan kapan pemanggilan fungsi rekursif `hitungPangkat()` berhenti. Tunjukkan bagian Base Case dan Recursion Call pada fungsi tersebut.**

Pemanggilan berhenti ketika **`y == 0`** (nilai pangkat sudah habis dikurangi). Pada saat itu fungsi mengembalikan 1 dan tidak memanggil dirinya lagi.

```java
static int hitungPangkat(int x, int y) {
    if (y == 0) {
        return (1);                            // <-- BASE CASE
    } else {
        return (x * hitungPangkat(x, y - 1));  // <-- RECURSION CALL
    }
}
```

- **Base Case:** `if (y == 0) { return (1); }` karena bilangan apa pun yang dipangkatkan 0 bernilai 1.
- **Recursion Call:** `return (x * hitungPangkat(x, y - 1));` yaitu `x` dikalikan hasil pemangkatan yang pangkatnya dikurangi satu, sampai pangkat menjadi 0.

Contoh trace `hitungPangkat(2, 3)`:

```
hitungPangkat(2,3) = 2 * hitungPangkat(2,2)
                   = 2 * (2 * hitungPangkat(2,1))
                   = 2 * (2 * (2 * hitungPangkat(2,0)))
                   = 2 * (2 * (2 * 1))
                   = 8
```

**2. Prediksi hasil pemanggilan `hitungPangkat(5,0)` dan `hitungPangkat(0,5)`, kemudian jalankan program untuk memeriksa jawaban Anda. Jelaskan hasilnya.**

**Prediksi:**
- `hitungPangkat(5,0)` = **1**
- `hitungPangkat(0,5)` = **0**

Contoh output (program dijalankan dua kali):

```
Bilangan yang dihitung: 5
Pangkat: 0
1

Bilangan yang dihitung: 0
Pangkat: 5
0
```

**Screenshot:**

![Screenshot Percobaan 2 pertanyaan 2](https://github.com/samnyx23/Praktek-Dasar-Pemrograman/blob/772fb8ab399228b886871d367c34137e5b9a5ee3/screenshot/Jobsheet%2014/percobaan2_pertanyaan2.png)

**Penjelasan:**
- `hitungPangkat(5,0)`: `y == 0` sehingga base case langsung terpenuhi dan mengembalikan 1 (5⁰ = 1).
- `hitungPangkat(0,5)`: `0 * 0 * 0 * 0 * 0 * 1 = 0`. Karena `x = 0`, semua perkalian menghasilkan 0 (0⁵ = 0).

**3. Tambahkan kode program untuk mencetak deret perhitungan pangkatnya. Contoh: `hitungPangkat(2,5)` dicetak 2x2x2x2x2x1 = 32.**

Kode tambahan pada `main` (setelah input):

```java
int hasil = hitungPangkat(bilangan, pangkat);

for (int i = 0; i < pangkat; i++) {
    System.out.print(bilangan + "x");
}
System.out.println("1 = " + hasil);
```

Contoh output:

```
Bilangan yang dihitung: 2
Pangkat: 5
2x2x2x2x2x1 = 32
```

**Screenshot:**

![Screenshot Percobaan 2 pertanyaan 3](https://github.com/samnyx23/Praktek-Dasar-Pemrograman/blob/772fb8ab399228b886871d367c34137e5b9a5ee3/screenshot/Jobsheet%2014/percobaan2_pertanyaan3.png)

**4. Buatlah fungsi `hitungPangkatIteratif()` sebagai pembanding. Uji kedua fungsi menggunakan input yang sama dan bandingkan hasilnya.**

```java
static int hitungPangkatIteratif(int x, int y) {
    int hasil = 1;
    for (int i = 1; i <= y; i++) {
        hasil = hasil * x;
    }
    return hasil;
}
```

Pemanggilan di `main`:

```java
System.out.println("Rekursif : " + hitungPangkat(bilangan, pangkat));
System.out.println("Iteratif : " + hitungPangkatIteratif(bilangan, pangkat));
```

Contoh output:

```
Bilangan yang dihitung: 2
Pangkat: 5
Rekursif : 32
Iteratif : 32
```

**Screenshot:**

![Screenshot Percobaan 2 pertanyaan 4](https://github.com/samnyx23/Praktek-Dasar-Pemrograman/blob/772fb8ab399228b886871d367c34137e5b9a5ee3/screenshot/Jobsheet%2014/percobaan2_pertanyaan4.png)

**Perbandingan:** kedua fungsi selalu menghasilkan nilai yang sama. Versi rekursif memanggil dirinya sendiri sampai `y == 0`, sedangkan versi iteratif memakai perulangan `for` dengan variabel `hasil` yang dikalikan `x` sebanyak `y` kali.

---

## Percobaan 3: Perhitungan Saldo Investasi secara Rekursif

### Kode Program (`Percobaan3.java`)

```java
import java.util.Scanner;

public class Percobaan3 {

    static double hitungLaba(double saldo, int tahun) {
        if (tahun == 0) {
            return (saldo);
        } else {
            return (1.11 * hitungLaba(saldo, tahun - 1));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Jumlah saldo awal : ");
        int saldoAwal = sc.nextInt();
        System.out.print("Lamanya investasi (tahun) :");
        int tahun = sc.nextInt();

        System.out.print("Jumlah saldo setelah " + tahun + " tahun : ");
        System.out.printf("%.2f%n", hitungLaba(saldoAwal, tahun));
    }
}
```


### Contoh Output

```
Jumlah saldo awal : 100000
Lamanya investasi (tahun) :3
Jumlah saldo setelah 3 tahun : 136763,10
```

**Screenshot:**

![Screenshot output Percobaan 3](https://github.com/samnyx23/Praktek-Dasar-Pemrograman/blob/772fb8ab399228b886871d367c34137e5b9a5ee3/screenshot/Jobsheet%2014/percobaan3.png)

### Pertanyaan

**1. Pada Percobaan3, tunjukkan bagian Base Case dan Recursion Call pada fungsi `hitungLaba()` serta jelaskan kegunaan masing-masing.**

```java
static double hitungLaba(double saldo, int tahun) {
    if (tahun == 0) {
        return (saldo);                               // <-- BASE CASE
    } else {
        return (1.11 * hitungLaba(saldo, tahun - 1)); // <-- RECURSION CALL
    }
}
```

| Bagian | Kode | Kegunaan |
|---|---|---|
| **Base Case** | `if (tahun == 0) { return (saldo); }` | Menghentikan rekursi. Jika lama investasi 0 tahun, saldo tidak berubah sehingga langsung dikembalikan apa adanya. |
| **Recursion Call** | `return (1.11 * hitungLaba(saldo, tahun - 1));` | Menghitung saldo untuk `tahun - 1` terlebih dahulu, lalu mengalikannya dengan 1,11 (saldo + laba 11% dalam satu tahun). Pengurangan `tahun` membuat rekursi mendekati base case. |

**2. Jabarkan trace fase ekspansi dan fase substitusi dari pemanggilan `hitungLaba(100000,3)`, kemudian jalankan program untuk memeriksa hasilnya.**

**Fase ekspansi:**

```
hitungLaba(100000, 3)
= 1.11 * hitungLaba(100000, 2)
= 1.11 * (1.11 * hitungLaba(100000, 1))
= 1.11 * (1.11 * (1.11 * hitungLaba(100000, 0)))
= 1.11 * (1.11 * (1.11 * 100000))      <-- base case: tahun == 0, return 100000
```

**Fase substitusi:**

```
hitungLaba(100000, 0) = 100000
hitungLaba(100000, 1) = 1.11 * 100000   = 111000
hitungLaba(100000, 2) = 1.11 * 111000   = 123210
hitungLaba(100000, 3) = 1.11 * 123210   = 136763,1
```

Pemeriksaan dengan program (input saldo awal `100000`, lama `3` tahun):

```
Jumlah saldo awal : 100000
Lamanya investasi (tahun) :3
Jumlah saldo setelah 3 tahun : 136763,10
```

**Screenshot:**

![Screenshot Percobaan 3 pertanyaan 2](https://github.com/samnyx23/Praktek-Dasar-Pemrograman/blob/772fb8ab399228b886871d367c34137e5b9a5ee3/screenshot/Jobsheet%2014/percobaan3_pertanyaan2.png)

Hasil program sama dengan hasil trace, yaitu **136.763,10**.

**3. Prediksi hasil pemanggilan `hitungLaba(100000,0)` dan `hitungLaba(100000,1)`, kemudian buktikan dengan menjalankan program.**

**Prediksi:**
- `hitungLaba(100000,0)` = **100000** (base case, belum ada laba)
- `hitungLaba(100000,1)` = 1,11 × 100000 = **111000** (laba 11% selama 1 tahun)

Contoh output (program dijalankan dua kali):

```
Jumlah saldo awal : 100000
Lamanya investasi (tahun) :0
Jumlah saldo setelah 0 tahun : 100000,00

Jumlah saldo awal : 100000
Lamanya investasi (tahun) :1
Jumlah saldo setelah 1 tahun : 111000,00
```

**Screenshot:**

![Screenshot Percobaan 3 pertanyaan 3](https://github.com/samnyx23/Praktek-Dasar-Pemrograman/blob/772fb8ab399228b886871d367c34137e5b9a5ee3/screenshot/Jobsheet%2014/percobaan3_pertanyaan3.png)

Hasil program sesuai dengan prediksi.

**4. Modifikasi fungsi `hitungLaba()` agar persentase laba menjadi parameter tambahan. Uji program dengan saldo awal Rp100.000, persentase laba 5% dan 10%, serta lama investasi 3 tahun. Bandingkan hasilnya.**

Kode modifikasi:

```java
import java.util.Scanner;

public class Percobaan3Modifikasi {

    static double hitungLaba(double saldo, int tahun, double persen) {
        if (tahun == 0) {
            return saldo;
        } else {
            return (1 + persen / 100) * hitungLaba(saldo, tahun - 1, persen);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Jumlah saldo awal : ");
        double saldoAwal = sc.nextDouble();
        System.out.print("Persentase laba (%) : ");
        double persen = sc.nextDouble();
        System.out.print("Lamanya investasi (tahun) : ");
        int tahun = sc.nextInt();

        System.out.print("Jumlah saldo setelah " + tahun + " tahun : Rp");
        System.out.printf("%.2f%n", hitungLaba(saldoAwal, tahun, persen));
    }
}
```

Contoh output (program dijalankan dua kali, laba 5% lalu 10%):

```
Jumlah saldo awal : 100000
Persentase laba (%) : 5
Lamanya investasi (tahun) : 3
Jumlah saldo setelah 3 tahun : Rp115762,50

Jumlah saldo awal : 100000
Persentase laba (%) : 10
Lamanya investasi (tahun) : 3
Jumlah saldo setelah 3 tahun : Rp133100,00
```

**Screenshot:**

![Screenshot Percobaan 3 pertanyaan 4](https://github.com/samnyx23/Praktek-Dasar-Pemrograman/blob/772fb8ab399228b886871d367c34137e5b9a5ee3/screenshot/Jobsheet%2014/percobaan3_pertanyaan4.png)

| Saldo awal | Laba | Lama | Saldo akhir | Keuntungan |
|---|---|---|---|---|
| Rp100.000 | 5% | 3 tahun | Rp115.762,50 | Rp15.762,50 |
| Rp100.000 | 10% | 3 tahun | Rp133.100,00 | Rp33.100,00 |

**Perbandingan:** persentase laba yang dua kali lebih besar menghasilkan keuntungan **lebih dari dua kali lipat** (Rp33.100 dibanding Rp15.762,50) karena laba dihitung secara majemuk (bunga berbunga), yaitu setiap tahun laba dihitung dari saldo tahun sebelumnya yang sudah ditambah laba.

---

## Tugas

### Tugas 1: Jumlah N Bilangan Ganjil/Genap (Rekursif dan Iteratif)

Berdasarkan nomor absen **27 (ganjil)**, program yang dibuat adalah **penjumlahan N bilangan ganjil pertama** (1 + 3 + 5 + 7 + …).

#### Kode Program (`Tugas1.java`)

```java
import java.util.Scanner;

public class Tugas1 {

    // Rekursif: jumlah N bilangan ganjil pertama
    static int jumlahGanjilRekursif(int n) {
        if (n == 0) {
            return 0;
        } else {
            return (2 * n - 1) + jumlahGanjilRekursif(n - 1);
        }
    }

    // Rekursif: mencetak deret 1 + 3 + 5 + ... (urut dari kecil ke besar)
    static void cetakDeretRekursif(int n) {
        if (n > 1) {
            cetakDeretRekursif(n - 1);
            System.out.print(" + ");
        }
        System.out.print(2 * n - 1);
    }

    // Iteratif: jumlah N bilangan ganjil pertama
    static int jumlahGanjilIteratif(int n) {
        int total = 0;
        for (int i = 1; i <= n; i++) {
            total += 2 * i - 1;
        }
        return total;
    }

    // Iteratif: mencetak deret
    static void cetakDeretIteratif(int n) {
        for (int i = 1; i <= n; i++) {
            System.out.print(2 * i - 1);
            if (i < n) {
                System.out.print(" + ");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan N: ");
        int n = sc.nextInt();

        System.out.println();
        System.out.println("Rekursif:");
        cetakDeretRekursif(n);
        System.out.println(" = " + jumlahGanjilRekursif(n));

        System.out.println();
        System.out.println("Iteratif:");
        cetakDeretIteratif(n);
        System.out.println(" = " + jumlahGanjilIteratif(n));
    }
}
```

#### Contoh Output

```
Masukkan N: 5

Rekursif:
1 + 3 + 5 + 7 + 9 = 25

Iteratif:
1 + 3 + 5 + 7 + 9 = 25
```

**Screenshot:**

![Screenshot output Tugas 1](https://github.com/samnyx23/Praktek-Dasar-Pemrograman/blob/772fb8ab399228b886871d367c34137e5b9a5ee3/screenshot/Jobsheet%2014/tugas1.png)

**Perbandingan:** hasil fungsi rekursif dan iteratif sama. Hasilnya juga sesuai rumus jumlah N bilangan ganjil pertama, yaitu N² (5² = 25).

> Untuk versi **absen genap** (2 + 4 + 6 + …), cukup ganti `2 * n - 1` menjadi `2 * n` dan `2 * i - 1` menjadi `2 * i`. Hasil untuk N = 5 adalah `2 + 4 + 6 + 8 + 10 = 30`.

---

### Tugas 2: Diskon Bertingkat (Rekursif)

#### Kode Program (`Tugas2.java`)

```java
import java.util.Scanner;

public class Tugas2 {

    // Rekursif: menghitung harga setelah diskon 10% sebanyak 'tahap' kali
    static double hitungDiskon(double harga, int tahap) {
        if (tahap == 0) {
            return harga;                                   // base case
        } else {
            double hargaSebelumnya = hitungDiskon(harga, tahap - 1);
            double hargaSekarang = hargaSebelumnya * 0.9;   // diskon 10%
            System.out.printf("Harga setelah diskon tahap %d: Rp%.2f%n", tahap, hargaSekarang);
            return hargaSekarang;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan harga awal: ");
        double hargaAwal = sc.nextDouble();
        System.out.print("Masukkan jumlah tahapan diskon: ");
        int tahap = sc.nextInt();

        System.out.println();
        double hargaAkhir = hitungDiskon(hargaAwal, tahap);

        System.out.println();
        System.out.printf("Harga akhir: Rp%.2f%n", hargaAkhir);
    }
}
```

#### Contoh Output

```
Masukkan harga awal: 100000
Masukkan jumlah tahapan diskon: 3

Harga setelah diskon tahap 1: Rp90000,00
Harga setelah diskon tahap 2: Rp81000,00
Harga setelah diskon tahap 3: Rp72900,00

Harga akhir: Rp72900,00
```

**Screenshot:**

![Screenshot output Tugas 2](https://github.com/samnyx23/Praktek-Dasar-Pemrograman/blob/772fb8ab399228b886871d367c34137e5b9a5ee3/screenshot/Jobsheet%2014/tugas2.png)

**Cara kerja:** fungsi memanggil dirinya dengan `tahap - 1` sampai `tahap == 0` (base case, harga belum didiskon). Setelah itu, saat hasil dikembalikan (fase substitusi), harga dikalikan 0,9 dan dicetak sehingga urutan cetak otomatis dari tahap 1 sampai tahap terakhir.

Trace untuk `hitungDiskon(100000, 3)`:

```
hitungDiskon(100000, 0) = 100000
hitungDiskon(100000, 1) = 0.9 * 100000 = 90000
hitungDiskon(100000, 2) = 0.9 * 90000  = 81000
hitungDiskon(100000, 3) = 0.9 * 81000  = 72900
```

---

## Kesimpulan

1. Fungsi rekursif adalah fungsi yang memanggil dirinya sendiri dan wajib memiliki **base case** (kondisi berhenti) serta **recursion call** yang bergerak menuju base case.
2. Jika base case tidak pernah tercapai (misalnya `n + 1` pada faktorial), terjadi `StackOverflowError`.
3. Rekursif dan iteratif dapat menghasilkan nilai yang sama. Rekursif lebih ringkas untuk masalah yang berulang secara alami, tetapi memakai lebih banyak memori karena setiap pemanggilan disimpan di call stack.
4. Proses rekursi terdiri dari dua fase: **ekspansi** (pemanggilan sampai base case) dan **substitusi** (pengembalian hasil dari pemanggilan terdalam ke luar).