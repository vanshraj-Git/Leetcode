/*
14. Longest Common Prefix 
Write a function to find the longest common prefix string amongst an array of strings.
If there is no common prefix, return an empty string "".

Example 1:
Input: strs = ["flower","flow","flight"]
Output: "fl"

Example 2:
Input: strs = ["dog","racecar","car"]
Output: ""
Explanation: There is no common prefix among the input strings.

Constraints:
1 <= strs.length <= 200
0 <= strs[i].length <= 200
strs[i] consists of only lowercase English letters if it is non-empty.*/

class Solution { //TC -O(n*m) and SC - O(m) , Where n = no. of strings , and m being length of string
    public String longestCommonPrefix(String[] strs) {
        int length = strs.length-1;
        if(length<0){
            return "";
        }
        String a = strs[0];
        for(int i=1 ; i<=length;i++){
            String b=strs[i]; // next string to compare 
            a = Common_string_btw_two(a,b); //Updates a=Common string each time trimming common String  
        }
        return a;
    }
    private String Common_string_btw_two(String a, String b){ //Compares 2 string and find common substring
        int count=0;
        for(int i=0;i<Math.min(a.length(),b.length());i++){ //Loops upto minimum of either length string
            if(a.charAt(i)==b.charAt(i)){
                count++;
            }else{
                break;
            }
        }
        return a.substring(0,count);
    }
}


