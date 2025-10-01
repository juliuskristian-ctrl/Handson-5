import java.util.Arrays;

public class MethodsAdvancedPractice {

    // Static variable untuk demonstrasi
    private static int counter = 0;

    // Instance variable untuk demonstrasi
    private String instanceName;

    // Constructor
    public MethodsAdvancedPractice(String name) {
        this.instanceName = name;
        counter++;
    }

    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Methods Advanced
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk menguasai
         * method signature, overloading, pass by value/reference, static vs instance methods.
         */

        // ===== METHOD SIGNATURE DAN DECLARATION =====
        System.out.println("=== METHOD SIGNATURE DAN DECLARATION ===");

        // Latihan 1: Memahami komponen method signature
        // - Panggil method dengan signature berbeda untuk melihat perbedaannya
        // - Gunakan method overloading untuk mendemonstrasikan signature

        // Contoh pemanggilan method calculate dengan signature berbeda
        System.out.println("Latihan 1: Overloading Signature");
        int resultInt = calculate(10, 5); // Signature: (int, int)
        double resultDouble = calculate(10.5, 5.2); // Signature: (double, double)
        int resultThree = calculate(1, 2, 3); // Signature: (int, int, int)
        String resultString = calculate("Hello ", "World"); // Signature: (String, String)

        System.out.println("Int Result (10+5): " + resultInt);
        System.out.println("Double Result (10.5+5.2): " + resultDouble);
        System.out.println("Three Int Result (1+2+3): " + resultThree);
        System.out.println("String Result ('Hello '+'World'): " + resultString);


        // ===== METHOD OVERLOADING =====
        System.out.println("\n=== METHOD OVERLOADING ===");

        // Latihan 2: Implementasi dan penggunaan method overloading
        System.out.println("Latihan 2:");
        // - Panggil semua variasi method calculate yang di-overload
        System.out.println("Hitung (int, int): " + calculate(20, 10));
        System.out.println("Hitung (double, double): " + calculate(2.5, 3.5));
        System.out.println("Hitung (int, int, int): " + calculate(10, 20, 30));
        System.out.println("Hitung (String, String): " + calculate("Over", "load"));

        // - Panggil semua variasi method print yang di-overload
        print(100);
        print(5.55);
        print("Java Overloading");
        print(new int[]{1, 2, 3, 4, 5});

        // - Demonstrasikan bagaimana compiler memilih method yang tepat
        // Compiler memilih berdasarkan tipe data dan jumlah parameter yang diberikan.


        // ===== STATIC VS INSTANCE METHODS =====
        System.out.println("\n=== STATIC VS INSTANCE METHODS ===");

        // Latihan 3: Perbedaan static dan instance methods
        System.out.println("Latihan 3:");
        // - Panggil static method tanpa membuat object
        System.out.println("Counter Awal (Static): " + getCounter());
        incrementCounter(); // Dipanggil langsung dari Class

        // - Buat instance object dan panggil instance method
        MethodsAdvancedPractice obj1 = new MethodsAdvancedPractice("Instance A");
        MethodsAdvancedPractice obj2 = new MethodsAdvancedPractice("Instance B");

        System.out.println("Nama Instance 1: " + obj1.getInstanceName());
        obj2.displayInfo();

        // - Demonstrasikan akses ke static vs instance variables
        System.out.println("Counter Setelah 2 Object (Static): " + MethodsAdvancedPractice.counter); // Akses static variable dari luar

        // - Coba akses instance method dari static context (akan error)
        // getInstanceName(); // ERROR: Non-static method cannot be referenced from a static context.


        // ===== PASS BY VALUE - PRIMITIVES =====
        System.out.println("\n=== PASS BY VALUE - PRIMITIVES ===");

        // Latihan 4: Demonstrasi pass by value untuk primitive types
        int originalNumber = 10;
        System.out.println("Latihan 4: Nilai sebelum method: " + originalNumber);

        // - Panggil method modifyPrimitive dengan originalNumber
        modifyPrimitive(originalNumber);

