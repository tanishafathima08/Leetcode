class Solution {
    public double average(int[] salary) {
       int max=Integer.MIN_VALUE;
       int min= Integer.MAX_VALUE;
       double sum=0;
       for(int i=0;i<salary.length;i++){
        if(salary[i]>max){
            max=salary[i];
        }
        if(salary[i]<min){
            min=salary[i];
        }
        sum+=salary[i];
       }
       double result=(sum-(max+min))/(salary.length-2);
    return result;
    }
}
 