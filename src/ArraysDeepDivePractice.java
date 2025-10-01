import java.util.Arrays;
import java.util.Random; // Diperlukan untuk Latihan 8

public class ArraysDeepDivePractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Arrays Deep Dive
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk menguasai
         * array multidimensi, operasi lanjutan, parameter/return value, dan utility methods.
         */

        // ===== ARRAY MULTIDIMENSI DASAR =====
        System.out.println("=== ARRAY MULTIDIMENSI DASAR ===");

        // Latihan 1: Membuat dan mengisi array 2D (matriks)
        // - Buat array 2D integer dengan ukuran 3x4 (3 baris, 4 kolom)
        int [][] matrix1 = new int [3][4];

        // - Isi array dengan nilai: baris 0: [1,2,3,4], baris 1: [5,6,7,8], baris 2: [9,10,11,12]
        int [][] nilai = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12}
        };
        // - Print seluruh matriks menggunakan nested loop dengan format yang rapi
        System.out.println("Latihan 1: Matriks 3x4");
        System.out.println("Menggunakan nested for loop:");
        for (int i = 0; i <nilai.length; i++) {
            for (int j = 0; j <nilai[i].length; j++) {
                System.out.print(nilai[i][j] + "\t"); // Menggunakan \t untuk format rapi
            }
            System.out.println();
        }

        // Latihan 2: Array 2D dengan inisialisasi langsung
        // - Buat array 2D string yang merepresentasikan papan catur 3x3 dengan nilai awal "."
        String[][] papanCatur = {
                {".", ".", "."},
                {".", ".", "."},
                {".", ".", "."}
        };
        // - Tempatkan "X" di posisi [0][0], [1][1], dan [2][2] (diagonal)
        papanCatur[0][0] = "X";
        papanCatur[1][1] = "X";
        papanCatur[2][2] = "X";
        // - Tempatkan "O" di posisi [0][2], [1][0], dan [2][1]
        papanCatur[0][2] = "O";
        papanCatur[1][0] = "O";
        papanCatur[2][1] = "O";

        // - Print papan dengan format grid yang rapi
        System.out.println("\nLatihan 2: Papan Tic-Tac-Toe");
        // Mengubah baris ini agar tidak mencetak referensi array:
        // System.out.println("Papan Catur: " + papanCatur);
        for (int i = 0; i < papanCatur.length; i++) {
            for (int j = 0; j < papanCatur[i].length; j++) {
                System.out.print(papanCatur[i][j]);

                if (j < papanCatur[i].length - 1) {
                    System.out.print(" | ");
                }
            }
            System.out.println();

            if (i < papanCatur.length - 1) {
                System.out.println("---------");
            }
        }

        // ===== ARRAY JAGGED (IRREGULAR) =====
        System.out.println("\n=== ARRAY JAGGED (IRREGULAR) ==="); // Perbaikan \n

        // Latihan 3: Array dengan panjang baris yang berbeda
        // - Buat array 2D integer dengan 4 baris: baris 0 panjang 2, baris 1 panjang 4, baris 2 panjang 3, baris 3 panjang 5
        int[][] Array2D = new int[4][];
        Array2D[0] = new int[2];
        Array2D[1] = new int[4];
        Array2D[2] = new int[3];
        Array2D[3] = new int[5];
        // - Isi setiap baris dengan angka berurutan dimulai dari 1
        int counter = 1;
        for (int i = 0; i < Array2D.length; i++) {
            // Loop Dalam: Iterasi melalui setiap kolom (j) dalam baris tertentu
            for (int j = 0; j < Array2D[i].length; j++) {
                Array2D[i][j] = counter++;
            }
        }
        // - Print array jagged dengan menampilkan panjang setiap baris
        System.out.println("Latihan 3: Array Jagged");
        for (int i = 0; i < Array2D.length; i++) {
            System.out.print("Baris " + i + " (panjang " + Array2D[i].length + "): ");

            for (int j = 0; j < Array2D[i].length; j++) {
                System.out.print(Array2D[i][j] + " ");
            }
            System.out.println();
        }


        // ===== OPERASI LANJUTAN PADA ARRAY =====
        System.out.println("\n=== OPERASI LANJUTAN PADA ARRAY ==="); // Perbaikan \n

        // Latihan 4: Operasi matematika pada array 2D
        // - Buat dua matriks 2x3 dengan nilai bebas
        int[][] matrixA = {
                {1, 5, 2},
                {4, 0, 3}
        };
        int[][] matrixB = {
                {6, 2, 8},
                {1, 7, 9}
        };

        System.out.println("Latihan 4: Operasi Matriks");
        System.out.println("Matriks A:");
        displayMatrix(matrixA);
        System.out.println("Matriks B:");
        displayMatrix(matrixB);
        // - Implementasikan penjumlahan matriks (buat method addMatrices)
        int[][] sumMatrix = addMatrices(matrixA, matrixB);
        System.out.println("Hasil Penjumlahan (A + B):");
        displayMatrix(sumMatrix);

        // - Implementasikan perkalian setiap elemen dengan scalar 2 (buat method multiplyByScalar)
        int scalar = 2;
        int[][] multipliedMatrix = multiplyByScalar(matrixA, scalar);
        System.out.println("Hasil Perkalian Matriks A dengan Skalar " + scalar + ":");
        displayMatrix(multipliedMatrix);
        // - Print hasil operasi

        // ===== ARRAY SEBAGAI PARAMETER DAN RETURN VALUE =====
        System.out.println("\n=== ARRAY SEBAGAI PARAMETER DAN RETURN VALUE ==="); // Perbaikan \n

        // Latihan 5: Method yang menerima dan mengembalikan array
        int[] numbers = {64, 34, 25, 12, 22, 11, 90};
        System.out.println("Latihan 5:");
        System.out.println("Array Awal: " + Arrays.toString(numbers));

        // Membuat copy sebelum di-sort/reverse agar array asli tidak berubah, karena array dikirim by reference
        int[] numbersForSort = Arrays.copyOf(numbers, numbers.length);
        int[] numbersForReverse = Arrays.copyOf(numbers, numbers.length);

        // - Panggil method sortArray untuk mengurutkan array
        int[] sortedArray = sortArray(numbersForSort);
        System.out.println("Array Diurutkan: " + Arrays.toString(sortedArray));

        // - Panggil method reverseArray untuk membalik array
        int[] reversedArray = reverseArray(numbersForReverse);
        System.out.println("Array Dibalik: " + Arrays.toString(reversedArray));

        // - Panggil method findMinMax untuk mencari nilai minimum dan maksimum
        int[] minMax = findMinMax(numbers);
        System.out.println("Min dan Max: " + Arrays.toString(minMax) + " (Min: " + minMax[0] + ", Max: " + minMax[1] + ")");

        // ===== UTILITY METHODS JAVA.UTIL.ARRAYS =====
        System.out.println("\n=== UTILITY METHODS JAVA.UTIL.ARRAYS ==="); // Perbaikan \n

        // Latihan 6: Eksplorasi utility methods Arrays
        int[] data = {5, 2, 8, 1, 9, 3};
        System.out.println("Latihan 6:");

        // - Gunakan Arrays.toString() untuk print array
        System.out.println("1. toString() Awal: " + Arrays.toString(data));

        // - Gunakan Arrays.sort() untuk mengurutkan array
        Arrays.sort(data);
        System.out.println("2. sort(): " + Arrays.toString(data));

        // - Gunakan Arrays.binarySearch() untuk mencari elemen (array harus sudah diurutkan)
        int index = Arrays.binarySearch(data, 8);
        System.out.println("3. binarySearch(8): Index " + index);
        index = Arrays.binarySearch(data, 10);
        System.out.println("4. binarySearch(10): Index " + index + " (Tidak ditemukan)");

        // - Gunakan Arrays.fill() untuk mengisi array dengan nilai tertentu
        int[] filledArray = new int[5];
        Arrays.fill(filledArray, 100);
        System.out.println("5. fill(100): " + Arrays.toString(filledArray));

        // - Gunakan Arrays.equals() untuk membandingkan dua array
        int[] data2 = {1, 2, 3, 5, 8, 9};
        boolean sama = Arrays.equals(data, data2);
        System.out.println("6. equals(data, data2): " + sama);

        // - Gunakan Arrays.copyOf() untuk membuat copy array dengan ukuran berbeda
        int[] smallerCopy = Arrays.copyOf(data, 4);
        System.out.println("7. copyOf(panjang 4): " + Arrays.toString(smallerCopy));

        // ===== ARRAY 3D DAN KOMPLEKS =====
        System.out.println("\n=== ARRAY 3D DAN KOMPLEKS ==="); // Perbaikan \n

        // Latihan 7: Array 3 dimensi
        // - Buat array 3D integer ukuran 2x3x4 (seperti 2 buah matriks 3x4)
        int[][][] array3D = new int[2][3][4];

        // - Isi dengan nilai berurutan dari 1
        counter = 1;
        for (int i = 0; i < array3D.length; i++) { // Plane
            for (int j = 0; j < array3D[i].length; j++) { // Baris
                for (int k = 0; k < array3D[i][j].length; k++) { // Kolom
                    array3D[i][j][k] = counter++;
                }
            }
        }

        // - Print menggunakan triple nested loop dengan format yang jelas
        System.out.println("Latihan 7: Array 3D (2x3x4)");
        for (int i = 0; i < array3D.length; i++) {
            System.out.println("--- Plane " + i + " ---");
            for (int j = 0; j < array3D[i].length; j++) {
                for (int k = 0; k < array3D[i][j].length; k++) {
                    System.out.printf("%4d", array3D[i][j][k]);
                }
                System.out.println();
            }
        }

        // ===== SKENARIO APLIKASI NYATA =====
        System.out.println("\n=== SKENARIO APLIKASI NYATA ==="); // Perbaikan \n

        // Latihan 8: Sistem nilai mahasiswa
        // - Buat array 2D untuk menyimpan nilai 5 mahasiswa, 4 mata kuliah
        String[] namaMahasiswa = {"Alice", "Bob", "Charlie", "Diana", "Eva"};
        String[] mataKuliah = {"Math", "Physics", "Chemistry", "Biology"};
        int numStudents = namaMahasiswa.length;
        int numCourses = mataKuliah.length;
        int[][] studentGrades = new int[numStudents][numCourses];

        // - Isi dengan nilai random antara 60-100
        fillRandomGrades(studentGrades, 60, 100);

        System.out.println("Latihan 8: Sistem Nilai Mahasiswa");

        // Print Header Tabel
        System.out.printf("%-10s", "Mahasiswa");
        for (String course : mataKuliah) {
            System.out.printf("%-10s", course);
        }
        System.out.printf("%-10s", "Rata-rata");
        System.out.println();
        System.out.println("------------------------------------------------------------------");

        // Inisialisasi variabel untuk pencarian nilai tertinggi
        int maxOverallGrade = -1;
        String topStudent = "";

        for (int i = 0; i < numStudents; i++) {
            int[] currentGrades = studentGrades[i];

            System.out.printf("%-10s", namaMahasiswa[i]);

            // Print nilai dan hitung nilai tertinggi
            for (int j = 0; j < numCourses; j++) {
                System.out.printf("%-10d", currentGrades[j]);
                if (currentGrades[j] > maxOverallGrade) {
                    maxOverallGrade = currentGrades[j];
                    topStudent = namaMahasiswa[i] + " (" + mataKuliah[j] + ": " + maxOverallGrade + ")";
                }
            }

            // - Hitung rata-rata per mahasiswa
            double avg = calculateAverage(currentGrades);
            System.out.printf("%-10.2f", avg);
            System.out.println();
        }
        System.out.println("------------------------------------------------------------------");

        // - Hitung rata-rata per mata kuliah
        System.out.printf("%-10s", "Rata-rata MK");
        for (int j = 0; j < numCourses; j++) {
            int[] courseValues = new int[numStudents];
            for (int i = 0; i < numStudents; i++) {
                courseValues[i] = studentGrades[i][j];
            }
            double avg = calculateAverage(courseValues);
            System.out.printf("%-10.2f", avg);
        }
        System.out.println("\nNilai Tertinggi Individu: " + topStudent);

        // Latihan 9: Game Tic-Tac-Toe sederhana
        System.out.println("\nLatihan 9: Game Tic-Tac-Toe Sederhana");
        // - Buat array 2D char 3x3 untuk papan permainan
        char[][] tictactoeBoard = {
                {' ', ' ', ' '},
                {' ', ' ', ' '},
                {' ', ' ', ' '}
        };

        // - Simulasikan beberapa langkah permainan
        tictactoeBoard[0][0] = 'X';
        tictactoeBoard[1][1] = 'O';
        tictactoeBoard[0][1] = 'X';
        tictactoeBoard[2][2] = 'O';
        tictactoeBoard[0][2] = 'X'; // X menang di baris 0

        // - Implementasikan method untuk menampilkan papan
        System.out.println("Papan Awal Permainan:");
        displayTicTacToeBoard(tictactoeBoard);

        // - Implementasikan method untuk mengecek apakah ada pemenang
        char winner = checkTicTacToeWinner(tictactoeBoard);
        if (winner != ' ') {
            System.out.println("Pemenang: " + winner);
        } else {
            System.out.println("Belum ada pemenang atau seri.");
        }
    }

    // ===== IMPLEMENTASI METHODS =====

    // Method untuk penjumlahan matriks
    public static int[][] addMatrices(int[][] matrix1, int[][] matrix2) {
        int rows = matrix1.length;
        int cols = matrix1[0].length;
        int[][] resultMatrix = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                resultMatrix[i][j] = matrix1[i][j] + matrix2[i][j];
            }
        }
        return resultMatrix;
    }

    // Method untuk perkalian scalar
    public static int[][] multiplyByScalar(int[][] matrix, int scalar) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[][] resultMatrix = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                resultMatrix[i][j] = matrix[i][j] * scalar;
            }
        }
        return resultMatrix;
    }

    // Method untuk sorting array
    public static int[] sortArray(int[] arr) {
        // Implementasi sorting menggunakan Arrays.sort sesuai materi
        Arrays.sort(arr);
        return arr;
    }

    // Method untuk reverse array
    public static int[] reverseArray(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n / 2; i++) {
            int temp = arr[i];
            arr[i] = arr[n - 1 - i];
            arr[n - 1 - i] = temp;
        }
        return arr;
    }

    // Method untuk find min dan max
    public static int[] findMinMax(int[] arr) {
        if (arr.length == 0) {
            return new int[]{0, 0};
        }

        int min = arr[0];
        int max = arr[0];

        for (int nilai : arr) { // Menggunakan enhanced for loop
            if (nilai < min) {
                min = nilai;
            }
            if (nilai > max) {
                max = nilai;
            }
        }
        // Return array dengan format [min, max]
        return new int[]{min, max};
    }

    // Method untuk display array 2D
    public static void displayMatrix(int[][] matrix) {
        for (int[] baris : matrix) { // Menggunakan enhanced for loop
            for (int nilai : baris) {
                System.out.printf("%4d", nilai);
            }
            System.out.println();
        }
    }

    // Method untuk mengisi array 2D dengan nilai random
    public static void fillRandomGrades(int[][] grades, int min, int max) {
        Random random = new Random();
        for (int i = 0; i < grades.length; i++) {
            for (int j = 0; j < grades[i].length; j++) {
                // nextInt(bound) menghasilkan [0, bound-1].
                // (max - min + 1) adalah bound, sehingga rentangnya [0, max-min]
                // + min untuk menggeser rentang ke [min, max]
                grades[i][j] = random.nextInt(max - min + 1) + min;
            }
        }
    }

    // Method untuk menghitung rata-rata array
    public static double calculateAverage(int[] values) {
        if (values.length == 0) {
            return 0.0;
        }

        double total = 0;
        for (int nilai : values) { // Menggunakan enhanced for loop
            total += nilai;
        }
        return total / values.length;
    }

    // Method tambahan untuk Latihan 9: Menampilkan Papan TicTacToe
    public static void displayTicTacToeBoard(char[][] board) {
        for (int i = 0; i < 3; i++) {
            System.out.println(" " + board[i][0] + " | " + board[i][1] + " | " + board[i][2]);
            if (i < 2) {
                System.out.println("---|---|---");
            }
        }
    }

    // Method tambahan untuk Latihan 9: Mengecek Pemenang
    public static char checkTicTacToeWinner(char[][] board) {
        // Cek Baris
        for (int i = 0; i < 3; i++) {
            if (board[i][0] != ' ' && board[i][0] == board[i][1] && board[i][1] == board[i][2]) {
                return board[i][0];
            }
        }

        // Cek Kolom
        for (int j = 0; j < 3; j++) {
            if (board[0][j] != ' ' && board[0][j] == board[1][j] && board[1][j] == board[2][j]) {
                return board[0][j];
            }
        }

        // Cek Diagonal
        if (board[0][0] != ' ' && board[0][0] == board[1][1] && board[1][1] == board[2][2]) {
            return board[0][0];
        }
        if (board[0][2] != ' ' && board[0][2] == board[1][1] && board[1][1] == board[2][0]) {
            return board[0][2];
        }

        return ' '; // Tidak ada pemenang
    }
}