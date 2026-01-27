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
'''
output- count = 3
'''
    
#Algorithm: Count elements having at least one element greater than itselves

Step 1: Start
Step 2: Input the array of elements
Step 3: Set the first element of the array as max
Step 4: Traverse the array to find the maximum element

If current element > max, update max
Step 5: Initialize count = 0
Step 6: Traverse the array again

If current element < max, increment count
Step 7: Display the value of count
Step 8: Stop



