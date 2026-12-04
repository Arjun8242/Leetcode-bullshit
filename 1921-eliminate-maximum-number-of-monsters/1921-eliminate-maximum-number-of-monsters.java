class Solution {
    public int eliminateMaximum(int[] dist, int[] speed) {
        int killed=1;
        int n=dist.length;
        int max=Integer.MAX_VALUE;
        int[] arrtime=new int[n];

        for(int i=0;i<n;i++){
            arrtime[i]=(int)Math.ceil((double)dist[i]/speed[i]);
        }

        Arrays.sort(arrtime);

        for(int i=1;i<n;i++){
            if(i+1<=arrtime[i]){
                killed++;
            }
            else{
                break;
            }
        }
        return killed;
    }
}