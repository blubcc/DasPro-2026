# JOBSHEET 12 - FUNGSI

**Identitas Mahasiswa:**
* **Nama:** Rediswa Janya
* **NIM:** 264107020243
* **Kelas / No. Presensi:** TI-1D/25

---

## 1: TUJUAN PRAKTIKUM

Mahasiswa mampu memahami penggunaan fungsi static pada Java dengan parameter dan mengembalikan nilai.

Mahasiswa mampu membuat program menggunakan fungsi static dan mengeksekusi fungsi tersebut.

Mahasiswa mampu menggunakan parameter varargs dan membandingkan program yang ditulis dengan fungsi dan tanpa fungsi.

---

## 2: HASIL PERCOBAAN & ANALISIS

### 2.1 Percobaan 1: Membuat Fungsi Tanpa Parameter

Buat package baru dengan nama Jobsheet12, selanjutnya buat class baru, dan simpan file tersebut dengan nama KafeNoAbsen.java.

Buat fungsi main di dalam class tersebut, dan eksekusi fungsi Menu dari dalam fungsi main.

Jalankan program, lalu push dan commit ke git.

#### 2.1.1 Kode Program Java

```java
package week14;
import java.util.Scanner;
public class Kafe25 {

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
        System.out.println("2. Cappucino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("===========================");
    }

    public static int hitungTotalHarga25(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }

    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int persenDiskon = 0;

        if (kodePromo.equals("DISKON50")) {
            persenDiskon = 50;
        } else if (kodePromo.equals("DISKON30")) {
            persenDiskon = 30;
        } else {
            System.out.println("Kode promo invalid");
        }

        if (isMember) {
            persenDiskon += 10;
        }

        return total * persenDiskon / 100;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Menu("Andi", true, 15);

        int totalBayar = 0;
        boolean isMember = true;

        while (true) {
            System.out.print("\nMasukkan nomor menu (1-6, 0 untuk selesai): ");
            int pilihanMenu = sc.nextInt();

            if (pilihanMenu == 0) {
                break;
            }

            if (pilihanMenu < 1 || pilihanMenu > 6) {
                System.out.println("Menu tidak tersedia");
                continue;
            }

            System.out.print("Masukkan jumlah item: ");
            int banyakItem = sc.nextInt();

            totalBayar += hitungTotalHarga25(pilihanMenu, banyakItem);
        }

        System.out.print("Masukkan kode promo: ");
        String kodePromo = sc.next();

        int diskon = hitungDiskon(totalBayar, kodePromo, isMember);
        int totalAkhir = totalBayar - diskon;

        System.out.println("\nTotal harga: Rp " + totalBayar);
        System.out.println("Besar diskon: Rp " + diskon);
        System.out.println("Total yang harus dibayar: Rp " + totalAkhir);

        sc.close();
    }
}
```

#### 2.1.2 Hasil Running / Screenshot Output

![Hasil Percobaan 1](week14/pict/1.png)

#### 2.1.3 Jawaban Pertanyaan / Pertanyaan Refleksi

* **Pertanyaan 1:** Apakah fungsi tanpa parameter selalu harus bertipe void? Jelaskan, lalu berikan satu contoh fungsi tanpa parameter yang mengembalikan nilai dalam konteks program kafe (misalnya jumlahMenu() yang mengembalikan nilai 6).
  * **Jawab:** Tidak, fungsi tanpa parameter tidak harus bertipe void. Fungsi tanpa parameter bisa menggunakan tipe data lain seperti int, String, atau double jika fungsi tersebut mengembalikan suatu nilai. Contohnya jumlahMenu() yang bertipe int dan mengembalikan nilai 6 karena terdapat 6 menu di kafe.

