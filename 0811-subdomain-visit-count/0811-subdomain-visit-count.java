class Solution {
    public List<String> subdomainVisits(String[] cpdomains) {
        HashMap<String, Integer> hm = new HashMap<>();

        for(String s: cpdomains){
            int start = s.indexOf(" ");
            int freq = Integer.parseInt(s.substring(0, start));
            hm.put(s.substring(start+1), hm.getOrDefault(s.substring(start+1), 0) + freq);
            for(int i=s.indexOf(" ")+1; i<s.length(); i++){
                if(s.charAt(i) == '.'){
                    hm.put(s.substring(i+1), hm.getOrDefault(s.substring(i+1), 0) + freq);
                }
            }
        }

        List<String> ans = new ArrayList<>();

        for(String key: hm.keySet()){
            int freq = hm.get(key);
            String temp = String.valueOf(freq) +" "+ key;
            ans.add(temp);
        }
        return ans;
    }
}