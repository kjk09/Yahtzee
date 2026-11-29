import java.util.Arrays;

public class Player {
    private final String name;
    private int ones;
    private int twos;
    private int threes;
    private int fours;
    private int fives;
    private int sixes;
    private int threeOAK;
    private int fourOAK;
    private int fullHouse;
    private int smallStraight;
    private int largeStraight;
    private int yahtzee;
    private int chance;
    private int yahtzeeBonus;

    public Player(String name) {
        this.name = name;
        //In Yahtzee, a score category can be empty or filled with a 0, and these are different things.
        // For this reason, empty score categories are considered as -1 to distinguish from categories filled with 0s.
        ones = -1;
        twos = -1;
        threes = -1;
        fours = -1;
        fives = -1;
        sixes = -1;
        threeOAK = -1;
        fourOAK = -1;
        fullHouse = -1;
        smallStraight = -1;
        largeStraight = -1;
        yahtzee = -1;
        chance = -1;
        yahtzeeBonus = 0;
    }

    public String getName() {
        return this.name;
    }

    public int getOnes() {
        return ones;
    }

    public int getTwos() {
        return twos;
    }

    public int getThrees() {
        return threes;
    }

    public int getFours() {
        return fours;
    }

    public int getFives() {
        return fives;
    }

    public int getSixes() {
        return sixes;
    }

    public int getThreeOAK() {
        return threeOAK;
    }

    public int getFourOAK() {
        return fourOAK;
    }

    public int getFullHouse() {
        return fullHouse;
    }

    public int getSmallStraight() {
        return smallStraight;
    }

    public int getLargeStraight() {
        return largeStraight;
    }

    public int getYahtzee() {
        return yahtzee;
    }

    public int getChance() {
        return chance;
    }

    //In Yahtzee, a player gets a bonus to their score if the sum of all their upper category scores is greater than or equal to 63
    // (the equivalent of each category having three of the given number).
    //The sum of the upper values is manually incremented to offset the effects of empty score categories being stored as -1.
    public boolean upperBonus() {
        int upperSum = 0;
        for (int i : new int[]{ones, twos, threes, fours, fives, sixes}) {
            if (i == -1) {
                upperSum++;
            }
        }
        upperSum += ones + twos + threes + fours + fives + sixes;
        return (upperSum >= 63);
    }

    //Same issue as upperBonus, if the raw values of all score categories are added before the game is over,
    // the program will subtract points for empty categories and give a false idea of how the player is doing.
    public int getScore() {
        int sum = 0;
        for (int i : new int[]{ones, twos, threes, fours, fives, sixes,
                threeOAK, fourOAK, fullHouse, smallStraight, largeStraight,
                yahtzee, chance}) {
            if (i == -1) {
                sum++;
            }
        }
        sum += ones + twos + threes + fours + fives + sixes
                + threeOAK + fourOAK + fullHouse + smallStraight + largeStraight
                + yahtzee + chance + yahtzeeBonus;
        if (upperBonus()) {
            sum += 35;
        }
        return sum;
    }

    //This section handles the evaluation of all the different possible hands.
    //Booleans are used to make it easy for the main method to check if an attempt to score succeeded.

    public boolean scoreOnes(int[] dice) {
        if (ones != -1) {
            return false;
        }
        int score = 0;
        for (int i : dice) {
            if (i == 1) {
                score++;
            }
        }
        ones = score;
        return true;
    }

    public boolean scoreTwos(int[] dice) {
        if (twos != -1) {
            return false;
        }
        int score = 0;
        for (int i : dice) {
            if (i == 2) {
                score += 2;
            }
        }
        twos = score;
        return true;
    }

    public boolean scoreThrees(int[] dice) {
        if (threes != -1) {
            return false;
        }
        int score = 0;
        for (int i : dice) {
            if (i == 3) {
                score += 3;
            }
        }
        threes = score;
        return true;
    }

