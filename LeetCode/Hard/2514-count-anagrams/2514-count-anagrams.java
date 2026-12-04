class Solution {
    static final long MOD = 1000000007;

    long factorial(int num){
        long res = 1;

        for(int i = 1 ; i <= num ; i++){
            res = (res * i) % MOD;
        }

        return res;
    }

    // Modular inverse using binary exponentiation
    long power(long a, long b) {
        long res = 1;

        while (b > 0) {
            if (b % 2 == 1) {
                res = (res * a) % MOD;
            }

            a = (a * a) % MOD;
            b /= 2;
        }

        return res;
    }

    public int countAnagrams(String s){
        String[] words = s.split(" ");

        long finalRes = 1;

        for (String word : words){

            int k = word.length();

            long ans = factorial(k);

            Map<Character,Integer> freq = new HashMap<>();

            for(char ch : word.toCharArray()){
                freq.put(ch, freq.getOrDefault(ch, 0) + 1);
            }

            for(int val : freq.values()){
                if(val > 1){
                    long fact = factorial(val);
                     // Division using modular inverse
                    ans = (ans * power(fact, MOD - 2)) % MOD;
                }
            }

            finalRes = (finalRes * ans) % MOD;
        }

        return (int)finalRes;
        
    }
}