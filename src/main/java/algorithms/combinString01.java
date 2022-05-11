package algorithms;

public class combinString01 {
    public static void main(String[] args) {
        addCombinations("0?1?", 0);
    }

    private static void addCombinations(String input, int index) {
        for(int i=index; i<input.length(); ++i) {
            if(input.charAt(i) == '?') {
                addCombinations(input.substring(0, i)+"0"+input.substring(i+1), i+1);
                addCombinations(input.substring(0, i)+"1"+input.substring(i+1), i+1);
                return;
            }
        }
        System.out.println(input);
    }
}