    public boolean scoreFours(int[] dice) {
        if (fours != -1) {
            return false;
        }
        int score = 0;
        for (int i : dice) {
            if (i == 4) {
                score += 4;
            }
        }
        fours = score;
        return true;
    }

    public boolean scoreFives(int[] dice) {
        if (fives != -1) {
            return false;
        }
        int score = 0;
        for (int i : dice) {
            if (i == 5) {
                score += 5;
            }
        }
        fives = score;
        return true;
    }

    public boolean scoreSixes(int[] dice) {
        if (sixes != -1) {
            return false;
        }
        int score = 0;
        for (int i : dice) {
            if (i == 6) {
                score += 6;
            }
        }
        sixes = score;
        return true;
    }

    public boolean scoreThreeOAK(int[] dice) {
        if (threeOAK != -1) {
            return false;
        }
        Arrays.sort(dice);
        int count = 1;
        for (int i = 1; i < 5; i++) {
            if (dice[i] == dice[i-1]) {
                count++;
                if (count >= 3) {
                    threeOAK = 3 * dice[i];
                    return true;
                }
            } else {
                count = 1;
            }
        }
        threeOAK = 0;
        return true;
    }

    public boolean scoreFourOAK(int[] dice) {
        if (fourOAK != -1) {
            return false;
        }
        Arrays.sort(dice);
        int count = 1;
        for (int i = 1; i < 5; i++) {
            if (dice[i] == dice[i-1]) {
                count++;
                if (count >= 4) {
                    fourOAK = 4 * dice[i];
                    return true;
                }
            } else {
                count = 1;
            }
        }
        fourOAK = 0;
        return true;
    }

    public boolean scoreFullHouse(int[] dice) {
        if (fullHouse != -1) {
            return false;
        }
        Arrays.sort(dice);
        if ((dice[0] == dice [1] && dice[1] == dice[2] && dice[3] == dice[4]) || (dice[0] == dice [1] && dice[2] == dice[3] && dice[3] == dice[4])) {
            fullHouse = 25;
            return true;
        }
        else fullHouse = 0;
        return true;
    }

    public boolean scoreSmallStraight(int[] dice) {
        if (smallStraight != -1) {
            return false;
        }
        String numList = "";
        for (int i : dice) {
            numList += i;
        }
        if ((numList.contains("1") && numList.contains("2") && numList.contains("3") && numList.contains("4"))
                || (numList.contains("2") && numList.contains("3") && numList.contains("4") && numList.contains("5"))
                || numList.contains("3") && numList.contains("4") && numList.contains("5") && numList.contains("6")) {
            smallStraight = 30;
            return true;
        }
        smallStraight = 0;
        return true;
    }

    public boolean scoreLargeStraight(int[] dice) {
        if (largeStraight != -1) {
            return false;
        }
        Arrays.sort(dice);
        if (dice[0] + 1 == dice[1] && dice[1] + 1 == dice[2] && dice[2] + 1 == dice[3] && dice[3] + 1 == dice[4]) {
            largeStraight = 40;
            return true;
        }
        largeStraight =0;
        return true;
    }

    public boolean scoreChance(int[] dice) {
        if (chance != -1) {
            return false;
        }
        int total = 0;
        for (int i : dice) {
            total += i;
        }
        chance = total;
        return true;
    }

    public boolean scoreYahtzee(int[] dice) {
        if (yahtzee != -1) {
            return false;
        }
        int diceVal = dice[0];
        for (int i : dice) {
            if (i != diceVal) {
                yahtzee = 0;
                return true;
            }
        }
        yahtzee = 50;
        return true;
    }

