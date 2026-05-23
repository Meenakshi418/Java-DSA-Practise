class SelectionSort {

    /*
    Selection Sort
    ----------------
    Best Time Complexity: O(n²)
    Worst Time Complexity: O(n²)

    Space Complexity: O(1)
    */

    public static void selectionSortAscending(int[] arr) {

        for(int i = 0; i < arr.length - 1; i++) {

            int smallestIndex = i;

            for(int j = i + 1; j < arr.length; j++) {

                if(arr[j] < arr[smallestIndex]) {
                    smallestIndex = j;
                }
            }

            int temp = arr[i];
            arr[i] = arr[smallestIndex];
            arr[smallestIndex] = temp;
        }
    }

    public static void selectionSortDescending(int[] arr) {

        for(int i = 0; i < arr.length - 1; i++) {

            int largestIndex = i;

            for(int j = i + 1; j < arr.length; j++) {

                if(arr[j] > arr[largestIndex]) {
                    largestIndex = j;
                }
            }

            int temp = arr[i];
            arr[i] = arr[largestIndex];
            arr[largestIndex] = temp;
        }
    }

    public static void printPasses(int[] arr) {

        for(int i = 0; i < arr.length - 1; i++) {

            int smallestIndex = i;

            for(int j = i + 1; j < arr.length; j++) {

                if(arr[j] < arr[smallestIndex]) {
                    smallestIndex = j;
                }
            }

            int temp = arr[i];
            arr[i] = arr[smallestIndex];
            arr[smallestIndex] = temp;

            System.out.print("Pass " + (i + 1) + ": ");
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

            selectionSortAscending(arr1);

            System.out.println("Ascending Order:");
            printArray(arr1);

            int[] arr2 = {34, 13, 99, 134, 23, 45, 67};

            selectionSortDescending(arr2);

            System.out.println("\nDescending Order:");
            printArray(arr2);

            int[] arr3 = {34, 13, 99, 134, 23, 45, 67};

            System.out.println("\nSelection Sort Passes:");
            printPasses(arr3);
        }
    }