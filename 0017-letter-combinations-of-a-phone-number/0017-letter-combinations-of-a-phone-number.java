class Solution {
    String[]map= {"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
    public List<String> letterCombinations(String digits) {
        List<String>ans= new ArrayList<>();
        String current = "";
        solve(ans,current,digits,0);
        return ans;
        
    }
    public void solve(  List<String>ans,String current,String digits,int i){
        if(i==digits.length()){
            ans.add(current);
            return;
        }
        String value = map[digits.charAt(i)-'0'];
        for(char ch:value.toCharArray()){
            solve(ans,current+ch,digits,i+1);
        }
    }

    
}