import java.io.IOException;

public class Wordle {
    public static void main(String[] args) throws IOException {
        Dictionary.makeDictionary();
        for (String word: Dictionary.dictionary){
            if (!word.contains("s") &&!word.contains("o") && !word.contains("a") && !word.contains("r") && word.indexOf("e")==-1 && word.indexOf("t")==-1 && word.indexOf("h")==-1 && word.indexOf("c")==-1 && word.indexOf("k")==-1 && word.indexOf("i")==1 && word.indexOf("d")>0 && word.indexOf("m")==-1 && word.indexOf("y")==-1 && word.indexOf("y")==-1){
                System.out.println(word);
            }
        }
    }
}
