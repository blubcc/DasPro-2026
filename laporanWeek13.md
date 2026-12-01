# JOBSHEET 11 - ARRAY 2 DIMENSI

**Identitas Mahasiswa:**
* **Nama:** Rediswa Janya
* **NIM:** 264107020243
* **Kelas / No. Presensi:** TI-1D/25

---

## 1: TUJUAN PRAKTIKUM

Setelah menyelesaikan jobsheet ini, mahasiswa mampu:

1. Mendeklarasikan, menginstansiasi, dan menginisialisasi array 2 dimensi dalam bahasa Java.
2. Mengakses dan mengisi elemen array 2 dimensi menggunakan indeks baris dan kolom.
3. Memproses array 2 dimensi dengan nested loop, baik for maupun foreach.
4. Membuat array 2 dimensi dengan panjang baris yang berbeda (*jagged array*).
5. Menghitung nilai rata-rata per baris dan per kolom pada studi kasus nyata.

---

## 2: HASIL PERCOBAAN & ANALISIS

### 2.1 Percobaan 1: Deklarasi, Inisialisasi, dan Menampilkan Array 2 Dimensi

Pada percobaan ini dibuat program yang menyimpan nama penonton bioskop mini. Ruangan memiliki 4 baris dan 2 kolom kursi.

#### 2.1.1 Kode Program Java

```java
public class Bioskop25 {
    public static void main(String[] args) {
        //langkah 2
        String[][] penonton = new String[4][2];

        //langkah 3
        penonton[0][0] = "Amin";
        penonton[0][1] = "Bena";
        penonton[1][0] = "Candra";
        penonton[1][1] = "Dela";
        penonton[2][0] = "Eka";
        penonton[2][1] = "Farhan";
        penonton[3][0] = "Gisel";
        penonton[3][1] = "Hana"; //untuk pertanyaan 3

        //langkah 4: tampilkan semua isi elemen
        System.out.printf("%s \t %s\n", penonton[0][0], penonton[0][1]);
        System.out.printf("%s \t %s\n", penonton[1][0], penonton[1][1]);
        System.out.printf("%s \t %s\n", penonton[2][0], penonton[2][1]);
        System.out.printf("%s \t %s\n", penonton[3][0], penonton[3][1]);
        System.out.println(penonton.length);

        for (String[] barisPenonton : penonton) {
            System.out.println("Panjang baris: " + barisPenonton.length);
        }

        for (int i = 0; i < penonton.length; i++) {
            System.out.println("Penonton pada baris ke-" + (i + 1) + ": " + String.join(", ", penonton[i]));
        }
        
    }
}
```

#### 2.1.2 Hasil Running / Screenshot Output

![Hasil Percobaan 1](week13/pict/satu.png)

#### 2.1.3 Jawaban Pertanyaan / Pertanyaan Refleksi

* **Pertanyaan 1:** Apakah pengisian elemen array harus dilakukan secara berurutan mulai dari indeks ke-0? Jelaskan!
  * **Jawab:** Tidak harus, elemen array bisa diisi pada indeks mana pun secara acak selama indeks tersebut masih berada dalam batas ukuran deklarasi array.
* **Pertanyaan 2:** Mengapa terdapat null pada daftar nama penonton? Jelaskan dari sisi nilai default array.
  * **Jawab:** Karena array bertipe String merupakan tipe objek/referensi, sehingga nilai default untuk elemen yang belum diisi adalah null.

Lengkapi pengisian pada langkah 3 jika ada elemen yang belum terisi, lalu jalankan kembali program.

![Melengkapi Pengisian Array](week13/pict/dua.png)

Tambahkan kode berikut setelah langkah 4. Jelaskan fungsi dari penonton.length dan penonton[0].length!

```java
System.out.println(penonton.length);
System.out.println(penonton[0].length);
System.out.println(penonton[1].length);
System.out.println(penonton[2].length);
System.out.println(penonton[3].length);
```

* **Jawab:** Penonton.length menampilkan jumlah baris (4), sedangkan penonton[0].length menampilkan jumlah kolom pada baris ke-0 (2).

![Panjang Array dan Baris](week13/pict/tiga.png)

* **Pertanyaan 4:** Apakah penonton[0].length, penonton[1].length, penonton[2].length, dan penonton[3].length memiliki nilai yang sama? Mengapa?
  * **Jawab:** Ya, karena diinstansiasi sebagai array persegi new String[4][2], jadi tiap baris memiliki 2 kolom.