        // - Print originalNumber sebelum dan sesudah method call
        System.out.println("Nilai setelah method: " + originalNumber);

        // - Jelaskan mengapa nilai tidak berubah
        System.out.println("Penjelasan: Primitive types (int) dikirim 'by value'. Method 'modifyPrimitive' " );
        System.out.println( "bekerja pada salinan (copy) dari 'originalNumber'.");
        System.out.println ("Perubahan pada salinan tidak memengaruhi nilai aslinya.");


        // ===== PASS BY VALUE OF REFERENCE - OBJECTS =====
        System.out.println("\n=== PASS BY VALUE OF REFERENCE - OBJECTS ===");

        // Latihan 5: Demonstrasi pass by value of reference untuk objects
        int[] originalArray = {1, 2, 3, 4, 5};

        // - Print array sebelum modification
        System.out.println("Latihan 5: Array sebelum method: " + Arrays.toString(originalArray));

        // - Panggil method modifyArray dengan originalArray
        modifyArray(originalArray);

        // - Print array setelah modification
        System.out.println("Array setelah method: " + Arrays.toString(originalArray));

        // - Jelaskan mengapa isi array berubah tetapi reference tidak
        System.out.println("Penjelasan: Array adalah object (reference type). Reference dikirim 'by value'. ");
        System.out.println("Method 'modifyArray' menggunakan reference yang sama ");
        System.out.println("untuk mengakses dan memodifikasi isi (elemen) dari array di memori. ");
        System.out.println("Reference aslinya tidak diubah.");

        // Latihan 6: Reference reassignment dalam method
        int[] anotherArray = {10, 20, 30};

        // - Print array sebelum reassignment
        System.out.println("Latihan 6: Array sebelum reassign: " + Arrays.toString(anotherArray));

        // - Panggil method reassignArray dengan anotherArray
        reassignArray(anotherArray);

        // - Print array setelah method call
        System.out.println("Array setelah reassign: " + Arrays.toString(anotherArray));

        // - Jelaskan mengapa reference asli tidak berubah
        System.out.println("Penjelasan: Walaupun reference di dalam method 'reassignArray' ");
        System.out.println("diubah (menunjuk ke array baru), perubahan ini hanya berlaku untuk variabel lokal di dalam ");
        System.out.println("method tersebut. Reference di 'main' tetap menunjuk ke array {10, 20, 30}.");


        // ===== ARRAY SEBAGAI PARAMETER DAN RETURN VALUE =====
        System.out.println("\n=== ARRAY SEBAGAI PARAMETER DAN RETURN VALUE ===");

        // Latihan 7: Method yang menerima dan mengembalikan array
        int[] numbers = {64, 34, 25, 12, 22, 11, 90};
        System.out.println("Latihan 7: Array Awal: " + Arrays.toString(numbers));

        // - Panggil method yang mengembalikan copy array yang diurutkan
        int[] sortedCopy = sortArrayCopy(numbers);
        System.out.println("Sorted Copy: " + Arrays.toString(sortedCopy));
        System.out.println("Original (tidak berubah): " + Arrays.toString(numbers));

        // - Panggil method yang mengembalikan statistik array (min, max, avg)
        double[] stats = getArrayStats(numbers);
        System.out.printf("Stats [Min, Max, Avg]: [%.0f, %.0f, %.2f]%n", stats[0], stats[1], stats[2]);

        // - Panggil method yang merge dua array
        int[] array1 = {1, 2, 3};
        int[] array2 = {4, 5, 6, 7};
        int[] mergedArray = mergeArrays(array1, array2);
        System.out.println("Merged Array: " + Arrays.toString(mergedArray));


        // ===== VARIABLE ARGUMENTS (VARARGS) =====
        System.out.println("\n=== VARIABLE ARGUMENTS (VARARGS) ===");

