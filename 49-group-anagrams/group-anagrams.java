class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();

        for(String word : strs){
            // char[] arr = word.toCharArray();
            // Arrays.sort(arr);

            int[] freq = new int[26];

            for(char ch : word.toCharArray()){
                freq[ch-'a']++;
            }

            String key = Arrays.toString(freq);

            map.putIfAbsent(key , new ArrayList<>());

            map.get(key).add(word);
        }

        return new ArrayList<>(map.values());
    }
}