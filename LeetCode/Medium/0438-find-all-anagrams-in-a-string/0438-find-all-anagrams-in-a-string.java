class Solution {

    boolean allZeroes(int[] freq){
        for(int i : freq){
            if(i!=0){
                return false;
            }
        }

        return true;
    }


    public List<Integer> findAnagrams(String s, String p) {
        int n = s.length();
        int k = p.length();

        int[] freq = new int[26];

        for (char ch : p.toCharArray()){    
            freq[ch-'a']++;
        }

        int i = 0 ;
        int j = 0 ;

        List<Integer> res = new ArrayList<>();

        while(j < n){

            freq[s.charAt(j)-'a']--;

            if(j-i+1 == k){

                if(allZeroes(freq)){
                    res.add(i);
                }

                freq[s.charAt(i)-'a']++;
                i++;
            }

            j++;
        }

        return res;
    }
}