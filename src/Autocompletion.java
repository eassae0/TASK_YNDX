import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;

public class Autocompletion {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        HashSet<String> setWords = new HashSet<>();
        int countOfClicks = 0;
        String[] s = br.readLine().split(" ");

        for (String word : s) { // цикл по всем словам в тексте
            int countOfClicksForWord = 0;

            for (int j = 0; j < word.length(); j++) { // цикл по кускам текущего слова
                int countOfSimilarWords = 0;
                String currentWord = word.substring(0, j + 1);
                countOfClicksForWord++;

                for (String setWord : setWords) { // ищем кусок текущего слова в словаре

                    if (setWord.startsWith(currentWord)) {
                        countOfSimilarWords++;
                    }

                }

                if (countOfSimilarWords > 1) continue;

                if (countOfSimilarWords == 1 && setWords.contains(word)) break;

            }
            countOfClicks += countOfClicksForWord;
            setWords.add(word);
        }
        System.out.println(countOfClicks);
    }
}