Modifikasi kode pada pertanyaan 4 untuk menampilkan panjang setiap baris menggunakan for loop. Compile, run, lalu amati hasilnya.

```java
System.out.println(penonton.length);
for (int i = 0; i < penonton.length; i++) {
    System.out.println("Panjang baris ke-" + (i + 1) + ": " + penonton[i].length);
}
```

![Panjang Setiap Baris dengan For Loop](week13/pict/empat.png)

Modifikasi kode pada pertanyaan 5 untuk menampilkan panjang setiap baris menggunakan foreach loop. Compile, run, lalu amati hasilnya.

```java
System.out.println(penonton.length);
for (String[] barisPenonton : penonton) {
    System.out.println("Panjang baris: " + barisPenonton.length);
}
```

![Panjang Setiap Baris dengan Foreach Loop](week13/pict/lima.png)

Tambahkan kode untuk menampilkan nama penonton pada baris ke-3 (indeks 2) menggunakan for loop. Compile, run, lalu amati hasilnya.

```java
System.out.println("Penonton pada baris ke-3: ");
for (int i = 0; i < penonton[2].length; i++) {
    System.out.println(penonton[2][i]);
}
```

![Penonton Baris Ke-3 dengan For Loop](week13/pict/enam.png)

Modifikasi kode pada pertanyaan 8 menjadi perulangan dengan foreach loop. Compile, run, lalu amati hasilnya.

```java
System.out.println("Penonton pada baris ke-3: ");
for (String i : penonton[2]) {
    System.out.println(i);
}
```

![Penonton Baris Ke-3 dengan Foreach Loop](week13/pict/tujuh.png)

Modifikasi kode pada pertanyaan 9 untuk menampilkan nama penonton setiap baris. Gunakan String.join(), compile, run, lalu amati hasilnya.

```java
for (int i = 0; i < penonton.length; i++) {
    System.out.println("Penonton pada baris ke-" + (i + 1) + ": " + String.join(", ", penonton[i]));
}
```

![Nama Penonton Setiap Baris dengan String.join](week13/pict/delapan.png)

* **Pertanyaan 10:** Menurut Anda, apa kekurangan dan kelebihan foreach loop dibandingkan for loop?
  * **Jawab:** Kelebihan foreach: Sintaks lebih ringkas, mudah dibaca, dan aman dari kesalahan batas indeks (Out of Bounds). Kekurangan foreach: Tidak memiliki akses ke indeks elemen (i), sehingga tidak bisa digunakan jika kita perlu mengubah (menulis ulang) nilai elemen atau membutuhkan nomor indeks tertentu.
* **Pertanyaan 11:** Berapa indeks baris maksimal untuk array penonton? Dari mana nilai itu diperoleh?
  * **Jawab:** Indeks baris maksimal: 3 (dapat dari penonton.length - 1, karena total ada 4 baris dimulai dari indeks 0).
* **Pertanyaan 12:** Berapa indeks kolom maksimal untuk array penonton? Apakah nilainya sama untuk setiap baris?
  * **Jawab:** Indeks kolom maksimal: 1 (dapat dari penonton[i].length - 1). Nilainya sama untuk setiap baris karena ini adalah array persegi (bukan jagged array).
* **Pertanyaan 13:** Apa fungsi dari String.join()? Jelaskan parameter yang diterimanya.
  * **Jawab:** Berfungsi untuk menggabungkan elemen-elemen di dalam sebuah array (atau koleksi CharSequence) menjadi satu string tunggal dengan menyisipkan pemisah (delimiter) tertentu di antara setiap elemennya. Parameter pertamanya adalah delimiter (contoh: ", "), diikuti oleh array sumber data yang ingin digabungkan.

**Pertanyaan Diskusi:** Pada Langkah 2, semua baris dibuat dengan new String[4][2]. Jika Anda menulis penonton[1] = null; lalu memanggil penonton[1].length, apa yang terjadi? Bandingkan dengan penonton[1][0] = null;. Jelaskan perbedaan antara baris yang null dan elemen yang null.

Apakah penonton.length dapat berubah setelah array dibuat? Bagaimana jika Anda ingin menambah baris? Diskusikan batasan array di Java.

**Jawaban Pertanyaan Diskusi Percobaan 1:**