* **Pertanyaan 2:** Panggil fungsi Menu() sebanyak tiga kali di dalam fungsi main, lalu jalankan program. Bandingkan dengan cara menampilkan daftar menu tiga kali dengan menulis langsung perintahnya di main tanpa fungsi: berapa baris kode yang harus ditulis pada masing-masing cara? Apa keuntungan menggunakan fungsi?
  * **Jawab:** Jika menggunakan fungsi, cukup menuliskan Menu(); sebanyak tiga kali di dalam main, jadi hanya 3 baris kode pemanggilan. Sedangkan jika tanpa fungsi, harus menulis ulang seluruh perintah untuk menampilkan daftar menu sebanyak tiga kali, sekitar 27 baris perintah output. Keuntungan menggunakan fungsi adalah kode menjadi lebih ringkas, tidak perlu menulis perintah berulang-ulang, dan lebih mudah diperbaiki jika ada perubahan.

* **Pertanyaan 3:** Hapus kata kunci static pada fungsi Menu(), lalu kompilasi program. Pesan error apa yang muncul? Jelaskan mengapa error tersebut terjadi.
  * **Jawab:** Error yang muncul biasanya non-static method Menu() cannot be referenced from a static context. Error tersebut terjadi karena fungsi main() bersifat static, sedangkan fungsi Menu() yang sudah dihapus static-nya menjadi non-static. Jadi, fungsi Menu() tidak bisa dipanggil secara langsung dari main() tanpa membuat objek terlebih dahulu.

* **Pertanyaan 4:** Pindahkan deklarasi fungsi Menu() ke bawah fungsi main, lalu jalankan program. Apakah hasilnya berubah? Uraikan alur eksekusi program, mulai dari program dijalankan sampai daftar menu tampil di layar, lalu jelaskan mengapa urutan penulisan fungsi di dalam class tidak memengaruhi urutan eksekusinya.
  * **Jawab:** Hasilnya tidak berubah, daftar menu tetap tampil seperti sebelumnya. Saat program dijalankan, Java terlebih dahulu menjalankan fungsi main(), kemudian fungsi Menu() dipanggil dari dalam main(). Setelah itu, perintah di dalam Menu() dijalankan sampai selesai dan daftar menu ditampilkan. Urutan penulisan fungsi di dalam class tidak memengaruhi urutan eksekusi karena program berjalan berdasarkan pemanggilan fungsi, bukan berdasarkan posisi penulisannya.

---

### 2.2 Percobaan 2: Membuat Fungsi Dengan Parameter

Buka kembali class KafeNoAbsen.java yang sudah dibuat pada Percobaan 1.

Ubah fungsi Menu dengan dua buah parameter bertipe String dan boolean.

Eksekusi fungsi Menu() dari dalam fungsi main.

#### 2.2.1 Kode Program Java

```java
package week14;
import java.util.Scanner;

public class Kafe25 {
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
        System.out.println("2. Cappucino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("===========================");
    }

    public static void main(String[] args) {
        Menu("Andi", true, 15);
    }
}
```

#### 2.2.2 Hasil Running / Screenshot Output

Jalankan program dan amati outputnya. Kemudian ubah pemanggilan menjadi Menu("Budi", false) dan bandingkan hasilnya.

![Hasil Percobaan 2 dengan Menu("Andi", true)](week14/pict/2.png)

![Hasil Percobaan 2 dengan Menu("Budi", false)](week14/pict/3.png)

Modifikasi program dengan menambahkan parameter jamKunjung dan input dari Scanner.

Uji program untuk pelanggan "Budi" yang merupakan member dan datang pukul 15.

![Hasil Percobaan 2 dengan Happy Hour](week14/pict/4.png)

#### 2.2.3 Jawaban Pertanyaan / Pertanyaan Refleksi

* **Pertanyaan 1:** Apakah kegunaan parameter di dalam fungsi? Jelaskan dengan mengacu pada parameter namaPelanggan dan isMember pada fungsi Menu(): bagaimana nilai yang dikirim dari main memengaruhi output? Bandingkan hasil Menu("Andi", true) dan Menu("Budi", false) pada langkah 4.
  * **Jawab:** Parameter digunakan untuk menerima nilai dari pemanggilan fungsi. namaPelanggan untuk nama pelanggan, sedangkan isMember untuk menentukan apakah pelanggan mendapat diskon member.

