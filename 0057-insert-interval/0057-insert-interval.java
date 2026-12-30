class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        int left = newInterval[0];
        int right = newInterval[1];

        List<int[]> ans = new ArrayList<>();

        int n = intervals.length;
        if(n == 0){
            int temp[][] = new int[1][2];
            temp[0][0]=newInterval[0];
            temp[0][1] = newInterval[1];
            return temp;
        }

        int i=0;
        for(i=0; i<n; i++){
            int max = Math.max(intervals[i][0], left);
            int min = Math.min(intervals[i][1], right);

            if(right < intervals[i][0]) break;

            if(max <= min) {
                left = Math.min(intervals[i][0], left);
                right = Math.max(intervals[i][1], right);
            }
            else ans.add(new int[]{intervals[i][0], intervals[i][1]});
        }

        ans.add(new int[]{left, right});
        while(i<n){
            ans.add(new int[]{intervals[i][0], intervals[i][1]});
            i++;
        }



        
        int len = ans.size();

        int a[][] = new int[len][2];

        for(int j=0; j<len; j++){
            a[j][0] = ans.get(j)[0];
            a[j][1] = ans.get(j)[1];
        } 

        return a;

       
        
    }
}