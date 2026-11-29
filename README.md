# Yahtzee
A program which simulates a game of Yahtzee in the terminal.

# The Problem
Yahtzee is a game which requires a lot of materials to play (dice, scorecards, pencils…)
By turning it into a terminal-based game, I can play the same game I love with my friends and family without any of the materials besides my computer.

# How It Works
There are two classes used, Player and Dice, alongside the main method. Player holds the name of the player, their scorecard, and the logic for scoring new dice hands. Dice holds the logic for rolling a hand of dice and then rerolling some or all of the hand. The main method asks for the number of players and their names, creates a Player object for each, and then runs through the list of players, giving them each 13 turns in order until all scorecards are full. Then, it determines final scores, taking into account bonuses that can be gained along the way, and displays the winner.

<img width="480" height="822" alt="image" src="https://github.com/user-attachments/assets/8461bcc5-a954-4b6e-b4d6-354ad9cde4ea" />


# Tech Stack
The code is all written in Java, and runs in the terminal. It uses the libraries java.util.concurrent.ThreadLocalRandom for generation of random dice values and java.util.Arrays to sort and analyze arrays of dice values.

# Instructions To Run
First, using the terminal, clone the project into its own folder on your computer, and cd into this new folder. Then, cd into the folder named src, and run “Java Main.java”. This will compile the main method and the classes it references, and then begin a game in the same terminal window.
Video instructions [here](https://www.dropbox.com/scl/fi/k219cacaag8gbikjcg7fe/Screen-Recording-2026-11-28-225449.mp4?rlkey=aq8xw12o52hhrl8vc5dsn2jqp&st=m6dnycs9&dl=0).

# Roadmap
- [x] Class to store player scorecards between rounds
- [x] Logic to score dice hands and enter them into player scorecards
- [x] Dice object that can be rolled and rerolled
- [x] Main method which takes number of players and their names, then creates objects and runs 13 rounds of gameplay, the players taking turns
- [x] Logic to compute scores and determine the winner at the end of the game
- [x] Dynamic scorecard toString method to show players their current position in the game at the start of every turn
- [x] Upper Section Bonus, Yahtzee Bonus, and Joker rules to make gameplay more dynamic
- [ ] GUI interface
- [ ] Save files to stop and start play over multiple sessions

# Demo
The demo can be viewed [here](https://www.dropbox.com/scl/fi/rgrqhzamxjovakzn4chlu/Screen-Recording-2026-11-28-201844.mp4?rlkey=47cauxtlw0s8jqeidhtrqmxky&st=ggqxnvan&dl=0).