* **Pertanyaan 2:** Jelaskan perbedaan antara parameter dan argumen dengan menunjuk langsung pada deklarasi Menu(String namaPelanggan, boolean isMember) dan pemanggilan Menu("Andi", true).
  * **Jawab:** Parameter adalah variabel penerima nilai pada deklarasi fungsi, yaitu namaPelanggan dan isMember. Argumen adalah nilai yang dikirim saat fungsi dipanggil, yaitu "Andi" dan true.

* **Pertanyaan 3:** Coba dua pemanggilan berikut secara bergantian: Menu() dan Menu(true, "Andi"). Tuliskan pesan error yang muncul untuk masing-masing pemanggilan. Berdasarkan kedua error tersebut, aturan apa saja yang harus dipenuhi argumen ketika memanggil sebuah fungsi?
  * **Jawab:** Menu() error karena tidak memberikan argumen, sedangkan Menu(true, "Andi") error karena tipe dan urutan argumen tidak sesuai. Argumen harus sesuai jumlah, tipe data, dan urutan parameternya.

* **Pertanyaan 4:** Perhatikan potongan kode berikut. Tuliskan output yang dihasilkan, lalu jelaskan mengapa perubahan nilai nama di dalam fungsi ubahNama() tidak memengaruhi variabel nama di fungsi main. Berdasarkan hasil tersebut, apakah parameter sama dengan variabel di main? Jelaskan.
  * **Jawab:** Output: Di dalam fungsi: Tamu
  Di main: Andi
  Output tersebut terjadi karena variabel nama di dalam fungsi ubahNama() hanya mengubah nilai parameter yang diterima oleh fungsi, bukan variabel nama yang ada di main(). Jadi, meskipun nama di dalam fungsi berubah menjadi "Tamu", nama di main() tetap "Andi". Parameter bukan variabel yang sama dengan variabel di main(), meskipun namanya sama.

---

### 2.3 Percobaan 3: Membuat Fungsi dengan Nilai Kembalian

Buka kembali class KafeNoAbsen.java yang sudah digunakan pada Percobaan 1 dan 2.

Pada class yang sama buat fungsi hitungTotalHargaNoAbsen di dalam class tersebut yang mengembalikan nilai total harga dan parameter masukan pilihan Menu dan banyaknya pesanan. Tambahkan daftar harga untuk setiap menu kafe dalam variabel berupa Array.

Modifikasi fungsi main di dalam class tersebut, dan eksekusi fungsi Menu() dari dalam fungsi main untuk menampilkan daftar menu kafe.

Selanjutnya modifikasi fungsi main sehingga program dapat meminta input dari pengguna untuk pilihanMenu dan banyakItem. Fungsi main memanggil fungsi hitungTotalHargaNoAbsen(pilihanMenu, banyakItem) dan menyimpan nilai kembalian ke dalam variabel totalBayar, lalu menampilkan totalBayar.

Tambahkan import java.util.Scanner; pada baris paling atas file.

#### 2.3.1 Kode Program Java

```java
package week14;
import java.util.Scanner;

public class Kafe25 {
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
        System.out.println("2. Cappucino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("===========================");
    }

    public static int hitungTotalHarga25(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }

    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int persenDiskon = 0;

        if (kodePromo.equals("DISKON50")) {
            persenDiskon = 50;
        } else if (kodePromo.equals("DISKON30")) {
            persenDiskon = 30;
        } else {
            System.out.println("Kode promo invalid");
        }

        if (isMember) {
            persenDiskon += 10;
        }

        return total * persenDiskon / 100;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Menu("Andi", true, 15);

        int totalBayar = 0;
        boolean isMember = true;

        while (true) {
            System.out.print("\nMasukkan nomor menu (1-6, 0 untuk selesai): ");
            int pilihanMenu = sc.nextInt();

            if (pilihanMenu == 0) {
                break;
            }

            if (pilihanMenu < 1 || pilihanMenu > 6) {
                System.out.println("Menu tidak tersedia");
                continue;
            }

            System.out.print("Masukkan jumlah item: ");
            int banyakItem = sc.nextInt();

            totalBayar += hitungTotalHarga25(pilihanMenu, banyakItem);
        }

        System.out.print("Masukkan kode promo: ");
        String kodePromo = sc.next();

        int diskon = hitungDiskon(totalBayar, kodePromo, isMember);
        int totalAkhir = totalBayar - diskon;

        System.out.println("\nTotal harga: Rp " + totalBayar);
        System.out.println("Besar diskon: Rp " + diskon);
        System.out.println("Total yang harus dibayar: Rp " + totalAkhir);

        sc.close();
    }
}
```

