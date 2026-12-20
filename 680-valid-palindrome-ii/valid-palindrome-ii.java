class Solution {
    public boolean validPalindrome(String s) {
        char[] arr = s.toCharArray();
        int left =0, right = arr.length -1;
        while(left <= right){
            if(arr[left] == arr[right]){
                left++;
                right--;
            }else{
                return isPalindrome(s, left+1, right) || isPalindrome(s,left, right-1);
            }
        }
        return true;
    }
    public boolean isPalindrome(String s, int left, int right){
        char[] arr = s.toCharArray();
        while(left<right){
            if(arr[left] == arr[right]){
                left++;
                right--;
            }else{
                return false;
            }
        }
        return true;
    }
}