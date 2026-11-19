package Mastery;

public class AdderGame {
    private int num1;
    private int num2;
    private int score;
    private int tries;
   
    public AdderGame() {
        score = 0;
        newProblem();
    }

    public void newProblem() {
        num1 = (int)(21 * Math.random());
        num2 = (int)(21 * Math.random());
        tries = 0;
    }

    public int getNum1() {
        return num1;
    }
 
    public int getNum2() {
        return num2;
    }

    public int getAnswer() {
        return num1 + num2;
    }

    public int getTries() {
        return tries;
    }

    public boolean checkAnswer(int playerAnswer) {
        tries++;
        if (playerAnswer == getAnswer()) {
            if (tries == 1) {
                score += 5;
            } else if (tries == 2) {
                score += 3;
            } else if (tries == 3) {
                score += 1;
            }
            return true;
        } else {
            return false;
        }
    }

    public int getScore() {
        return score;
    }
}
