import java.util.Scanner;
import java.util.Random;

public class WheelOfFortune {
    public static boolean AllRevealed(boolean [] revealed) {
        for (int i = 0; i < revealed.length; i++) {
            if (revealed[i] == false) {
                return false;
            }
        }
            return true;
        }

    public static boolean isValidGuess(String input) {
        if (input.length() != 1) {
            System.out.println("Enter exactly one letter A-Z.");
            return false;
        }
        char letter = input.charAt(0);
        if (letter >= 'A' && letter <= 'Z') {
            return true;
        }
        System.out.println("Only letters A-Z are allowed.");
        return false;
    }

    public static void printWord(String word, boolean [] revealed){
        for (int i = 0; i < word.length(); i++){
            if (revealed[i] == true){
                System.out.print(word.charAt(i));

            }else{
                System.out.print("_");
            }
            System.out.print(" ");

        }
        System.out.println();
    }


    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Random rnd = new Random();

        String [] words = {"JAVA", "ARRAY", "PYTHON", "SQL", "STREAMAPI"};
        int index = rnd.nextInt(words.length);
        String word = words[index];

        boolean [] revealed = new boolean[word.length()];

        int score = 0;
        int attemps = 6;

        boolean[] used = new boolean[26];



        while(attemps > 0 && !AllRevealed(revealed)){

            System.out.print("Word: "); printWord(word, revealed);
            System.out.println("Score: " + score + "\nAttemps: " + attemps);

            System.out.print("Guess: ");
            String input = sc.nextLine().trim().toUpperCase();

            if (!isValidGuess(input)) {
                continue;
            }
            char letter = input.charAt(0);
            if (used[letter - 'A']) {
                System.out.println("You already tried this letter.");
                continue;
            }
            used[letter - 'A'] = true;
            int found = 0;

            for (int i = 0; i < word.length(); i++){
                if (word.charAt(i) == letter && !revealed[i]){
                    revealed[i] = true;
                    found++;
                }
            }
            if (found > 0){
                score += found * 10;
                System.out.println("Yes! +" + (found * 10) + " points.");
            }else{
                attemps--;
                System.out.println("No such letter.");
            }


        }
        if (AllRevealed(revealed)) {
            System.out.println("You win!");
        } else {
            System.out.println("You lose!");
        }
        System.out.println("The word was: " + word);
        System.out.println("Final score: " + score);
    }
}

