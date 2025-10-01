import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Arrays;
import java.util.Random;

public class CollectionsPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Collections
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk menguasai
         * ArrayList, generics, operasi CRUD, dan iterasi collections.
         */

        // ===== PERBEDAAN ARRAY VS ARRAYLIST =====
        System.out.println("=== PERBEDAAN ARRAY VS ARRAYLIST ===");

        // Latihan 1: Demonstrasi keterbatasan array vs keunggulan ArrayList
        // - Buat array integer dengan ukuran tetap 3
        int[] fixedArray = new int[3];

        // - Buat ArrayList<Integer> kosong
        ArrayList<Integer> dynamicList = new ArrayList<>();

        // - Coba tambahkan 5 elemen ke array (akan error/terbatas)
        // Keterbatasan Array: Tidak bisa menambah lebih dari 3 elemen
        for (int i = 0; i < 3; i++) {
            fixedArray[i] = (i + 1) * 10;
        }
        // fixedArray[3] = 40; // ERROR: ArrayIndexOutOfBoundsException

        // - Tambahkan 5 elemen ke ArrayList (dinamis)
        dynamicList.add(10);
        dynamicList.add(20);
        dynamicList.add(30);
        dynamicList.add(40);
        dynamicList.add(50);

        // - Print ukuran keduanya dan jelaskan perbedaannya dalam komentar
        System.out.println("Latihan 1:");
        System.out.println("Ukuran Array Tetap (fixedArray): " + fixedArray.length);
        System.out.println("Ukuran ArrayList Dinamis (dynamicList): " + dynamicList.size());
        /*
         * Perbedaan: Array memiliki ukuran tetap (fixed size) yang ditentukan saat
         * inisialisasi, sementara ArrayList memiliki ukuran dinamis (resizable)
         * yang bisa bertambah/berkurang seiring penambahan/pengurangan elemen.
         */


        // ===== GENERICS DASAR =====
        System.out.println("\n=== GENERICS DASAR ==="); // Perbaikan \n

        // Latihan 2: Memahami generics dan type safety
        System.out.println("Latihan 2:");
        // - Buat ArrayList tanpa generics (raw type) dan tambahkan berbagai tipe data
        ArrayList rawList = new ArrayList();
        rawList.add("String 1");
        rawList.add(123);
        rawList.add(true);
        System.out.println("Raw List: " + rawList); // Perlu casting dan rawan Runtime Error

        // - Buat ArrayList<String> dengan generics dan tambahkan hanya String
        ArrayList<String> stringList = new ArrayList<>();
        stringList.add("Apel");
        stringList.add("Mangga");
        // stringList.add(123); // Compile Error: Type-safe, hanya boleh String
        System.out.println("String List: " + stringList);

        // - Buat ArrayList<Double> untuk menyimpan nilai desimal
        ArrayList<Double> doubleList = new ArrayList<>();
        doubleList.add(3.14);
        doubleList.add(2.71);
        System.out.println("Double List: " + doubleList);

        // - Demonstrasikan type safety dengan mencoba menambahkan tipe yang salah
        // Sudah didemonstrasikan di atas (commented out stringList.add(123);)


        // ===== OPERASI CRUD PADA ARRAYLIST =====
        System.out.println("\n=== OPERASI CRUD PADA ARRAYLIST ==="); // Perbaikan \n

        // Latihan 3: Create - Menambah data
        ArrayList<String> daftarMahasiswa = new ArrayList<>();

        // - Tambahkan 5 nama mahasiswa menggunakan add()
        daftarMahasiswa.add("Alice");
        daftarMahasiswa.add("Bob");
        daftarMahasiswa.add("Charlie");
        daftarMahasiswa.add("Diana");
        daftarMahasiswa.add("Eva");

        // - Tambahkan mahasiswa di posisi tertentu menggunakan add(index, element)
        daftarMahasiswa.add(2, "Frank"); // Ditambahkan di index 2 (setelah Bob, sebelum Charlie)

        // - Print daftar mahasiswa
        System.out.println("Latihan 3: Create");
        printArrayList(daftarMahasiswa, "Daftar Mahasiswa");

        // Latihan 4: Read - Membaca data
        System.out.println("Latihan 4: Read");
        // - Baca mahasiswa pertama menggunakan get(0)
        String mhsPertama = daftarMahasiswa.get(0);
        System.out.println("Mahasiswa Pertama: " + mhsPertama);

        // - Baca mahasiswa terakhir
        String mhsTerakhir = daftarMahasiswa.get(daftarMahasiswa.size() - 1);
        System.out.println("Mahasiswa Terakhir: " + mhsTerakhir);

        // - Cek apakah ada mahasiswa dengan nama tertentu menggunakan contains()
        boolean adaBob = daftarMahasiswa.contains("Bob");
        System.out.println("Ada 'Bob'?: " + adaBob);

        // - Temukan index mahasiswa tertentu menggunakan indexOf()
        int indexDiana = daftarMahasiswa.indexOf("Diana");
        System.out.println("Index 'Diana': " + indexDiana);

        // - Print ukuran ArrayList menggunakan size()
        System.out.println("Ukuran List: " + daftarMahasiswa.size());

        // Latihan 5: Update - Mengubah data
        System.out.println("Latihan 5: Update");
        // - Ubah nama mahasiswa di index tertentu menggunakan set()
        int indexToUpdate = 2; // Ganti Frank menjadi Grace
        String oldName = daftarMahasiswa.set(indexToUpdate, "Grace");
        System.out.println("Mengubah index " + indexToUpdate + " dari '" + oldName + "' menjadi 'Grace'");

        // - Print daftar setelah update
        printArrayList(daftarMahasiswa, "Daftar Setelah Update");

        // Latihan 6: Delete - Menghapus data
        System.out.println("Latihan 6: Delete");
        // - Hapus mahasiswa berdasarkan index menggunakan remove(index)
        String removedByIndex = daftarMahasiswa.remove(0); // Hapus Alice
        System.out.println("Dihapus berdasarkan index 0: " + removedByIndex);

        // - Hapus mahasiswa berdasarkan nama menggunakan remove(object)
        boolean removedByObject = daftarMahasiswa.remove("Eva");
        System.out.println("Hapus 'Eva' berhasil?: " + removedByObject);
        printArrayList(daftarMahasiswa, "Daftar Setelah Delete");


        // - Cek apakah ArrayList kosong menggunakan isEmpty()
        boolean isNowEmpty = daftarMahasiswa.isEmpty();
        System.out.println("List kosong?: " + isNowEmpty);

        // - Hapus semua mahasiswa menggunakan clear()
        daftarMahasiswa.clear();
        System.out.println("Setelah clear(): Ukuran list: " + daftarMahasiswa.size());

        isNowEmpty = daftarMahasiswa.isEmpty();
        System.out.println("List kosong setelah clear()?: " + isNowEmpty);


        // ===== ITERASI ARRAYLIST =====
        System.out.println("\n=== ITERASI ARRAYLIST ==="); // Perbaikan \n

        // Latihan 7: Berbagai cara iterasi
        ArrayList<Integer> angka = new ArrayList<>();
        // Isi dengan angka 10, 20, 30, 40, 50
        angka.add(10);
        angka.add(20);
        angka.add(30);
        angka.add(40);
        angka.add(50);

        System.out.println("Latihan 7: Angka: " + angka);

        // - Iterasi menggunakan traditional for loop
        System.out.print("1. Traditional For Loop: ");
        for (int i = 0; i < angka.size(); i++) {
            System.out.print(angka.get(i) + " ");
        }
        System.out.println();

        // - Iterasi menggunakan enhanced for loop (for-each)
        System.out.print("2. Enhanced For Loop (for-each): ");
        for (Integer n : angka) {
            System.out.print(n + " ");
        }
        System.out.println();

        // - Iterasi menggunakan while loop
        System.out.print("3. While Loop: ");
        int i = 0;
        while (i < angka.size()) {
            System.out.print(angka.get(i) + " ");
            i++;
        }
        System.out.println();

        // - Iterasi menggunakan Iterator
        System.out.print("4. Iterator: ");
        Iterator<Integer> it = angka.iterator();
        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();


        // ===== ARRAYLIST DENGAN TIPE DATA KOMPLEKS =====
        System.out.println("\n=== ARRAYLIST DENGAN TIPE DATA KOMPLEKS ==="); // Perbaikan \n

        // Latihan 8: ArrayList of Arrays (simulasi objects)
        // - Buat ArrayList<String[]> untuk menyimpan data mahasiswa (nama, nim, jurusan)
        ArrayList<String[]> dataMahasiswa = new ArrayList<>();

        // - Tambahkan 3 data mahasiswa
        dataMahasiswa.add(new String[]{"Mawar", "2021001", "Informatika"});
        dataMahasiswa.add(new String[]{"Melati", "2021002", "Sistem Informasi"});
        dataMahasiswa.add(new String[]{"Anggrek", "2021003", "Teknik Komputer"});

        // - Print semua data dengan format tabel
        System.out.println("Latihan 8: Data Mahasiswa (ArrayList<String[]>)");
        System.out.printf("%-10s | %-10s | %-20s%n", "NAMA", "NIM", "JURUSAN");
        System.out.println("-----------|------------|---------------------");
        for (String[] data : dataMahasiswa) {
            System.out.printf("%-10s | %-10s | %-20s%n", data[0], data[1], data[2]);
        }


        // ===== UTILITY METHODS COLLECTIONS =====
        System.out.println("\n=== UTILITY METHODS COLLECTIONS ==="); // Perbaikan \n

        // Latihan 9: Eksplorasi Collections utility
        ArrayList<Integer> numbers = new ArrayList<>();
        // Isi dengan angka: 64, 34, 25, 12, 22, 11, 90
        numbers.add(64); numbers.add(34); numbers.add(25); numbers.add(12);
        numbers.add(22); numbers.add(11); numbers.add(90); numbers.add(34);

        System.out.println("Latihan 9: Awal: " + numbers);

        // - Gunakan Collections.sort() untuk mengurutkan
        Collections.sort(numbers);
        System.out.println("1. Sort: " + numbers);

        // - Gunakan Collections.reverse() untuk membalik urutan
        Collections.reverse(numbers);
        System.out.println("2. Reverse: " + numbers);

        // - Gunakan Collections.shuffle() untuk mengacak
        Collections.shuffle(numbers);
        System.out.println("3. Shuffle: " + numbers);

        // - Gunakan Collections.max() dan Collections.min()
        Integer maxVal = Collections.max(numbers);
        Integer minVal = Collections.min(numbers);
        System.out.println("4. Max: " + maxVal + ", Min: " + minVal);

        // - Gunakan Collections.frequency() untuk menghitung kemunculan elemen
        int freq34 = Collections.frequency(numbers, 34);
        System.out.println("5. Frequency(34): " + freq34);


        // ===== SEARCHING DAN SORTING =====
        System.out.println("\n=== SEARCHING DAN SORTING ==="); // Perbaikan \n

        // Latihan 10: Implementasi search dan sort
        ArrayList<String> buah = new ArrayList<>();
        // Isi dengan: "Apel", "Jeruk", "Mangga", "Pisang", "Anggur"
        buah.add("Apel"); buah.add("Jeruk"); buah.add("Mangga");
        buah.add("Pisang"); buah.add("Anggur");
        System.out.println("Latihan 10: Buah Awal: " + buah);

        // - Sort secara alfabetis
        Collections.sort(buah);
        System.out.println("1. Sort Alfabetis: " + buah);

        // - Implementasikan binary search pada list yang sudah diurutkan
        String targetBuah = "Mangga";
        int binaryIndex = Collections.binarySearch(buah, targetBuah);
        System.out.println("2. Binary Search ('" + targetBuah + "'): Index " + binaryIndex);

        // - Implementasikan linear search untuk list yang tidak diurutkan (gunakan list awal sebelum di-sort)
        ArrayList<String> buahUnsorted = new ArrayList<>();
        buahUnsorted.add("Apel"); buahUnsorted.add("Jeruk"); buahUnsorted.add("Mangga");
        buahUnsorted.add("Pisang"); buahUnsorted.add("Anggur");
        int linearIndex = linearSearch(buahUnsorted, "Pisang");
        System.out.println("3. Linear Search ('Pisang'): Index " + linearIndex);


        // ===== ARRAYLIST 2D =====
        System.out.println("\n=== ARRAYLIST 2D ==="); // Perbaikan \n

        // Latihan 11: ArrayList of ArrayList (2D dynamic array)
        // - Buat ArrayList<ArrayList<Integer>> untuk merepresentasikan matriks dinamis
        ArrayList<ArrayList<Integer>> matrix2D = new ArrayList<>();

        // - Buat 3 baris dengan panjang yang berbeda-beda
        ArrayList<Integer> row0 = new ArrayList<>(Arrays.asList(1, 2));
        ArrayList<Integer> row1 = new ArrayList<>(Arrays.asList(3, 4, 5, 6));
        ArrayList<Integer> row2 = new ArrayList<>(Arrays.asList(7, 8, 9));

        matrix2D.add(row0);
        matrix2D.add(row1);
        matrix2D.add(row2);

        // - Isi dengan nilai dan print dalam format matriks
        System.out.println("Latihan 11: Matriks 2D Dinamis (Jagged)");
        printMatrix2D(matrix2D);

        // ===== SKENARIO APLIKASI NYATA =====
        System.out.println("\n=== SKENARIO APLIKASI NYATA ==="); // Perbaikan \n

        // Latihan 12: Sistem manajemen perpustakaan sederhana
        ArrayList<String[]> daftarBuku = new ArrayList<>();
        // Format: [judul, pengarang, tahun, status] // status: "tersedia" atau "dipinjam"

        // - Tambahkan 5 buku
        daftarBuku.add(new String[]{"Java Fundamentals", "Smith", "2020", "tersedia"});
        daftarBuku.add(new String[]{"Data Structures", "Jones", "2018", "tersedia"});
        daftarBuku.add(new String[]{"Operating Systems", "Brown", "2019", "tersedia"});
        daftarBuku.add(new String[]{"Computer Networks", "White", "2021", "tersedia"});
        daftarBuku.add(new String[]{"Algorithms", "Black", "2017", "tersedia"});

        System.out.println("Latihan 12: Sistem Perpustakaan");

        // - Implementasikan fungsi pinjam buku (ubah status)
        pinjamBuku(daftarBuku, "Data Structures");
        pinjamBuku(daftarBuku, "Computer Networks");
        System.out.println("Status setelah pinjam 'Data Structures' & 'Computer Networks'.");

        // - Implementasikan pencarian buku berdasarkan judul
        String targetBuku = "Algorithms";
        String[] bukuDitemukan = cariBuku(daftarBuku, targetBuku);
        if (bukuDitemukan != null) {
            System.out.println("Cari Buku: '" + targetBuku + "' ditemukan. Status: " + bukuDitemukan[3]);
        }

        // - Implementasikan fungsi kembalikan buku
        kembalikanBuku(daftarBuku, "Data Structures");
        System.out.println("Status setelah kembalikan 'Data Structures'.");

        // - Print daftar buku yang tersedia
        System.out.println("Daftar Buku yang Tersedia:");
        for (String[] buku : daftarBuku) {
            if (buku[3].equals("tersedia")) {
                System.out.println(" - " + buku[0] + " oleh " + buku[1]);
            }
        }

        // Latihan 13: Sistem nilai mahasiswa dinamis
        System.out.println("\nLatihan 13: Sistem Nilai Mahasiswa Dinamis");
        ArrayList<ArrayList<Integer>> nilaiMahasiswa = new ArrayList<>(); // List of [Nilai1, Nilai2, Nilai3...]
        ArrayList<String> namaMhs = new ArrayList<>();

        namaMhs.add("Karin"); nilaiMahasiswa.add(new ArrayList<>(Arrays.asList(80, 90, 75)));
        namaMhs.add("Lia"); nilaiMahasiswa.add(new ArrayList<>(Arrays.asList(95, 85)));

        System.out.println("Rata-rata Nilai:");
        for(int m = 0; m < namaMhs.size(); m++) {
            double avg = hitungRataRata(nilaiMahasiswa.get(m));
            System.out.printf(" - %s: %.2f%n", namaMhs.get(m), avg);
        }

        // ===== PERFORMANCE COMPARISON =====
        System.out.println("\n=== PERFORMANCE COMPARISON ==="); // Perbaikan \n

        // Latihan 14: Bandingkan performa Array vs ArrayList
        int N = 100000;
        long startTime;
        long endTime;
        Random rand = new Random();

        // Array - Akses Random
        int[] perfArray = new int[N];
        for (int k = 0; k < N; k++) perfArray[k] = rand.nextInt(N);
        startTime = System.nanoTime();
        int val = perfArray[N / 2];
        endTime = System.nanoTime();
        System.out.println("Latihan 14:");
        System.out.println("Waktu Akses Random Array: " + (endTime - startTime) + " ns (O(1))");

        // ArrayList - Akses Random
        ArrayList<Integer> perfList = new ArrayList<>(N);
        for (int k = 0; k < N; k++) perfList.add(rand.nextInt(N));
        startTime = System.nanoTime();
        int valList = perfList.get(N / 2);
        endTime = System.nanoTime();
        System.out.println("Waktu Akses Random ArrayList: " + (endTime - startTime) + " ns (O(1))");

        // ArrayList - Insert di tengah (Worst Case)
        startTime = System.nanoTime();
        perfList.add(N / 2, 999);
        endTime = System.nanoTime();
        System.out.println("Waktu Insert di Tengah ArrayList: " + (endTime - startTime) + " ns (O(n))");
        // Array - Insert di tengah akan melibatkan pembuatan array baru dan copy data (tidak diimplementasikan di sini, tapi secara konseptual juga O(n))

    }

    // ===== HELPER METHODS =====

    public static void printArrayList(ArrayList<?> list, String title) {
        System.out.println(title + " (size " + list.size() + "): " + list);
    }

    public static int linearSearch(ArrayList<String> list, String target) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).equals(target)) {
                return i;
            }
        }
        return -1;
    }

    public static void printMatrix2D(ArrayList<ArrayList<Integer>> matrix) {
        for (ArrayList<Integer> row : matrix) {
            for (Integer value : row) {
                System.out.printf("%4d", value);
            }
            System.out.println(" (panjang: " + row.size() + ")");
        }
    }

    public static boolean pinjamBuku(ArrayList<String[]> daftarBuku, String judul) {
        for (String[] buku : daftarBuku) {
            if (buku[0].equalsIgnoreCase(judul) && buku[3].equals("tersedia")) {
                buku[3] = "dipinjam";
                return true;
            }
        }
        return false;
    }

    public static boolean kembalikanBuku(ArrayList<String[]> daftarBuku, String judul) {
        for (String[] buku : daftarBuku) {
            if (buku[0].equalsIgnoreCase(judul) && buku[3].equals("dipinjam")) {
                buku[3] = "tersedia";
                return true;
            }
        }
        return false;
    }

    public static String[] cariBuku(ArrayList<String[]> daftarBuku, String judul) {
        for (String[] buku : daftarBuku) {
            if (buku[0].equalsIgnoreCase(judul)) {
                return buku;
            }
        }
        return null;
    }

    public static double hitungRataRata(ArrayList<Integer> values) {
        if (values.isEmpty()) {
            return 0.0;
        }
        int sum = 0;
        for (Integer value : values) {
            sum += value;
        }
        return (double) sum / values.size();
    }
}