Jika menulis penonton[1] = null; lalu memanggil penonton[1].length, program akan mengalami NullPointerException karena penonton[1] sekarang merujuk ke null (bukan objek array lagi). Sebaliknya, jika penonton[1][0] = null;, yang bernilai null hanya elemen individu di dalam kolom tersebut, sehingga pemanggilan penonton[1].length tetap berjalan normal (menghasilkan angka 2) karena barisnya masih berupa objek array yang valid.

Ukuran (length) array di Java bersifat tetap (fixed-size) setelah diinstansiasi. penonton.length tidak dapat diubah. Jika ingin menambah baris, kita harus membuat array baru dengan ukuran yang lebih besar lalu menyalin data lama ke array baru tersebut, atau menggunakan struktur data dinamis seperti ArrayList.

---

### 2.2 Percobaan 2: Scanner dan Perulangan untuk Input dan Output Array 2 Dimensi

Percobaan ini melanjutkan Percobaan 1. Data penonton kini dimasukkan lewat keyboard menggunakan Scanner.

Kerangka program pada Jobsheet:

```java
import java.util.Scanner;

public class BioskopWithScanner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int baris, kolom;
        String nama, pilihan;
        String[][] penonton = new String[4][2];
    }
}
```

Kode input penonton dengan Scanner pada Jobsheet:

```java
while (true) {
    System.out.print("Masukkan nama: ");
    nama = sc.nextLine();
    System.out.print("Masukkan baris: ");
    baris = sc.nextInt();
    System.out.print("Masukkan kolom: ");
    kolom = sc.nextInt();
    sc.nextLine();
    penonton[baris - 1][kolom - 1] = nama;
    System.out.print("Input penonton lainnya? (y/n): ");
    pilihan = sc.nextLine();
    if (pilihan.equalsIgnoreCase("n")) {
        break;
    }
}
```

#### 2.2.1 Kode Program Java

```java
import java.util.Scanner;

public class BioskopWithScanner25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[][] penonton = new String[4][2];
        int menu;

        do {
            System.out.println("\n===== MENU BIOSKOP =====");
            System.out.println("1. Input data penonton");
            System.out.println("2. Tampilkan daftar penonton");
            System.out.println("3. Exit");
            System.out.print("Pilih menu: ");
            menu = sc.nextInt();
            sc.nextLine();

            switch (menu) {
                case 1:
                    System.out.print("Masukkan nama: ");
                    String nama = sc.nextLine();

                    int baris, kolom;

                    while (true) {
                        System.out.print("Masukkan baris: ");
                        baris = sc.nextInt();

                        System.out.print("Masukkan kolom: ");
                        kolom = sc.nextInt();
                        sc.nextLine();

                        if (baris < 1 || baris > penonton.length ||
                            kolom < 1 || kolom > penonton[baris - 1].length) {
                            System.out.println("Nomor baris atau kolom tidak tersedia.");
                        } else if (penonton[baris - 1][kolom - 1] != null) {
                            System.out.println("Kursi sudah terisi! Silakan pilih kursi lain.");
                        } else {
                            penonton[baris - 1][kolom - 1] = nama;
                            System.out.println("Data penonton berhasil ditambahkan.");
                            break;
                        }
                    }
                    break;

                case 2:
                    System.out.println("\nDaftar Penonton:");

                    for (int i = 0; i < penonton.length; i++) {
                        for (int j = 0; j < penonton[i].length; j++) {
                            if (penonton[i][j] == null) {
                                System.out.print("***\t");
                            } else {
                                System.out.print(penonton[i][j] + "\t");
                            }
                        }
                        System.out.println();
                    }
                    break;

                case 3:
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Menu tidak tersedia.");
            }

        } while (menu != 3);

        sc.close();
    }
}
```

#### 2.2.2 Hasil Running / Screenshot Output

![Contoh Input Data Penonton](week13/pict/sembilan.png)

#### 2.2.3 Jawaban Pertanyaan / Pertanyaan Refleksi

* **Pertanyaan 1:** Apakah pengisian elemen array dari Scanner harus dilakukan secara berurutan mulai dari indeks ke-0? Jelaskan!
  * **Jawab:** Tidak harus. Pengguna bebas menentukan baris dan kolom berapa saja yang ingin diisi terlebih dahulu (misalnya langsung mengisi baris ke-3 kolom ke-2), selama nomor baris dan kolom tersebut berada di dalam rentang array yang valid.

