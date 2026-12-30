class Solution {
    public String longestCommonPrefix(String[] strs) {
        int min=strs[0].length();
        int idx=0;
        String s="";
        int n=strs.length;
        for(int i=1;i<n;i++){
          if(min>strs[i].length()){
            min=strs[i].length();
            idx=i;
          }
        }
        for(int i=0;i<min;i++){
            char ch =strs[idx].charAt(i);
            for(int j=0;j<n;j++){
                if(strs[j].charAt(i)!=ch){
                   return s;
                }
            }
            s=s+ch;
        }
        return s;
    }
}