class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        if(bulbs.size()<2)return bulbs;
        Collections.sort(bulbs);
        ArrayList<Integer> ans=new ArrayList<>();
        int x=1,pre=bulbs.get(0);
        for(int i=1;i<bulbs.size();i++){
            if(bulbs.get(i)==pre){
                x++;
            }else{
                if(x%2==1)ans.add(pre);
                x=1;
            }
            pre=bulbs.get(i);
        }
        if(x%2==1&&(ans.size()==0 || ans.get(ans.size()-1)!=bulbs.get(bulbs.size()-1)))ans.add(bulbs.get(bulbs.size()-1));
        return ans;
    }
}