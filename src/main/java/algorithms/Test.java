package algorithms;

import java.util.Scanner;

public class Test {

    public void reverse(){

        String word= "ahmeddfsa_tt";
        System.out.println("input: "+word);

        char[] charArray = word.toCharArray();
        int length = charArray.length - 1;
        int i = 0;
        while (i < length) {
            if (!Character.isAlphabetic(charArray[i])){
                i++;

            }
            else if (!Character.isAlphabetic(charArray[length])){
                length--;

            }
            else {
                char tmp = charArray[i];
                charArray[i] = charArray[length];
                charArray[length] = tmp;
                i++;
                length--;
            }
        }
        String output= String.valueOf(charArray);
        System.out.println("output: "+output);

    }

    public static void main(String[] args) {

        Test t = new Test();
        t.reverse();
    }
}
