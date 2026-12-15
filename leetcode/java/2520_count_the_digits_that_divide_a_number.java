class Solution {
    public int countDigits(int n) {
        int div=1,count=0;
        while(div<=n){
            int val=(n%(div*10))/div;
            if(((n%val)==0)||((val%n)==1)){
                count++;
            }
            div=div*10;
        }return count;
    }
}