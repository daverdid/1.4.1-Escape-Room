/*
* Problem 1: Escape Room
* 
* V1.0
* 10/10/2019
* Copyright(c) 2019 PLTW to present. All rights reserved
*/
import java.util.Scanner;

/**
 * Create an escape room game where the player must navigate
 * to the other side of the screen in the fewest steps, while
 * avoiding obstacles and collecting prizes.
 */
public class EscapeRoom
{

      // describe the game with brief welcome message
      // determine the size (length and width) a player must move to stay within the grid markings
      // Allow game commands:
      //    right, left, up, down: if you try to go off grid or bump into wall, score decreases
      //    jump over 1 space: you cannot jump over walls
      //    if you land on a trap, spring a trap to increase score: you must first check if there is a trap, if none exists, penalty
      //    pick up prize: score increases, if there is no prize, penalty
      //    help: display all possible commands
      //    end: reach the far right wall, score increase, game ends, if game ended without reaching far right wall, penalty
      //    replay: shows number of player steps and resets the board, you or another player can play the same board
      // Note that you must adjust the score with any method that returns a score
      // Optional: create a custom image for your player use the file player.png on disk
    
      /**** provided code:
      // set up the game
      boolean play = true;
      while (play)
      {
        // get user input and call game methods to play 
        play = false;
      }
      */

  public static void main(String[] args) 
  {      
    // welcome message
    System.out.println("Welcome to EscapeRoom!");
    System.out.println("Get to the other side of the room, avoiding walls and invisible traps,");
    System.out.println("pick up all the prizes.\n");
    
    GameGUI game = new GameGUI();
    game.createBoard();    

    // size of move
    int m = 60; 
    // individual player moves
    int px = 0;
    int py = 0; 
    
    int score = 0;

    Scanner in = new Scanner(System.in);
    String[] validCommands = { "right", "left", "up", "down", "r", "l", "u", "d",
    "jump", "jr", "jumpleft", "jl", "jumpup", "ju", "jumpdown", "jd",
    "pickup", "p", "spring", "s", "quit", "q", "replay", "help", "?"};
  
    // set up game
    boolean play = true;
    while (play)
    {
      String input = UserInput.getValidInput(validCommands);
      if (input.equals("pickup") || input.equals("p")) {
        score += game.pickupPrize();
      }
      else if (input.equals("right") || input.equals("r")) {
        int change = game.movePlayer(m, 0);
        score += change;
        if (change == 0) {
          px += m;
        }
      }
      else if (input.equals("left") || input.equals("l")) {
        int change = game.movePlayer(-m, 0);
        score += change;
        if (change == 0) {
          px -= m;
        }
      }
      else if (input.equals("up") || input.equals("u")) {
        int change = game.movePlayer(0, -m);
        score += change;
        if (change == 0) {
          py -= m;
        }
      }
      else if (input.equals("down") || input.equals("d")) {
        int change = game.movePlayer(0, m);
        score += change;
        if (change == 0) {
          py += m;
        }
      }
      else if (input.equals("jump") || input.equals("jr")) {
        int change = game.movePlayer(2*m, 0);
        score += change;
        if (change == 0) {
          px += 2*m;
        }
      }
      else if (input.equals("jumpleft") || input.equals("jl")) {
        int change = game.movePlayer(-2*m, 0);
        score += change;
        if (change == 0) {
          px -= 2*m;
        }
      }
      else if (input.equals("jumpup") || input.equals("ju")) {
        int change = game.movePlayer(0, -2*m);
        score += change;
        if (change == 0) {
          py -= 2*m;
        }
      }
      else if (input.equals("jumpdown") || input.equals("jd")) {
        int change = game.movePlayer(0, 2*m);
        score += change;
        if (change == 0) {
          py += 2*m;
        }
      }
      else if (input.equals("spring") || input.equals("s")) {
        // Spring a trap at the player's current location.
        score += game.springTrap(0,0);
      }
      else if (input.equals("help") || input.equals("?")) {
        System.out.println("Valid commands: right, r, left, l, up, u, down, d, jump, jr, jumpleft, jl, jumpup, ju, jumpdown, jd, pickup, p, spring, s, quit, q, replay, help");
      }
      else if (input.equals("quit") || input.equals("q")) {
        score += game.endGame();
        play = false;
      }
      else if (input.equals("replay")) {
        score += game.replay();
        px = 0;
        py = 0;
      }
      boolean trapCheck = game.isTrap(m, 0);
      boolean trapCheck2 = game.isTrap(0, m);
      boolean trapCheck3 = game.isTrap(-m, 0);
      boolean trapCheck4 = game.isTrap(0, -m);

    }

    System.out.println("score=" + score);
    System.out.println("steps=" + game.getSteps());
  }
}
