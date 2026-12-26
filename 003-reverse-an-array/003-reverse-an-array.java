class Solution {
    public void reverseArray(int arr[]) {
        // code here
        int n = arr.length-1;
        int first = 0, last = n;
        while(first  < last){
            //swap
            int temp = arr[last];
            arr[last] = arr[first];
            arr[first] = temp;
            first++;
            last--;
        }
    }
}