Modifikasi program agar menampilkan menu berikut:

| Menu | Fungsi |
| :---: | :--- |
| 1 | Input data penonton |
| 2 | Tampilkan daftar penonton |
| 3 | Exit |

![Menu Bioskop](week13/pict/sepuluh.png)

Modifikasi program untuk menangani nomor baris atau kolom yang tidak tersedia (misalnya baris 7 atau kolom 0).

![Validasi Baris dan Kolom](week13/pict/sebelas.png)

Pada menu 1, tampilkan peringatan jika kursi yang dipilih sudah terisi penonton lain, lalu minta baris dan kolom kembali.

Petunjuk: Kursi terisi dapat dicek dengan penonton[baris - 1][kolom - 1] != null. Pengecekan rentang juga perlu dilakukan terhadap penonton.length untuk baris, dan penonton[baris - 1].length untuk kolom.

![Validasi Kursi Terisi](week13/pict/duabelas.png)

Pada menu 2, jika sebuah kursi kosong (null), tampilkan *** sebagai pengganti null.

![Tampilan Kursi Kosong](week13/pict/tigabelas.png)

**Pertanyaan Diskusi:** Jika pengguna mengetik huruf pada prompt baris, nextInt() akan melempar InputMismatchException. Coba, lalu diskusikan bagaimana program seharusnya menangani kesalahan input ini.

Jika jumlah baris dan kolom kursi ditentukan oleh pengguna saat program berjalan, bagian mana dari kode yang harus diubah? Mengapa array 2 dimensi tidak bisa diubah ukurannya setelah dibuat?

**Jawaban Pertanyaan Diskusi**

Program sebaiknya melakukan pengecekan terlebih dahulu sebelum membaca input angka. Salah satu caranya menggunakan hasNextInt() untuk memastikan input yang dimasukkan benar-benar angka. Kalau pengguna memasukkan huruf, program menampilkan peringatan dan meminta input ulang supaya program tidak langsung error atau berhenti.

Bagian deklarasi array harus diubah menjadi new String[jumlahBaris][jumlahKolom], kemudian jumlah baris dan kolom dimasukkan oleh pengguna melalui Scanner. Array di Java ukurannya sudah ditentukan ketika dibuat, jadi tidak bisa langsung ditambah atau dikurangi. Kalau ingin mengubah ukurannya, kita harus membuat array baru.

---

### 2.3 Percobaan 3: Array 2 Dimensi dengan Panjang Baris Berbeda

Pada percobaan ini dibuat array 2 dimensi dengan jumlah kolom yang berbeda untuk setiap baris.

Kode array dengan panjang baris berbeda pada Jobsheet:

```java
int[][] myNumbers = new int[3][];
myNumbers[0] = new int[5];
myNumbers[1] = new int[3];
myNumbers[2] = new int[1];
```

Kode untuk menampilkan setiap baris:

```java
import java.util.Arrays;

for (int i = 0; i < myNumbers.length; i++) {
    System.out.println(Arrays.toString(myNumbers[i]));
}
```

#### 2.3.1 Kode Program Java

```java
public class Numbers25 {
    public static void main(String[] args) {
        int[][] myNumbers = {
            {1, 2, 3},
            {4, 5, 6}
        };

        int[][] salinan = new int[myNumbers.length][];

        for (int i = 0; i < myNumbers.length; i++) {
            salinan[i] = myNumbers[i].clone();
        }

        salinan[0][0] = 99;

        System.out.println("Array asli:");
        for (int i = 0; i < myNumbers.length; i++) {
            for (int j = 0; j < myNumbers[i].length; j++) {
                System.out.print(myNumbers[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("Array salinan:");
        for (int i = 0; i < salinan.length; i++) {
            for (int j = 0; j < salinan[i].length; j++) {
                System.out.print(salinan[i][j] + " ");
            }
            System.out.println();
        }
    }
}
```

#### 2.3.2 Hasil Running / Screenshot Output

![Array 2 Dimensi dengan Panjang Baris Berbeda](week13/pict/empatbelas.png)

#### 2.3.3 Jawaban Pertanyaan / Pertanyaan Refleksi