#### 2.3.2 Hasil Running / Screenshot Output

Jalankan program dan amati apakah nilai total yang ditampilkan sudah sesuai dengan harga dan jumlah pesanan.

![Hasil Percobaan 3](week14/pict/5.png)

Modifikasi program agar pengguna dapat memesan lebih dari satu jenis menu dan nomor menu di luar 1 sampai 6 ditolak.

![Pesanan Lebih dari Satu Menu](week14/pict/6.png)

Buat fungsi baru hitungDiskon(int total, String kodePromo, boolean isMember) yang mengembalikan nominal diskon.

Jika kodePromo adalah "DISKON50", diskonnya 50%. Jika "DISKON30", diskonnya 30%. Selain itu, tampilkan "Kode promo invalid" dan tidak ada diskon dari kode promo.

Pelanggan member mendapat tambahan diskon 10%.

Fungsi main menampilkan total harga, besar diskon, dan total yang harus dibayar.

![Hasil Perhitungan Diskon](week14/pict/7.png)

#### 2.3.3 Jawaban Pertanyaan / Pertanyaan Refleksi

* **Pertanyaan 1:** Sebutkan tipe data nilai kembalian dan parameter fungsi hitungTotalHargaNoAbsen serta arti masing-masing parameter dalam konteks program kafe. Bandingkan dengan fungsi Menu() yang bertipe void. Kapan suatu fungsi membutuhkan nilai kembalian dan kapan tidak?
  * **Jawab:** Fungsi hitungTotalHarga25 memiliki nilai kembalian bertipe int dan dua parameter yaitu pilihanMenu untuk nomor menu serta banyakItem untuk jumlah pesanan. Fungsi membutuhkan nilai kembalian jika hasil perhitungannya akan digunakan lagi, sedangkan fungsi Menu() bertipe void karena hanya menampilkan menu.

* **Pertanyaan 2:** Panggil hitungTotalHargaNoAbsen tanpa menyimpan nilai kembaliannya ke variabel totalBayar.
  * **Jawab:** Tidak error. Program tetap berjalan, tetapi nilai totalnya tidak disimpan atau ditampilkan karena hasil fungsi tidak digunakan.

* **Pertanyaan 3:** Hapus baris return hargaTotal; lalu kompilasi.
  * **Jawab:** Error. Program akan error saat dikompilasi karena fungsi bertipe int harus mengembalikan nilai menggunakan return.

* **Pertanyaan 4:** Mana yang menimbulkan error dan mana yang tidak? Apa yang dapat disimpulkan tentang aturan penggunaan return?
  * **Jawab:** Panggilan fungsi tanpa menyimpan nilai kembaliannya tidak menimbulkan error, sedangkan penghapusan return pada fungsi bertipe int menimbulkan error. Suatu fungsi yang bertipe selain void wajib mengembalikan nilai yang sesuai dengan tipe datanya.

* **Pertanyaan 5:** Jalankan program lalu masukkan nomor menu 7, kemudian 0. Error apa yang muncul dan apa penyebabnya?
  * **Jawab:** Nomor menu 7 menyebabkan ArrayIndexOutOfBoundsException karena indeks array harga tidak tersedia. Nomor menu 0 juga menyebabkan error karena indeks array menjadi -1.

---

### 2.4 Percobaan 4: Fungsi Varargs

Buat class baru, simpan file tersebut dengan nama PengunjungCafeNoAbsen.java.

Buatlah fungsi daftarPengunjung (bertipe void) di dalam class tersebut dengan menggunakan parameter varargs.

Buat fungsi main di dalam class tersebut, dan eksekusi fungsi daftarPengunjung dari dalam fungsi main.

