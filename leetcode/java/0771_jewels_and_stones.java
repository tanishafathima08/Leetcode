class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        int freq[]= new int[128];
        for(int i=0;i<jewels.length();i++){
            freq[jewels.charAt(i)]++;
        }
         int count=0;
        for(int i=0;i<stones.length();i++){
            int stone=stones.charAt(i);
           
            if(freq[stone]!=0){
                count++;
            }
        }return count;
    }
}