* **Pertanyaan 1:** Apa fungsi dari Arrays.toString()?
  * **Jawab:** Digunakan untuk menampilkan isi array dalam bentuk teks sehingga lebih mudah dibaca. Jadi, isi array tidak ditampilkan sebagai alamat objek, tetapi sebagai daftar elemen.
* **Pertanyaan 2:** Pada Kode 16, Arrays.toString() dipanggil pada myNumbers[i]. Ganti pemanggilannya menjadi Arrays.toString(myNumbers), lalu compile dan jalankan. Apa yang tampil? Jelaskan.
  * **Jawab:** Yang muncul adalah representasi objek array, bukan isi dari setiap baris. Hal ini terjadi karena Arrays.toString() hanya menampilkan elemen pada tingkat pertama. Karena myNumbers merupakan array 2 dimensi, setiap elemennya masih berupa array sehingga yang ditampilkan adalah identitas objeknya.

![Hasil Arrays.toString pada Array 2 Dimensi](week13/pict/limabelas.png)

* **Pertanyaan 3:** Jalankan juga System.out.println(Arrays.deepToString(myNumbers));. Bandingkan hasilnya dengan Kode 16. Mengapa deepToString() diperlukan untuk array 2 dimensi?
  * **Jawab:** Perbedaannya, Arrays.toString() hanya menampilkan isi array satu tingkat, sedangkan Arrays.deepToString() bisa menampilkan isi array sampai ke bagian dalamnya. Jadi, deepToString() diperlukan agar isi array 2 dimensi bisa ditampilkan secara lengkap dan mudah dibaca.

![Hasil Arrays.deepToString](week13/pict/enambelas.png)

* **Pertanyaan 4:** Apa nilai default untuk elemen array dengan tipe data int?
  * **Jawab:** Nilai default untuk elemen array bertipe int adalah 0. Jadi, ketika array dibuat tetapi elemennya belum diisi, semua elemennya otomatis bernilai 0.

Tambahkan kode berikut untuk menampilkan panjang setiap baris. Compile dan run, lalu amati hasilnya.

```java
for (int i = 0; i < myNumbers.length; i++) {
    System.out.println("Panjang baris ke-" + (i + 1) + ": " + myNumbers[i].length);
}
```

![Panjang Setiap Baris](week13/pict/tujuhbelas.png)

Kode untuk mengganti panjang baris pertama:

```java
myNumbers[0] = new int[7];
System.out.println(myNumbers.length);
System.out.println(myNumbers[0].length);
```

* **Pertanyaan 5:** Array myNumbers memiliki panjang yang berbeda untuk setiap barisnya. Apakah panjang array dapat dimodifikasi setelah diinstansiasi? Jelaskan.
  * **Jawab:** Tidak bisa diubah secara langsung karena ukuran array di Java sudah ditentukan ketika pertama kali dibuat. Kalau ingin mengubah panjangnya, kita harus membuat array baru dengan ukuran yang diinginkan, kemudian mengganti referensi array yang lama.
* **Pertanyaan 6:** Jalankan myNumbers[0] = new int[7]; setelah instansiasi, lalu cetak myNumbers.length dan myNumbers[0].length. Bagian mana yang berubah? Mengapa?
  * **Jawab:** Bagian yang berubah adalah panjang baris pertama, dari 5 menjadi 7 elemen. Sedangkan jumlah baris tetap 3. Hal ini karena kita hanya mengganti array pada indeks baris pertama dengan array baru yang memiliki 7 elemen.

![Perubahan Panjang Baris](week13/pict/delapanbelas.png)

**Pertanyaan Diskusi:** Jalankan kode berikut: int[][] salinan = myNumbers; salinan[0][0] = 99; System.out.println(myNumbers[0][0]);. Mengapa nilai myNumbers ikut berubah? Apa perbedaannya dengan menyalin nilai satu per satu menggunakan perulangan?

Jika Anda ingin menyalin array 2 dimensi secara benar, bagaimana kode penyalinannya? Apakah clone() sudah cukup? Coba uji dengan array yang berisi array.

**Jawaban Pertanyaan Diskusi**

Mengapa nilai myNumbers ikut berubah? Apa perbedaannya dengan menyalin nilai satu per satu menggunakan perulangan?

* **Jawab:** Karena salinan dan myNumbers mengarah ke array yang sama di memori. Jadi, ketika nilai pada salinan[0][0] diubah menjadi 99, nilai pada myNumbers[0][0] juga ikut berubah.

