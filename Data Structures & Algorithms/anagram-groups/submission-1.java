class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> m=new HashMap<>();
        for(String str:strs){
            char [] ch=str.toCharArray();
            Arrays.sort(ch);
            String k=new String(ch);
            if(!m.containsKey(k)){
                m.put(k,new ArrayList<>());
            }
            m.get(k).add(str);
        }
        return new ArrayList<>(m.values());
    }
}
