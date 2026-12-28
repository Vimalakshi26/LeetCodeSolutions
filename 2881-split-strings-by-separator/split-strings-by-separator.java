class Solution {
    public List<String> splitWordsBySeparator(List<String> words, char separator) {
        List<String> result = new ArrayList<>();
        for(String word: words){
            StringBuilder newString = new StringBuilder();
            for(char c: word.toCharArray()){
                if( c != separator){
                    newString.append(c);
                }else if(newString.length() > 0){
                    result.add(newString.toString());
                    newString.setLength(0);
                }
            }
            if(newString.length()>0){
                result.add(newString.toString());
            }
        }
        return result;
    }
}