![Salinan Array Mengacu ke Array yang Sama](week13/pict/sembilanbelas.png)

Jika ingin menyalin array 2 dimensi secara benar, bagaimana kode penyalinannya? Apakah clone() sudah cukup? Coba uji dengan array yang berisi array.

* **Jawab:** Untuk menyalin array 2 dimensi secara benar, kita bisa membuat array baru lalu menyalin setiap baris menggunakan perulangan dan clone(). Kalau hanya menggunakan clone() pada array utama, yang tersalin hanya array luarnya, sedangkan array di dalamnya masih mengarah ke tempat yang sama.

![Menyalin Array 2 Dimensi](week13/pict/duapuluh.png)

---

### 2.4 Percobaan 4: Studi Kasus SIAKAD

Di dalam Sistem Informasi Akademik (SIAKAD), dosen memasukkan nilai tiga mata kuliah, yaitu Dasar Pemrograman, Matematika, dan CTPS, untuk 4 orang mahasiswa.

Kerangka program SIAKAD pada Jobsheet:

```java
import java.util.Scanner;

public class SIAKAD {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] nilai = new int[4][3];
    }
}
```

Kode input nilai dengan nested loop:

```java
for (int i = 0; i < nilai.length; i++) {
    System.out.println("Input nilai mahasiswa ke-" + (i + 1));
    for (int j = 0; j < nilai[i].length; j++) {
        System.out.print("Nilai mata kuliah " + (j + 1) + ": ");
        nilai[i][j] = sc.nextInt();
    }
}
```

Kode untuk menghitung rata-rata setiap mahasiswa:

```java
for (int i = 0; i < nilai.length; i++) {
    System.out.println("Input nilai mahasiswa ke-" + (i + 1));
    double totalPerSiswa = 0;
    for (int j = 0; j < nilai[i].length; j++) {
        System.out.print("Nilai mata kuliah " + (j + 1) + ": ");
        nilai[i][j] = sc.nextInt();
        totalPerSiswa += nilai[i][j];
    }
    System.out.println("Nilai rata-rata: " + totalPerSiswa / nilai[i].length);
}
```

Kode untuk menghitung rata-rata setiap mata kuliah:

```java
System.out.println("\n========================================");
System.out.println("Rata-rata nilai setiap mata kuliah:");
for (int j = 0; j < nilai[0].length; j++) {
    double totalPerMatkul = 0;
    for (int i = 0; i < nilai.length; i++) {
        totalPerMatkul += nilai[i][j];
    }
    System.out.println("Mata kuliah " + (j + 1) + ": " + totalPerMatkul / nilai.length);
}
```

#### 2.4.1 Kode Program Java

```java
import java.util.Scanner;

public class SIAKAD25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah mahasiswa: ");
        int jumlahMahasiswa = sc.nextInt();

        System.out.print("Masukkan jumlah mata kuliah: ");
        int jumlahMataKuliah = sc.nextInt();

        int[][] nilai = new int[jumlahMahasiswa][jumlahMataKuliah];

        // Input nilai mahasiswa
        for (int i = 0; i < nilai.length; i++) {
            System.out.println("\nInput nilai mahasiswa ke-" + (i + 1));

            double totalPerSiswa = 0;

            for (int j = 0; j < nilai[i].length; j++) {
                System.out.print("Nilai mata kuliah " + (j + 1) + ": ");
                nilai[i][j] = sc.nextInt();

                totalPerSiswa += nilai[i][j];
            }

            System.out.println("Nilai rata-rata: "
                    + totalPerSiswa / nilai[i].length);
        }

        // Menghitung rata-rata setiap mata kuliah
        System.out.println("\n========================================");
        System.out.println("Rata-rata nilai setiap mata kuliah:");

        for (int j = 0; j < nilai[0].length; j++) {
            double totalPerMatkul = 0;

            for (int i = 0; i < nilai.length; i++) {
                totalPerMatkul += nilai[i][j];
            }

            System.out.println("Mata kuliah " + (j + 1) + ": "
                    + totalPerMatkul / nilai.length);
        }

        sc.close();
    }
}
```

#### 2.4.2 Hasil Running / Screenshot Output

![Hasil Perhitungan Rata-Rata Nilai SIAKAD](week13/pict/duasatu.png)

#### 2.4.3 Jawaban Pertanyaan / Pertanyaan Refleksi