#### 2.4.1 Kode Program Java

```java
package week14;

public class PengunjungCafe25 {
    static int hitungTotalBelanja(int... harga) {
        int total = 0;

        for (int nilai : harga) {
            total += nilai;
        }

        return total;
    }

    public static void main(String[] args) {
        System.out.println("Total 1 argumen: Rp " + hitungTotalBelanja(15000));
        System.out.println("Total 3 argumen: Rp " + hitungTotalBelanja(15000, 20000, 10000));
        System.out.println("Total 5 argumen: Rp " + hitungTotalBelanja(15000, 20000, 10000, 12000, 18000));
    }
}
```

#### 2.4.2 Hasil Running / Screenshot Output

Jalankan program dan amati hasilnya.

![Hasil Percobaan 4](week14/pict/8.png)

Tambahkan pemanggilan dengan jumlah argumen yang berbeda-beda.

![Perbedaan Jumlah Argumen Varargs](week14/pict/9.png)

Modifikasi fungsi daftarPengunjung menggunakan perulangan for-each.

![Pengujian Varargs sebagai Array](week14/pict/10.png)

Ubah fungsi menjadi daftarPengunjung(int nomorMeja, String... namaPengunjung).

![Pengujian Aturan Parameter Varargs](week14/pict/11.png)

Buat fungsi hitungTotalBelanja(int... harga) yang mengembalikan jumlah seluruh harga.

![Hasil Fungsi Varargs Hitung Total Belanja](week14/pict/12.png)

#### 2.4.3 Jawaban Pertanyaan / Pertanyaan Refleksi

* **Pertanyaan 1:** Jelaskan arti penulisan parameter String... namaPengunjung pada Percobaan 4. Berapa banyak argumen yang boleh dikirim ke fungsi tersebut? Buktikan dengan memanggil daftarPengunjung() tanpa argumen: apakah program error saat kompilasi, error saat dijalankan, atau tetap berjalan? Bagaimana outputnya?
  * **Jawab:** String... namaPengunjung merupakan parameter varargs yang memungkinkan fungsi menerima argumen String dengan jumlah bebas, termasuk tanpa argumen. Jika daftarPengunjung() dipanggil tanpa argumen, program tetap berjalan dan namaPengunjung diperlakukan sebagai array kosong.

* **Pertanyaan 2:** Apa yang dapat disimpulkan tentang hubungan antara parameter varargs dan array?
  * **Jawab:** Parameter varargs dapat diperlakukan seperti array. Array String bisa langsung dikirim sebagai argumen ke fungsi varargs dan diproses menggunakan perulangan.

* **Pertanyaan 3:** Coba ubah deklarasi menjadi (String... namaPengunjung, int nomorMeja) dan (String... namaPengunjung, int... nomorMeja). Jelaskan hasilnya.
  * **Jawab:**
    * `(String... namaPengunjung, int nomorMeja)` error saat kompilasi. Karena parameter varargs harus berada di posisi paling akhir, tidak boleh ada parameter lain setelahnya.
    * `(String... namaPengunjung, int... nomorMeja)` error saat kompilasi. Karena Java tidak mengizinkan lebih dari satu parameter varargs dalam satu fungsi.
    * Parameter varargs harus diletakkan di posisi paling akhir dalam deklarasi parameter fungsi.
    * Dalam satu fungsi, hanya boleh terdapat satu parameter varargs.

---

### 2.5 Percobaan 5: Pembuatan Kode Program dengan Fungsi versus Tanpa Fungsi

Buat class baru, simpan file tersebut dengan nama HitungBalokNoAbsen.java.

Buatlah program untuk menghitung luas persegi panjang dan volume balok tanpa menggunakan fungsi.

Program menghitung luas persegi panjang dan volume balok jika dibuatkan fungsi terdapat tiga fungsi, yaitu hitungLuas, hitungVolume, dan fungsi main.

#### 2.5.1 Kode Program Java

