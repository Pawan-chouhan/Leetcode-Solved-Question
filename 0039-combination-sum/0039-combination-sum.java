class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>>ans = new ArrayList<>();
        List<Integer>curr = new ArrayList<>();
        solve(ans,curr,candidates,target,0);
        return ans;


        
    }
    public void solve( List<List<Integer>>ans,List<Integer>curr,int[] candidates,int target,int i){
        if(i==candidates.length){
            if(target==0){
                ans.add(new ArrayList<>(curr));
                                 return;

            }
            return;
          
        }
          if(candidates[i]<=target){
            curr.add(candidates[i]);
            solve(ans,curr,candidates,target-candidates[i],i);
            curr.remove(curr.size()-1);}
            solve(ans,curr,candidates,target,i+1);
        

    }
}