package com.example.letter;

public class CandyCrushLetter {
    public static Boolean replaceAble = true;

    public  static String crushLetter(String inputString){
        return reduceString(inputString,false);
    }

    public  static  String crushLetter(String inputString, Boolean replaceAble){
        return reduceString(inputString, replaceAble);
    }

    private static String reduceString(String s, Boolean replaceAble) {
        String current = s;
        boolean changed;
        char currentChar;
        do {
            changed = false;
            currentChar = '\u0000';
            for (int index = 0; index < current.length(); ) {
                int indicator = index;
                while (indicator < current.length() && current.charAt(indicator) == current.charAt(index)) {
                    indicator++;
                }
                int len = indicator - index;
                if (len < 3) {
                    index = indicator;
                } else {
                    String before = current.substring(0, index);
                    String after = current.substring(indicator);
                    if(replaceAble && current.charAt(index) != 'a'){
                        currentChar = (char)(current.charAt(index)-1);
                    }
                    current = before + (currentChar=='\u0000'?"":currentChar) +after;
                    changed = true;
                    System.out.println("-> " + current);
                    break;
                }
            }
        } while (changed);
        return current;
    }
}