```java
package week14;
import java.util.Scanner;

public class HitungBalok25 {
    static int hitungLuas(int p, int l) {
        return p * l;
    }

    static int hitungVolume(int t, int p, int l) {
        return hitungLuas(p, l) * t;
    }

    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        return 2 * (hitungLuas(p, l) + (p * t) + (l * t));
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        for (int i = 1; i <= 3; i++) {
            System.out.println("\nBalok ke-" + i);

            System.out.print("Masukkan panjang: ");
            int p = input.nextInt();

            System.out.print("Masukkan lebar: ");
            int l = input.nextInt();

            System.out.print("Masukkan tinggi: ");
            int t = input.nextInt();

            int luas = hitungLuas(p, l);
            int volume = hitungVolume(t, p, l);
            int luasPermukaan = hitungLuasPermukaanBalok(p, l, t);

            System.out.println("Luas persegi panjang: " + luas);
            System.out.println("Volume balok: " + volume);
            System.out.println("Luas permukaan balok: " + luasPermukaan);
        }
        input.close();
    }
}
```

#### 2.5.2 Hasil Running / Screenshot Output

Lakukan validasi hasil dengan memberikan contoh inputan pada program tersebut.

![Hasil Percobaan 5](week14/pict/13.png)

Tambahkan fungsi hitungLuasPermukaanBalok(int p, int l, int t) yang memanfaatkan fungsi hitungLuas.

Kemudian gunakan program tersebut untuk menghitung luas permukaan dan volume 3 balok dengan ukuran berbeda.

![Hasil Luas Permukaan Tiga Balok](week14/pict/14.png)

#### 2.5.3 Jawaban Pertanyaan / Pertanyaan Refleksi

* **Pertanyaan 1:** Jalankan program HitungBalokNoAbsen versi tanpa fungsi dan versi dengan fungsi menggunakan input panjang = 4, lebar = 3, dan tinggi = 5. Apakah outputnya sama? Uraikan urutan eksekusi pada versi dengan fungsi, mulai dari program dijalankan sampai luas persegi panjang dan volume balok tampil, termasuk saat fungsi hitungLuas dipanggil dari dalam hitungVolume.
  * **Jawab:** Output kedua versi sama. Pada versi dengan fungsi, program dimulai dari main(), nilai panjang, lebar, dan tinggi dibaca, hitungLuas(p, l) dipanggil untuk menghitung luas, lalu hitungVolume(t, p, l) dipanggil. Di dalam hitungVolume, hitungLuas(p, l) dipanggil kembali untuk menghitung luas alas, kemudian hasilnya dikalikan dengan tinggi sehingga diperoleh volume. Setelah itu hasil luas dan volume ditampilkan.

* **Pertanyaan 2:** Perhatikan program berikut. Tanpa menjalankannya, tuliskan output program tersebut, lalu jalankan untuk memeriksa jawaban Anda. Jelaskan urutan pemanggilan fungsi yang terjadi pada baris 18 sampai 21.
  * **Jawab:** Output: 8 6 4 2
  3 1
  Urutan pemanggilan fungsi:
    * `a = kali2(3)` menghasilkan 6.
    * `b = tambah(a, kali2(1))` menghasilkan 8, karena 6 + 2 = 8.
    * `cetak(b)` menampilkan 8, 6, 4, 2.
    * `cetak(tambah(b, -a) + 1)` menghasilkan nilai 3, kemudian `cetak(3)` menampilkan 3 dan 1.

* **Pertanyaan 3:** Fungsi hitungVolume dideklarasikan dengan urutan parameter (int tinggi, int a, int b) dan dipanggil dengan hitungVolume(t, p, l). Jika pemanggilan diubah menjadi hitungVolume(p, l, t), apakah hasilnya berbeda? Mengapa? Berikan satu contoh fungsi lain yang hasilnya menjadi salah jika urutan argumennya tertukar. Apakah compiler dapat mendeteksi kesalahan tersebut? Bandingkan dengan pemanggilan Menu(true, "Andi") di Percobaan 2.
  * **Jawab:** Hasilnya berbeda karena argumen dikirim sesuai urutan parameter. Jika urutannya tertukar tetapi tipe datanya sama, compiler tidak mendeteksi kesalahan tersebut. Contohnya fungsi hitungLuas(p, l) jika panjang dan lebar tertukar pada fungsi dengan rumus berbeda. Sedangkan Menu(true, "Andi") akan error karena tipe argumennya tidak sesuai dengan urutan parameter.

