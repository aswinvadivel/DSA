package org.example.Day1;

public class Score_of_a_String {
    public static int scoreofastring(String s){
        int result=0;
        for(int i=0;i<s.length()-1;i++){
            result+=Math.abs(s.charAt(i)-s.charAt(i+1));
        }
        return result;
    }
    public static void main(String[] args){
        String s="hello";
        System.out.println(scoreofastring(s));
    }
}
