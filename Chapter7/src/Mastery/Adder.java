package Mastery;

import java.util.Scanner;

public class Adder {

    public static void main(String[] args) {
        AdderGame game = new AdderGame();
        Scanner input = new Scanner(System.in);
        int userAnswer = 0;
        boolean correct;

        while (userAnswer != 999) {
            game.newProblem();
            correct = false;

            System.out.print(game.getNum1() + " + " + game.getNum2() + " = ");
            userAnswer = input.nextInt();

            while (!correct && game.getTries() < 3 && userAnswer != 999) {
                correct = game.checkAnswer(userAnswer);

                if (!correct) {
                    if (game.getTries() < 3) {
                        System.out.print("Wrong answer. Enter another answer: ");
                        userAnswer = input.nextInt();
                    } else {
                        System.out.println("The correct answer is " + game.getAnswer() + ".");
                    }
                }
            }
        }

        System.out.println("Your score is: " + game.getScore());
        input.close();
    }
}
