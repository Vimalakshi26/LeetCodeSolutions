class Solution {
    public String reverseVowels(String s) {
        int i = 0, j = s.length() - 1;
        String vowels = "aeiouAEIOU";
        char[] result = s.toCharArray();
        while(i<j){
            boolean leftVowel = vowels.indexOf(result[i]) != -1;
            boolean rightVowel = vowels.indexOf(result[j]) != -1;

            if(leftVowel && rightVowel){
                char temp = result[i];
                result[i] = result[j];
                result[j] = temp;
                i++;
                j--;
            }else if(leftVowel){
                j--;
            }
            else if(rightVowel){
                i++;
            }
            else{
                i++;
                j--;
            }
        }
        return new String(result);
    }
}