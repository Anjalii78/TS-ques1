/*given an array count no. of elements having atleast one  element graeter than itself */

class Count {
    public static void main(String[] args) {
        int[] arr = {5, 2, 8, 3, 8};

        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max)
                max = arr[i];
        }

        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < max)
                count++;
        }

        System.out.println("Count = " + count);
    }
}

     