        // Latihan 8: Implementasi dan penggunaan varargs
        System.out.println("Latihan 8:");
        // - Panggil method sum dengan jumlah parameter berbeda-beda
        System.out.println("Sum (1, 2): " + sum(1, 2));
        System.out.println("Sum (1, 2, 3, 4, 5): " + sum(1, 2, 3, 4, 5));
        System.out.println("Sum (empty): " + sum()); // Boleh tanpa parameter

        // - Panggil method printInfo dengan berbagai kombinasi parameter
        printInfo("Nilai Ujian", 80, 90, 75);
        printInfo("Total Item", 50);


        // ===== METHOD CHAINING =====
        System.out.println("\n=== METHOD CHAINING ===");

        // Latihan 9: Implementasi method chaining
        System.out.println("Latihan 9:");
        // - Gunakan Calculator dengan method chaining untuk operasi berurutan
        double finalResult = new Calculator(10.0) // Mulai dengan 10.0
                .add(5.0)       // 10.0 + 5.0 = 15.0
                .multiply(2.0)  // 15.0 * 2.0 = 30.0
                .subtract(7.0)  // 30.0 - 7.0 = 23.0
                .getResult();
        System.out.println("Hasil Chaining (10 + 5) * 2 - 7: " + finalResult);


        // ===== RECURSIVE METHODS =====
        System.out.println("\n=== RECURSIVE METHODS ===");

        // Latihan 10: Implementasi dan penggunaan recursive methods
        System.out.println("Latihan 10:");
        // - Hitung faktorial menggunakan recursion
        System.out.println("Factorial(5): " + factorial(5)); // Output: 120

        // - Hitung fibonacci menggunakan recursion
        System.out.println("Fibonacci(8): " + fibonacci(8)); // Output: 21 (0, 1, 1, 2, 3, 5, 8, 13, 21)

        // - Implementasikan binary search recursive
        int[] sortedArray = {10, 20, 30, 40, 50, 60, 70};
        int target = 40;
        int indexFound = binarySearchRecursive(sortedArray, target, 0, sortedArray.length - 1);
        System.out.println("Binary Search Recursive (" + target + "): Index " + indexFound);


        // ===== UTILITY STATIC METHODS =====
        System.out.println("\n=== UTILITY STATIC METHODS ===");

        // Latihan 11: Membuat utility class dengan static methods
        System.out.println("Latihan 11:");
        // - Gunakan MathUtils untuk berbagai operasi matematika
        System.out.println("MathUtils.power(2, 5): " + MathUtils.power(2, 5));
        System.out.println("MathUtils.isPrime(17): " + MathUtils.isPrime(17));
        System.out.println("MathUtils.gcd(48, 18): " + MathUtils.gcd(48, 18));

        // - Gunakan StringUtils untuk manipulasi string
        System.out.println("StringUtils.reverse('ABC'): " + StringUtils.reverse("ABC"));
        System.out.println("StringUtils.isPalindrome('KATAK'): " + StringUtils.isPalindrome("KATAK"));
        System.out.println("StringUtils.countWords('Ini tiga kata'): " + StringUtils.countWords("Ini tiga kata"));

        // - Gunakan ArrayUtils untuk operasi array
        int[][] matrix = {{1, 2}, {3, 4}};
        System.out.println("ArrayUtils.printMatrix:");
        ArrayUtils.printMatrix(matrix);
        int[] dupArray = {1, 2, 2, 3, 4, 4, 5};
        System.out.println("ArrayUtils.findDuplicates: " + Arrays.toString(ArrayUtils.findDuplicates(dupArray)));
        int[] arrA = {1, 2, 3};
        int[] arrB = {1, 2, 3};
        System.out.println("ArrayUtils.areEqual: " + ArrayUtils.areEqual(arrA, arrB));


        // ===== SKENARIO APLIKASI NYATA =====
        System.out.println("\n=== SKENARIO APLIKASI NYATA ===");

        // Latihan 12: Sistem kalkulator dengan method overloading
        System.out.println("Latihan 12: Kalkulator Overloading");
        System.out.println("Add (int): " + SimpleCalculator.add(5, 7));
        System.out.println("Add (double): " + SimpleCalculator.add(5.5, 7.2));
        System.out.println("Add (String): " + SimpleCalculator.add("Harga ", "Diskon"));

