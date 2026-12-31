class Solution {
    public void solve(int start, int n , int k , List<Integer> output , List<List<Integer>> ans){
        if(k==0){
            ans.add(new ArrayList<>(output));
            return;
        }

        if(start > n) return;

        output.add(start);
        solve(start+1, n , k-1, output, ans);
        output.remove(output.size()-1);
        solve(start+1, n , k ,output , ans);



    }
    public List<List<Integer>> combine(int n, int k) {
        List<Integer> output = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();

        solve(1, n , k , output , ans);

        return ans;
    }
}