    //This method handles the scenario in which a player rolls a Yahtzee (or five-of-a-kind) more than once in the same game.
    //In this situation, the player gains a flat 100 point bonus, and then is able to score the hand under modified rules.
    //If the upper section category for the number on all five dice is still open, the player must score the hand in that category.
    //Otherwise, they choose an open lower section category, with the hand acting as a "wild"/"joker" and fulfilling the requirements
    // for any lower section hand, with a bonus in the case of three/four of a kind
    // (counting all five dice instead of only three/four).
    public boolean scoreYahtzeeBonus(int[] dice) {
        if (yahtzee == 0 || yahtzee == -1) {
            return false;
        }
        int diceVal = dice[0];
        for (int i : dice) {
            if (i != diceVal) {
                return false;
            }
        }
        IO.println("Congrats! You got a bonus Yahtzee!");
        yahtzeeBonus += 100;
        switch (diceVal) {
            case 1:
                if (ones == -1) {
                    ones = 5;
                    IO.println("Scored as ones for 5 points.");
                    IO.println();
                    return true;
                }
                break;
            case 2:
                if (twos == -1) {
                    twos = 10;
                    IO.println("Scored as twos for 10 points.");
                    IO.println();
                    return true;
                }
                break;
            case 3:
                if (threes == -1) {
                    threes = 15;
                    IO.println("Scored as threes for 15 points.");
                    IO.println();
                    return true;
                }
                break;
            case 4:
                if (fours == -1) {
                    fours = 20;
                    IO.println("Scored as fours for 20 points.");
                    IO.println();
                    return true;
                }
                break;
            case 5:
                if (fives == -1) {
                    fives = 25;
                    IO.println("Scored as fives for 5 points.");
                    IO.println();
                    return true;
                }
                break;
            case 6:
                if (sixes == -1) {
                    sixes = 30;
                    IO.println("Scored as sixes for 30 points.");
                    IO.println();
                    return true;
                }
                break;
        }
        IO.println("Score as Joker in an open Lower Section category:");
        if (threeOAK == -1) {
            IO.println("Score as three of a kind for " + diceVal * 5 + " points");
        }
        if (fourOAK == -1) {
            IO.println("Score as four of a kind for " + diceVal * 5 + " points");
        }
        if (fullHouse == -1) {
            IO.println("Score as full house for 25 points");
        }
        if (smallStraight == -1) {
            IO.println("Score as small straight for 30 points");
        }
        if (largeStraight == -1) {
            IO.println("Score as large straight for 40 points");
        }
        if (chance == -1) {
            IO.println("Score as chance for " + diceVal * 5 + " points");
        }
        String scoreTypeChoice;
        while (true) {
            scoreTypeChoice = IO.readln();
            if (scoreTypeChoice == null) {
                IO.println("Enter a valid choice.");
                continue;
            }
            switch (scoreTypeChoice.toLowerCase()) {
                case "three of a kind":
                    if (threeOAK == -1) {
                        threeOAK = diceVal * 5;
                        IO.println("Scored as three of a kind for " + diceVal * 5 + " points");
                        IO.println();
                        return true;
                    } else {
                        IO.println("Enter a valid choice.");
                        break;
                    }
                case "four of a kind":
                    if (fourOAK == -1) {
                        fourOAK = diceVal * 5;
                        IO.println("Scored as four of a kind for " + diceVal * 5 + " points");
                        IO.println();
                        return true;
                    } else {
                        IO.println("Enter a valid choice.");
                        break;
                    }
                case "full house":
                    if (fullHouse == -1) {
                        fullHouse = 25;
                        IO.println("Scored as three of a kind for 25 points");
                        IO.println();
                        return true;
                    } else {
                        IO.println("Enter a valid choice.");
                        break;
                    }
                case "small straight":
                    if (smallStraight == -1) {
                        smallStraight = 30;
                        IO.println("Scored as small straight for 30 points");
                        IO.println();
                        return true;
                    } else {
                        IO.println("Enter a valid choice.");
                    }
                case "large straight":
                    if (largeStraight == -1) {
                        largeStraight = 40;
                        IO.println("Scored as large straight for 40 points");
                        IO.println();
                        return true;
                    } else {
                        IO.println("Enter a valid choice.");
                        break;
                    }
                case "chance":
                    if (chance == -1) {
                        chance = diceVal * 5;
                        IO.println("Scored as chance for " + diceVal * 5 + " points");
                        IO.println();
                        return true;
                    } else {
                        IO.println("Enter a valid choice.");
                        break;
                    }
                default:
                    IO.println("Enter a valid choice.");
            }
        }
    }

