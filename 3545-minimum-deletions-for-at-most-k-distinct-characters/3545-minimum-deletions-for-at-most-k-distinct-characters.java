class Solution {
    public int minDeletion(String s, int k) {
        int f[]=new int[26];
        for(char ch:s.toCharArray()){
            f[ch-'a']++;
        }
        List<Integer> l=new ArrayList<>();
        for(int i:f)if(i!=0)l.add(i);
        Collections.sort(l);
        int ans=0;
        for(int i=0;i<l.size()-k;i++)ans+=l.get(i);
        return ans;
    }
}