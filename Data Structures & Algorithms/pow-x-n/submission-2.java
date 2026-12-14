class Solution {
    public double myPow(double x, int N) {

        //x pow n 
        double res  = 1;
        long n = N;
        if (n < 0) {
    x = 1 / x;
    n = -n;
}
while(n > 0){

        if(n%2 != 0){
            res = res * x;
        }

        x = x * x;
        n = n/2;
}
return res;

    }
}
