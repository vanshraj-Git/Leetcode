/*
796. Rotate String

Given two strings s and goal, return true if and only if s can become goal after some number of shifts on s.
A shift on s consists of moving the leftmost character of s to the rightmost position.
For example, if s = "abcde", then it will be "bcdea" after one shift.

Example 1:
Input: s = "abcde", goal = "cdeab"
Output: true
Explanation:
Rotating s to the left by 2 positions moves "ab" to the end, resulting in "cdeab", which is equal to goal.

Example 2:
Input: s = "abcde", goal = "abced"
Output: false
Explanation:
No sequence of rotations of s can produce "abced". The characters appear in a different relative order, so goal is not a rotation of s.
 
Constraints:

1 <= s.length, goal.length <= 100
s and goal consist of lowercase English letters.*/

class Solution { //O(n^2) and SC-O(n)
    public boolean rotateString(String s, String goal) {
        if(s.length()!=goal.length()) return false; //Basic Check
        if(goal.equals(s)) return true; //returns true if both are equal

        for(int i=1;i<=s.length()-1;i++){ 
            if(goal.charAt(0) == s.charAt(i)){ //Checking for first char and making a string from there
                String a = s.substring(i,s.length()) + s.substring(0,i); 
                if(goal.equals(a)) return true; 
                }   
            }
            return false;
    }
}
