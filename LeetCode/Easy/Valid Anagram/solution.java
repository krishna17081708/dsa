class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character ,Integer> map1 = new HashMap<>();
        HashMap<Character ,Integer> map2 = new HashMap<>();
        int n=s.length();
        int p=t.length();
        if(p!=n)
        return false;
        for(int i=0;i<n;i++){
            map1.put(s.charAt(i),map1.getOrDefault(s.charAt(i),0)+1);
        }
        for(int j=0;j<p;j++){
            map2.put(t.charAt(j),map2.getOrDefault(t.charAt(j),0)+1);
        }
        if(map1.equals(map2))
        return true;
        else 
        return false;
    }
}