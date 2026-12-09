class Solution {
    public int totalNumbers(int[] digits) {
            HashSet<Integer> se=new HashSet<>();
            for(int i=0;i<digits.length;i++){
                for(int j=0;j<digits.length;j++){
                    for(int k=0;k<digits.length;k++){
                        if(digits[i]==0 || digits[k]%2!=0){
                            continue;
                        }
                        if (i == j || j == k || i == k) continue;

                        int d=digits[i] * 100 + digits[j] * 10 + digits[k];
                        se.add(d);
                    }
                }
            }
           
            return se.size();
    }
}