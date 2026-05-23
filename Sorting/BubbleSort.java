
class BubbleSort {

    /*
    Bubble Sort
    ----------------
    Best Time Complexity: O(n)
    Worst Time Complexity: O(n²)

    Space Complexity: O(1)
    */

    public static void bubbleSortAscending(int[] arr) {

        for(int i = 0; i < arr.length - 1; i++) {

            boolean swapped = false;

            for(int j = 0; j < arr.length - 1 - i; j++) {

                if(arr[j] > arr[j + 1]) {

                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                    swapped = true;
                }
            }

            if(!swapped) {
                break;
            }
        }
    }

    public static void bubbleSortDescending(int[] arr) {

        for(int i = 0; i < arr.length - 1; i++) {

            boolean swapped = false;

            for(int j = 0; j < arr.length - 1 - i; j++) {

                if(arr[j] < arr[j + 1]) {

                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                    swapped = true;
                }
            }

            if(!swapped) {
                break;
            }
        }
    }

    public static void printPasses(int[] arr) {

        for(int i = 0; i < arr.length - 1; i++) {

            boolean swapped = false;

            for(int j = 0; j < arr.length - 1 - i; j++) {

                if(arr[j] > arr[j + 1]) {

                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                    swapped = true;
                }
            }

            System.out.print("Pass " + (i + 1) + ": ");
            printArray(arr);

            if(!swapped) {
                break;
            }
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

        bubbleSortAscending(arr1);

        System.out.println("Ascending Order:");
        printArray(arr1);

        int[] arr2 = {34, 13, 99, 134, 23, 45, 67};

        bubbleSortDescending(arr2);

        System.out.println("\nDescending Order:");
        printArray(arr2);

        int[] arr3 = {34, 13, 99, 134, 23, 45, 67};

        System.out.println("\nBubble Sort Passes:");
        printPasses(arr3);
    }
}

