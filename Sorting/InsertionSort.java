class InsertionSort {

    /*
    Insertion Sort
    ----------------
    Best Time Complexity: O(n)
    Worst Time Complexity: O(n²)

    Space Complexity: O(1)
    */

    public static void insertionSortAscending(int[] arr) {

        for(int i = 1; i < arr.length; i++) {

            int current = arr[i];
            int prev = i - 1;

            // shift larger elements to the right
            while(prev >= 0 && arr[prev] > current) {

                arr[prev + 1] = arr[prev];
                prev--;
            }

            // place current element correctly
            arr[prev + 1] = current;
        }
    }

    public static void insertionSortDescending(int[] arr) {

        for(int i = 1; i < arr.length; i++) {

            int current = arr[i];
            int prev = i - 1;

            // shift smaller elements to the right
            while(prev >= 0 && arr[prev] < current) {

                arr[prev + 1] = arr[prev];
                prev--;
            }

            // place current element correctly
            arr[prev + 1] = current;
        }
    }

    public static void printPasses(int[] arr) {

        for(int i = 1; i < arr.length; i++) {

            int current = arr[i];
            int prev = i - 1;

            while(prev >= 0 && arr[prev] > current) {

                arr[prev + 1] = arr[prev];
                prev--;
            }

            arr[prev + 1] = current;

            System.out.print("Pass " + i + ": ");
            printArray(arr);
        }
    }

    public static void printArray(int[] arr) {

        for(int num : arr) {
            System.out.print(num + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        int[] arr1 = {34, 13, 99, 134, 23, 45, 67};

        insertionSortAscending(arr1);

        System.out.println("Ascending Order:");
        printArray(arr1);

        int[] arr2 = {23, 34, 5, 678, 945, 245, 3};

        insertionSortDescending(arr2);

        System.out.println("\nDescending Order:");
        printArray(arr2);

        int[] arr3 = {34, 13, 99, 134, 23, 45, 67};

        System.out.println("\nInsertion Sort Passes:");
        printPasses(arr3);
    }
}