* **Pertanyaan 4:** Tambahkan fungsi hitungLuasPermukaanBalok(int p, int l, int t) yang memanfaatkan fungsi hitungLuas. Kemudian gunakan program tersebut untuk menghitung luas permukaan dan volume 3 balok dengan ukuran berbeda. Bandingkan jika hal yang sama dilakukan pada versi tanpa fungsi: versi mana yang kodenya lebih ringkas dan lebih mudah diperbaiki jika ada rumus yang salah? Jelaskan alasannya.
  * **Jawab:** Versi menggunakan fungsi lebih ringkas dan mudah diperbaiki karena rumus dapat digunakan kembali tanpa menulis ulang. Jika terdapat kesalahan pada rumus, cukup memperbaiki fungsi yang digunakan.

---

## 3: TUGAS MANDIRI

### 3.1 Tugas Bangun Ruang

Buatlah program bangun ruang sesuai nomor absen Anda. Pada setiap varian, minimal ada satu fungsi yang memanggil fungsi lain.

Nomor absen ganjil: buat class TabungKerucutNoAbsen dengan fungsi-fungsi berikut:

* luasLingkaran(double r) yang mengembalikan luas lingkaran
* volumeTabung(double r, double t) yang memanggil fungsi luasLingkaran
* luasPermukaanTabung(double r, double t)
* volumeKerucut(double r, double t) yang memanggil fungsi volumeTabung lalu membaginya dengan 3

Nomor absen genap: buat class KubusLimasNoAbsen dengan fungsi-fungsi berikut:

* luasPersegi(int s) yang mengembalikan luas persegi
* volumeKubus(int s)
* luasPermukaanKubus(int s) yang memanggil fungsi luasPersegi
* volumeLimasPersegi(int s, int t) yang memanggil fungsi luasPersegi dan mengembalikan nilai bertipe double (volume = luas alas × tinggi ÷ 3). Pastikan hasil pembagian tidak terpotong.

Fungsi main menampilkan menu pilihan perhitungan secara berulang, membaca input yang diperlukan, memanggil fungsi yang sesuai, dan berhenti ketika pengguna memilih 0.

### 3.2 Tugas Bank Sampah

Sebuah bank sampah mencatat berat setoran sampah (kg) dari N nasabah. Buatlah class BankSampahNoAbsen yang di dalamnya terdapat fungsi-fungsi berikut:

* Fungsi inputSetoran untuk menerima parameter n, membaca berat setoran tiap nasabah dari input pengguna, dan mengembalikan array setoran bertipe double[].
* Fungsi tampilSetoran untuk menerima parameter berupa array setoran dan menampilkan berat setoran setiap nasabah.
* Fungsi totalSetoran untuk menerima parameter berupa array setoran dan menghitung serta mengembalikan total berat setoran seluruh nasabah bertipe double.
* Fungsi hitungSaldo untuk menerima parameter berat setoran (kg) dan harga per kg serta mengembalikan saldo dalam rupiah bertipe double. Gunakan harga Rp3.000 per kg dan tampilkan saldo setiap nasabah.
* Fungsi nasabahTerbanyak untuk menerima parameter berupa array setoran dan mengembalikan indeks nasabah dengan setoran terbesar bertipe int.
* Fungsi main untuk membaca nilai N, memanggil seluruh fungsi di atas, dan menampilkan hasilnya.

### 3.3 Tugas Rekap Laundry

Pak Rudi mengelola usaha laundry. Berikut adalah rekap berat cucian (kg) untuk 4 jenis layanan selama 6 hari:

