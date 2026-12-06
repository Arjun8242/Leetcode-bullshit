class Solution {
    public int numberOfChild(int n, int k) {
        int pos=0, dir=1;
        for(int i=0;i<k;i++){
            pos+=dir;

            if(pos==0 || pos==n-1){
                dir=-dir;
            }
        }

        return pos;

        // int cycle=2*(n-1);
        // int pos=k%cycle;

        // if(pos<=n-1) return pos;

        // return cycle-pos;
    }
}