class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

            HashMap<String , List<String>> map = new HashMap<>();

            for (String s: strs){
                int [] count = new int[26];

                    char[] arr = s.toCharArray();
                    Arrays.sort(arr);

                    String key = new String(arr);

                    //if key doesn't exist, create empty list

                    map.putIfAbsent(key, new ArrayList<>());
                    map.get(key). add(s);

            }
            return new ArrayList<>(map.values());
    }
}