    public String validBoxes() {
        String valid = "";
        if (ones == -1) {
            valid += "ones\n";
        }
        if (twos == -1) {
            valid += "twos\n";
        }
        if (threes == -1) {
            valid += "threes\n";
        }
        if (fours == -1) {
            valid += "fours\n";
        }
        if (fives == -1) {
            valid += "fives\n";
        }
        if (sixes == -1) {
            valid += "sixes\n";
        }
        if (threeOAK == -1) {
            valid += "three of a kind\n";
        }
        if (fourOAK == -1) {
            valid += "four of a kind\n";
        }
        if (fullHouse == -1) {
            valid += "full house\n";
        }
        if (smallStraight == -1) {
            valid += "small straight\n";
        }
        if (largeStraight == -1) {
            valid += "large straight \n";
        }
        if (yahtzee == -1) {
            valid += "yahtzee\n";
        }
        if (chance == -1) {
            valid += "chance\n";
        }
        return valid;
    }

    @Override
    public String toString() {
        String formattedScorecard = "";
        if (ones == -1) {
            formattedScorecard += "Ones: 0\n";
        } else {
            formattedScorecard += "Ones: " + ones + "\n";
        }
        if (twos == -1) {
            formattedScorecard += "Twos: 0\n";
        } else {
            formattedScorecard += "Twos: " + twos + "\n";
        }
        if (threes == -1) {
            formattedScorecard += "Threes: 0\n";
        } else {
            formattedScorecard += "Threes: " + threes + "\n";
        }
        if (fours == -1) {
            formattedScorecard += "Fours: 0\n";
        } else {
            formattedScorecard += "Fours: " + fours + "\n";
        }
        if (fives == -1) {
            formattedScorecard += "Fives: 0\n";
        } else {
            formattedScorecard += "Fives: " + fives + "\n";
        }
        if (sixes == -1) {
            formattedScorecard += "Sixes: 0\n";
        } else {
            formattedScorecard += "Sixes: " + sixes + "\n";
        }
        if (threeOAK == -1) {
            formattedScorecard += "Three of a Kind: 0\n";
        } else {
            formattedScorecard += "Three of a Kind: " + threeOAK + "\n";
        }
        if (fourOAK == -1) {
            formattedScorecard += "Four of a Kind: 0\n";
        } else {
            formattedScorecard += "Four of a Kind: " + fourOAK + "\n";
        }
        if (fullHouse == -1) {
            formattedScorecard += "Full House: 0\n";
        } else {
            formattedScorecard += "Full House: " + fullHouse + "\n";
        }
        if (smallStraight == -1) {
            formattedScorecard += "Small Straight: 0\n";
        } else {
            formattedScorecard += "Small Straight: " + smallStraight + "\n";
        }
        if (largeStraight == -1) {
            formattedScorecard += "Large Straight: 0\n";
        } else {
            formattedScorecard += "Large Straight: " + largeStraight + "\n";
        }
        if (yahtzee == -1) {
            formattedScorecard += "Yahtzee: 0\n";
        } else {
            formattedScorecard += "Yahtzee: " + yahtzee + "\n";
        }
        if (chance == -1) {
            formattedScorecard += "Chance: 0\n";
        } else {
            formattedScorecard += "Chance: " + chance + "\n";
        }
        if (yahtzeeBonus > 0) {
            formattedScorecard += "Yahtzee Bonus: " + yahtzeeBonus + "\n";
        }
        if (upperBonus()) {
            formattedScorecard += "Upper Section Bonus: 35" + "\n";
        }
        formattedScorecard += "Total Score: " + this.getScore();
        return formattedScorecard;
    }
}