* **Pertanyaan 1:** Bagaimana jika jumlah mahasiswa dan jumlah mata kuliah berubah? Modifikasi program SIAKAD agar jumlah mahasiswa dan mata kuliah dapat ditentukan saat program berjalan.
  * **Jawab:** Jumlah mahasiswa dan mata kuliah bisa ditentukan sendiri oleh pengguna melalui Scanner. Jadi, program tidak lagi menggunakan ukuran array yang tetap seperti new int[4][3], tetapi menggunakan new int[jumlahMahasiswa][jumlahMataKuliah]. Perulangan juga menggunakan .length supaya menyesuaikan jumlah data yang dimasukkan.

![Jumlah Mahasiswa dan Mata Kuliah dari Input](week13/pict/duadua.png)

Program sekarang bisa menerima jumlah mahasiswa dan mata kuliah sesuai keinginan pengguna. Misalnya, jika pengguna memasukkan 3 mahasiswa dan 2 mata kuliah, maka array otomatis dibuat dengan ukuran 3 × 2. Perhitungan rata-rata juga menyesuaikan jumlah data tersebut.

**Pertanyaan Diskusi:** Pada Kode 20, variabel totalPerSiswa dideklarasikan di dalam loop luar. Apa yang terjadi jika deklarasinya dipindah ke luar loop? Jelaskan dengan contoh nilai.

Jika ada nilai yang belum diisi (bernilai 0 secara default), bagaimana pengaruhnya terhadap rata-rata? Diskusikan apakah program perlu membedakan "belum diisi" dari "nilainya 0".

**Jawaban Pertanyaan Diskusi**

Pada Kode 20, variabel totalPerSiswa dideklarasikan di dalam loop luar. Apa yang terjadi jika deklarasinya dipindah ke luar loop? Jelaskan dengan contoh nilai.

* **Jawab:** Jika totalPerSiswa dipindahkan ke luar loop, nilai total dari mahasiswa sebelumnya bisa ikut terhitung pada mahasiswa berikutnya karena nilainya tidak otomatis kembali menjadi 0. Contohnya, mahasiswa pertama memiliki total nilai 240. Jika total tersebut tidak direset, kemudian mahasiswa kedua memiliki total nilai 210, maka totalnya menjadi 450. Akibatnya, hasil rata-rata mahasiswa kedua menjadi salah.

Jika ada nilai yang belum diisi (bernilai 0 secara default), bagaimana pengaruhnya terhadap rata-rata? Diskusikan apakah program perlu membedakan "belum diisi" dari "nilainya 0".

* **Jawab:** Jika ada nilai yang belum diisi, maka nilai tersebut otomatis dianggap 0 dan tetap ikut dihitung dalam rata-rata. Akibatnya, hasil rata-rata bisa menjadi lebih rendah.

Menurut saya, program perlu membedakan nilai yang belum diisi dengan nilai 0 yang memang diberikan. Tujuannya supaya hasil perhitungan rata-rata lebih akurat dan tidak salah menganggap mahasiswa yang belum memiliki nilai sebagai mahasiswa yang mendapat nilai 0.

---

## 3: TUGAS MANDIRI

Implementasikan flowchart latihan survei pada slide Dasar Pemrograman (Teori) ke dalam program Java. Data survei terdiri dari 10 responden dan 6 pertanyaan dengan jawaban 1 sampai 5. Program harus:

- menyimpan hasil survei ke dalam array 2 dimensi;
- menampilkan nilai rata-rata untuk setiap responden;
- menampilkan nilai rata-rata untuk setiap pertanyaan;
- menampilkan nilai rata-rata secara keseluruhan.

#### 3.1 Kode Program Survei

