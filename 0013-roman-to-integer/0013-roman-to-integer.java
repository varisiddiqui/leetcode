class Solution {
    public int romanToInt(String s) {
        HashMap<String, Integer> hm = new HashMap<>();

        hm.put("I", 1);
        hm.put("V", 5);
        hm.put("X", 10);
        hm.put("L", 50);
        hm.put("C", 100);
        hm.put("D", 500);
        hm.put("M", 1000);

        HashMap<String, Integer> ex = new HashMap<>();
        ex.put("IV", 4);
        ex.put("IX", 9);
        ex.put("XL", 40);
        ex.put("XC", 90);
        ex.put("CD", 400);
        ex.put("CM", 900);

        int num=0;

        int n = s.length();

        for(int i=0; i<n; i++){
            String s1 = "";
            String s2 = "";

            if(i+1 < n) {
                s1 = s.substring(i, i+2);
            }

            if(ex.containsKey(s1)){
                num += ex.get(s1);
                i++;
            }
            else {
                num += hm.get(s.substring(i, i+1));
            }           
        }
        return num;
    }
}