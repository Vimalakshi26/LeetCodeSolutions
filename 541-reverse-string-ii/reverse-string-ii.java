class Solution {
    public String reverseStr(String s, int k) {
        char arr[] = s.toCharArray();
        for(int i =0; i <arr.length; i = i+ 2*k){
            int p = i, q = Math.min(i+k-1, arr.length - 1);
            while(p<=q){
            char temp = arr[p];
            arr[p] = arr[q];
            arr[q] = temp;
            p++;
            q--;
        }
        }
        
        return new String(arr);
    }
}