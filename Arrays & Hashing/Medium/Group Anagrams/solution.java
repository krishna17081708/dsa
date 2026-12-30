class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        int n=strs.length;
        HashMap<String,List<String>> map = new HashMap<>();
        for(int i=0;i<n;i++){
           String s =strs[i];
           char ch[]=s.toCharArray();
           Arrays.sort(ch);
           String sorted= new String(ch);
           if(map.containsKey(sorted)){
            List<String> p= map.get(sorted);
            p.add(s);
            map.put(sorted,p);
           }
           else
           {
            List<String> list = new ArrayList<>();
            list.add(s);
            map.put(sorted,list);
           }
        
        }
        List<List<String>> op = new ArrayList<>();
        for(Map.Entry<String,List<String>> e: map.entrySet()){
            List<String> st= e.getValue();
            op.add(st);
        }
        return op;
    }
}