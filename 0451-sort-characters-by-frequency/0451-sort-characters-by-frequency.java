class Solution {
    public String frequencySort(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch,0)+1);
        }

        StringBuilder sb = new StringBuilder();

        while(!map.isEmpty()){
            int max_freq = 0;
                   char char_with_maxfreq = 0; // 0 represents the null character
            for(char ch : map.keySet()){
                
                int curr_char_freq=map.get(ch);
                if(curr_char_freq > max_freq){
                    max_freq = curr_char_freq;
                    char_with_maxfreq = ch;
                
                
            }
            }
            for(int i=0;i<max_freq;i++) sb.append(char_with_maxfreq);
                
            map.remove(char_with_maxfreq);
        }
        return sb.toString();
    }
}