class Solution {
    public int minimumLengthEncoding(String[] words) {
        StringBuilder str = new StringBuilder();

        Comparator<String> cmp = (a, b) -> {
            return Integer.compare(b.length(), a.length());
        };

        Arrays.sort(words, cmp);

        for(int i=0; i<words.length; i++){
            if(str.length() == 0 || str.indexOf(words[i]+"#") == -1)
            str.append(words[i]+"#");
                   
        }
        return str.length();
    }
}