```java
import java.util.Scanner;

public class Survei25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final int JUMLAH_RESPONDEN = 10;
        final int JUMLAH_PERTANYAAN = 6;

        int[][] survei = new int[JUMLAH_RESPONDEN][JUMLAH_PERTANYAAN];

        double totalKeseluruhan = 0;

        //input hasil survei
        System.out.println("===== INPUT DATA SURVEI =====");

        for (int i = 0; i < JUMLAH_RESPONDEN; i++) {
            System.out.println("\nResponden ke-" + (i + 1));

            for (int j = 0; j < JUMLAH_PERTANYAAN; j++) {
                int jawaban;

                while (true) {
                    System.out.print("Pertanyaan ke-" + (j + 1) + ": ");

                    if (sc.hasNextInt()) {
                        jawaban = sc.nextInt();

                        if (jawaban >= 1 && jawaban <= 5) {
                            break;
                        } else {
                            System.out.println("Jawaban harus 1 sampai 5!");
                        }
                    } else {
                        System.out.println("Input harus berupa angka!");
                        sc.next();
                    }
                }

                survei[i][j] = jawaban;
                totalKeseluruhan += jawaban;
            }
        }

        //rata-rata tiap responden
        System.out.println("\n===== RATA-RATA SETIAP RESPONDEN =====");

        for (int i = 0; i < JUMLAH_RESPONDEN; i++) {
            double totalResponden = 0;

            for (int j = 0; j < JUMLAH_PERTANYAAN; j++) {
                totalResponden += survei[i][j];
            }

            double rataRata = totalResponden / JUMLAH_PERTANYAAN;

            System.out.printf("Responden ke-%d: %.2f%n",
                    (i + 1), rataRata);
        }

        //rata-rata tiap pertanyaan
        System.out.println("\n===== RATA-RATA SETIAP PERTANYAAN =====");

        for (int j = 0; j < JUMLAH_PERTANYAAN; j++) {
            double totalPertanyaan = 0;

            for (int i = 0; i < JUMLAH_RESPONDEN; i++) {
                totalPertanyaan += survei[i][j];
            }

            double rataRata = totalPertanyaan / JUMLAH_RESPONDEN;

            System.out.printf("Pertanyaan ke-%d: %.2f%n",
                    (j + 1), rataRata);
        }

        //rata-rata keseluruhan
        double rataRataKeseluruhan =
                totalKeseluruhan /
                (JUMLAH_RESPONDEN * JUMLAH_PERTANYAAN);

        System.out.println("\n===== RATA-RATA KESELURUHAN =====");
        System.out.printf("Rata-rata seluruh jawaban: %.2f%n",
                rataRataKeseluruhan);

        sc.close();
    }
}
```

#### 3.2 Hasil Running / Screenshot Output

![Hasil Program Survei](week13/pict/duatiga.png)

---

## 4: REFLEKSI

* **Pertanyaan 1:** Sebutkan dua situasi nyata yang cocok dimodelkan dengan array 2 dimensi, dan jelaskan apa yang menjadi baris serta kolomnya.
  * **Jawab:** Data nilai mahasiswa, barisnya merupakan mahasiswa dan kolomnya merupakan mata kuliah. Jadwal pelajaran, barisnya merupakan hari dan kolomnya merupakan jam pelajaran.
* **Pertanyaan 2:** Apa perbedaan utama antara array 2 dimensi yang persegi dan jagged array? Berikan satu contoh penggunaan untuk masing-masing.
  * **Jawab:** Array 2 dimensi biasa memiliki jumlah kolom yang sama pada setiap baris, sedangkan jagged array memiliki jumlah kolom yang berbeda pada setiap baris. Contohnya, array biasa digunakan untuk menyimpan nilai mahasiswa dengan jumlah mata kuliah yang sama, sedangkan jagged array bisa digunakan untuk menyimpan jumlah anggota kelompok yang berbeda-beda.
* **Pertanyaan 3:** Di bagian mana pada jobsheet ini Anda paling sering melakukan kesalahan indeks? Bagaimana cara mencegahnya?
  * **Jawab:** Menurut saya, kesalahan indeks paling sering terjadi saat mengakses baris dan kolom array, terutama karena indeks dimulai dari 0, bukan 1. Cara mencegahnya adalah dengan memperhatikan batas indeks dan menggunakan .length supaya tidak salah saat mengakses elemen array.

---

## 5: KESIMPULAN

Array 2 dimensi menyimpan data dalam bentuk baris dan kolom, dengan akses elemen menggunakan indeks baris dan kolom yang dimulai dari 0. Nested loop dapat digunakan untuk mengisi, menampilkan, dan mengolah data array, sedangkan `length` membantu menyesuaikan perulangan dengan ukuran array. Array 2 dimensi dapat berbentuk persegi dengan panjang baris yang sama atau jagged array dengan panjang baris yang berbeda. Penerapan pada studi kasus bioskop, SIAKAD, dan survei menunjukkan penggunaan array 2 dimensi untuk menyimpan serta menghitung data.
