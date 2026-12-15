class Solution {
    public int maximum69Number (int n) {
        int div=1,add=0;
       while(div<=n){
           int ld=(n%(div*10))/div;
               if(ld==6){
               add =3*div;
               }
           div=div*10;
       }return n+add;
    }
    }