        // Latihan 13: Sistem processing data dengan static utilities
        System.out.println("Latihan 13: Data Processing");
        String dataString = "Data ini perlu diproses";
        int[] dataAngka = {1, 5, 3, 7, 2};

        System.out.println("String Reversed: " + StringUtils.reverse(dataString));
        System.out.println("Angka Max: " + (int)getArrayStats(dataAngka)[1]);
    }

    // ===== METHOD OVERLOADING EXAMPLES =====

    public static int calculate(int a, int b) {
        // Penjumlahan dua integer
        return a + b;
    }

    public static double calculate(double a, double b) {
        // Penjumlahan dua double
        return a + b;
    }

    public static int calculate(int a, int b, int c) {
        // Penjumlahan tiga integer
        return a + b + c;
    }

    public static String calculate(String a, String b) {
        // Concatenation dua string
        return a + b;
    }

    // Implementasi method print yang di-overload
    public static void print(int value) {
        System.out.println("Print INT: " + value);
    }

    public static void print(double value) {
        System.out.println("Print DOUBLE: " + value);
    }

    public static void print(String value) {
        System.out.println("Print STRING: " + value);
    }

    public static void print(int[] array) {
        System.out.println("Print ARRAY: " + Arrays.toString(array));
    }

    // ===== STATIC VS INSTANCE METHODS =====

    public static int getCounter() {
        return counter;
    }

    public static void incrementCounter() {
        counter++;
        System.out.println("[Static Method] Counter di-increment menjadi: " + counter);
    }

    public String getInstanceName() {
        return this.instanceName;
    }

    public void setInstanceName(String name) {
        this.instanceName = name;
    }

    public void displayInfo() {
        // Instance method bisa mengakses instance dan static variable
        System.out.println("[Instance Method] Nama: " + this.instanceName + ", Total Objects (Static Counter): " + counter);
    }

    // ===== PASS BY VALUE DEMONSTRATIONS =====

    public static void modifyPrimitive(int number) {
        System.out.println("Inside Method: Awal number = " + number);
        number = number * 5; // Hanya mengubah copy
        System.out.println("Inside Method: number diubah menjadi = " + number);
    }

    public static void modifyArray(int[] array) {
        array[0] = 99; // Mengubah isi array yang diacu oleh reference
        array[array.length - 1] = 100;
        System.out.println("Inside Method: Array diubah menjadi " + Arrays.toString(array));
    }

    public static void reassignArray(int[] array) {
        // Reassign reference array ke object baru
        array = new int[]{50, 60, 70};
        System.out.println("Inside Method: Reference di-reassign ke " + Arrays.toString(array));
    }

    // ===== ARRAY METHODS =====

    public static int[] sortArrayCopy(int[] original) {
        int[] copy = Arrays.copyOf(original, original.length);
        Arrays.sort(copy);
        return copy;
    }

    public static double[] getArrayStats(int[] array) {
        if (array.length == 0) return new double[]{0.0, 0.0, 0.0};

        int min = array[0];
        int max = array[0];
        long sum = 0;

        for (int value : array) {
            if (value < min) min = value;
            if (value > max) max = value;
            sum += value;
        }

        double average = (double) sum / array.length;
        // Return array [min, max, average]
        return new double[]{min, max, average};
    }

    public static int[] mergeArrays(int[] array1, int[] array2) {
        int length1 = array1.length;
        int length2 = array2.length;
        int[] result = new int[length1 + length2];

        // Copy array1
        System.arraycopy(array1, 0, result, 0, length1);
        // Copy array2
        System.arraycopy(array2, 0, result, length1, length2);

        return result;
    }

    // ===== VARIABLE ARGUMENTS (VARARGS) =====

    public static int sum(int... numbers) {
        int total = 0;
        for (int n : numbers) {
            total += n;
        }
        return total;
    }

    public static void printInfo(String title, int... values) {
        System.out.print(title + ": ");
        if (values.length == 0) {
            System.out.println("Tidak ada nilai.");
        } else {
            for (int val : values) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }

    // ===== RECURSIVE METHODS =====

    public static long factorial(int n) {
        if (n < 0) throw new IllegalArgumentException("Factorial tidak didefinisikan untuk angka negatif.");
        if (n == 0) {
            return 1; // Base Case
        }
        return n * factorial(n - 1); // Recursive Step
    }

    public static int fibonacci(int n) {
        if (n <= 1) {
            return n; // Base Case: fib(0)=0, fib(1)=1
        }
        return fibonacci(n - 1) + fibonacci(n - 2); // Recursive Step
    }

    public static int binarySearchRecursive(int[] array, int target, int left, int right) {
        if (left > right) {
            return -1; // Base Case: Elemen tidak ditemukan
        }

        int mid = left + (right - left) / 2;

        if (array[mid] == target) {
            return mid; // Base Case: Elemen ditemukan
        } else if (array[mid] < target) {
            return binarySearchRecursive(array, target, mid + 1, right); // Recursive Step: Cari di kanan
        } else {
            return binarySearchRecursive(array, target, left, mid - 1); // Recursive Step: Cari di kiri
        }
    }

    // ===== UTILITY CLASSES (INNER STATIC CLASSES) =====

    public static class MathUtils {
        public static double power(double base, int exponent) {
            return Math.pow(base, exponent);
        }

        public static boolean isPrime(int number) {
            if (number <= 1) return false;
            for (int i = 2; i * i <= number; i++) {
                if (number % i == 0) return false;
            }
            return true;
        }

        public static int gcd(int a, int b) {
            while (b != 0) {
                int temp = b;
                b = a % b;
                a = temp;
            }
            return a;
        }
    }

    public static class StringUtils {
        public static String reverse(String str) {
            return new StringBuilder(str).reverse().toString();
        }

        public static boolean isPalindrome(String str) {
            String cleanStr = str.replaceAll("\\s+", "").toLowerCase();
            String reversed = new StringBuilder(cleanStr).reverse().toString();
            return cleanStr.equals(reversed);
        }

        public static int countWords(String str) {
            if (str == null || str.trim().isEmpty()) return 0;
            // Split string berdasarkan spasi atau karakter whitespace
            String[] words = str.trim().split("\\s+");
            return words.length;
        }
    }

    public static class ArrayUtils {
        public static void printMatrix(int[][] matrix) {
            for (int[] row : matrix) {
                System.out.println(Arrays.toString(row));
            }
        }

        public static int[] findDuplicates(int[] array) {
            Arrays.sort(array);
            java.util.List<Integer> duplicates = new java.util.ArrayList<>();
            for (int i = 0; i < array.length - 1; i++) {
                if (array[i] == array[i + 1]) {
                    if (duplicates.isEmpty() || duplicates.get(duplicates.size() - 1) != array[i]) {
                        duplicates.add(array[i]);
                    }
                }
            }
            // Konversi List ke int[]
            return duplicates.stream().mapToInt(i -> i).toArray();
        }

        public static boolean areEqual(int[] array1, int[] array2) {
            return Arrays.equals(array1, array2);
        }
    }

    // ===== METHOD CHAINING EXAMPLE =====

    public static class Calculator {
        private double value;

        public Calculator(double initial) {
            this.value = initial;
        }

        public Calculator add(double n) {
            this.value += n;
            return this; // Return this untuk chaining
        }

        public Calculator multiply(double n) {
            this.value *= n;
            return this; // Return this untuk chaining
        }

        public Calculator subtract(double n) {
            this.value -= n;
            return this; // Return this untuk chaining
        }

        public double getResult() {
            return value;
        }
    }

    // Latihan 12 Helper Class
    public static class SimpleCalculator {
        public static int add(int a, int b) {
            return a + b;
        }
        public static double add(double a, double b) {
            return a + b;
        }
        public static String add(String a, String b) {
            return a + b;
        }
    }
}