| Layanan | Harga/kg | Senin | Selasa | Rabu | Kamis | Jumat | Sabtu |
| :--- | :---: | :---: | :---: | :---: | :---: | :---: | :---: |
| Cuci Kering | Rp6.000 | 12 | 15 | 10 | 18 | 20 | 25 |
| Cuci Setrika | Rp8.000 | 20 | 18 | 22 | 15 | 30 | 35 |
| Setrika Saja | Rp5.000 | 8 | 5 | 10 | 7 | 6 | 12 |
| Express | Rp12.000 | 3 | 6 | 2 | 5 | 8 | 10 |

#### 3.3.1 Kode Program RekapLaundry25

```java
package week14;

public class RekapLaundry25 {
    static String[] namaLayanan = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
    static int[] harga = {6000, 8000, 5000, 12000};
    static String[] namaHari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};

    static void tampilData(int[][] data) {
        System.out.printf("%-15s", "Layanan");

        for (String hari : namaHari) {
            System.out.printf("%-10s", hari);
        }

        System.out.printf("%-10s\n", "Total");

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-15s", namaLayanan[i]);

            int total = 0;

            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-10d", data[i][j]);
                total += data[i][j];
            }

            System.out.printf("%-10d\n", total);
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;

        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }

        return total;
    }

    static void layananTerberat(int[][] data) {
        int indeksTerbesar = 0;

        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, indeksTerbesar)) {
                indeksTerbesar = i;
            }
        }

        System.out.println("Layanan terberat: " + namaLayanan[indeksTerbesar]
                + " (" + totalPerLayanan(data, indeksTerbesar) + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int indeksHari = 0;
        int totalTerbesar = 0;

        for (int j = 0; j < data[0].length; j++) {
            int total = 0;

            for (int i = 0; i < data.length; i++) {
                total += data[i][j];
            }

            if (total > totalTerbesar) {
                totalTerbesar = total;
                indeksHari = j;
            }
        }

        return indeksHari;
    }

    static void hitungPendapatan(int[][] data) {
        int totalPendapatan = 0;

        System.out.println("\nPendapatan:");

        for (int i = 0; i < data.length; i++) {
            int pendapatan = totalPerLayanan(data, i) * harga[i];

            System.out.println(namaLayanan[i] + ": Rp " + pendapatan);

            totalPendapatan += pendapatan;
        }

        System.out.println("Total: Rp " + totalPendapatan);
    }

    public static void main(String[] args) {
        int[][] data = {
            {12, 15, 10, 18, 20, 25},
            {20, 18, 22, 15, 30, 35},
            {8, 5, 10, 7, 6, 12},
            {3, 6, 2, 5, 8, 10}
        };

        System.out.println("===== REKAP LAUNDRY =====");
        tampilData(data);

        layananTerberat(data);

        System.out.println("Hari tersibuk: " + namaHari[hariTersibuk(data)]);

        hitungPendapatan(data);
    }
}
```

Modifikasi program tersebut sehingga jumlah layanan dan jumlah hari dibaca dari input pengguna. Untuk setiap layanan, nama layanan dan harga per kg juga dibaca dari input pengguna, sedangkan hari cukup ditampilkan sebagai Hari ke-1, Hari ke-2, dan seterusnya. Sesuaikan ukuran array dan proses perhitungan agar tetap berjalan dengan benar.

#### 3.3.2 Hasil Running / Screenshot Output

![Hasil Rekap Laundry](week14/pict/15.png)

---

## 4: KESIMPULAN

Pada Jobsheet 12, fungsi digunakan untuk membagi program menjadi bagian-bagian yang lebih terstruktur dan dapat digunakan kembali. Fungsi dapat dibuat tanpa parameter atau dengan parameter, dapat bertipe void atau mengembalikan nilai, serta dapat menggunakan varargs untuk menerima sejumlah argumen yang tidak tetap. Perbandingan antara program dengan fungsi dan tanpa fungsi menunjukkan bahwa fungsi membuat kode lebih ringkas, mudah dibaca, dan mudah diperbaiki. Penggunaan parameter harus memperhatikan jumlah, tipe data, dan urutan argumen. Pada nilai kembalian, fungsi yang bertipe selain void wajib memiliki perintah return yang mengembalikan nilai sesuai tipe datanya.
