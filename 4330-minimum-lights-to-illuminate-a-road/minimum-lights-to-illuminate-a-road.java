class Solution {
    public int minLights(int[] lights) {
    int n = lights.length;
        List<int[]> list = new ArrayList<>();
        for(int i = 0; i < n ; i++){
            if(lights[i] > 0){
                list.add(new int[]{
                    Math.max(0, i - lights[i]), Math.min(n - 1, i + lights[i])
                });
            }
        }
        list.sort((a, b) -> a[0] - b[0]);
        int ans = 0,  end = -1;
        for(int[] cur :  list){
            if(cur[0] >  end + 1) ans += (cur[0] - end + 1) / 3;
            end = Math.max(end, cur[1]);
        }
        if(end < n - 1)
            ans += (n -end + 1) / 3;
        return ans;
    }
}