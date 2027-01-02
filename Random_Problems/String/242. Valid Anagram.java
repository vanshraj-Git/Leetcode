/*Given two strings s and t, return true if t is an anagram of s, and false otherwise.

Example 1:
Input: s = "anagram", t = "nagaram"
Output: true

Example 2:
Input: s = "rat", t = "car"
Output: false
 
Constraints:

1 <= s.length, t.length <= 5 * 104
s and t consist of lowercase English letters.
*/


import java.util.HashMap;
class Solution { //TC - O(n) and SC - O(k) 
    public boolean isAnagram(String s, String t) {
        HashMap<Character , Integer> map = new HashMap<>();
        for(int i =0 ;i<=s.length()-1;i++){ //Counting frequency of each chracter in map.
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }
        System.out.println(map);
        for(int i=0;i<=t.length()-1;i++){ //Reducing frequency by 1 if already fount 
            if (map.containsKey(t.charAt(i))){  
                map.put(t.charAt(i),map.get(t.charAt(i))-1);
            }else return false;
        }
        for(int count : map.values()){ //Checking if all values in map are 0 or not
            if(count!=0) return false;
        }
        return true;
    }
}
