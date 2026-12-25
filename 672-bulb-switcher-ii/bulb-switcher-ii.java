class Solution {
    public int flipLights(int n, int presses) {
        int res=0;
    
        if(n==1)
        res=2;
        if(n==2){
            if(presses==1)
            res=3;
            else
            res=4;
        }
        if(n>=3){
             if(presses==1)
            res=4;
            else if(presses==2)
            res=7;
            else
            res=8;
        }
        if(presses==0)
        res=1;
        return res;
    }
}