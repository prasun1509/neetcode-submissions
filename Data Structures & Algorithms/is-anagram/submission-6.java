class Solution {
    public boolean isAnagram(String s, String t) {
    HashMap<Character,Integer> map1 = new HashMap<>();
    HashMap<Character,Integer> map2 = new HashMap<>();

    char[] arr1 = s.toCharArray();
    char[] arr2 = t.toCharArray();

    for(char Character:arr1){
        map1.put(Character, map1.getOrDefault(Character, 0)+1);
    }
    for(char character:arr2){
        map2.put(character, map2.getOrDefault(character, 0)+1);
    }
    if(map1.equals(map2)){
        return true;
    }


return false;
    }
}
