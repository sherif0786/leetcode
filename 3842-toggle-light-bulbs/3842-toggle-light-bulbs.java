class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans=new ArrayList<>();
        for(int i=0;i<bulbs.size();i++){
            int n=bulbs.get(i);
            int count=0;
            for(int j=0;j<bulbs.size();j++){
                if(bulbs.get(j)==n){
                    count++;
                }
            }
            if(count%2!=0 && !ans.contains(n)){
                ans.add(n);
            }
        }

Collections.sort(ans);
        return ans;
    }
}