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
    int oldscore = 0;

    Scanner in = new Scanner(System.in);
    String[] validCommands = { "right", "left", "up", "down", "r", "l", "u", "d",
    "jump", "jr", "jumpleft", "jl", "jumpup", "ju", "jumpdown", "jd",
    "pickup", "p", "quit", "q", "replay", "help", "?"};
  
    // set up game
    boolean play = true;
    while (play)
    {
      /* TODO: get all the commands working */
	  /* Your code here */
      System.out.println(px);
      System.out.println(py);
      boolean isTrap = game.isTrap(px, py);
		  String input = in.nextLine().trim().toLowerCase();      

      if (input.equals("pickup") || input.equals("p")) {
        score += game.pickupPrize();
        /*
        game.springTrap(0,1);
        game.springTrap(1,0);
        game.springTrap(-1,0);
        game.springTrap(0,-1);
        */
	  }
      if (input.equals("right") || input.equals("r")) {
        score += game.movePlayer(m, 0);
        if (score == oldscore) {
          px += m;
        }
        oldscore = score;
      }
      if (input.equals("left") || input.equals("l")) {
        score += game.movePlayer(-m, 0);
        if (score == oldscore) {
          px -= m;
        }
        oldscore = score;
      }
      if (input.equals("up") || input.equals("u")) {
        score += game.movePlayer(0, -m);
        if (score == oldscore) {
          py -= m;
        }
        oldscore = score;
      }
      if (input.equals("down") || input.equals("d")) {
        score += game.movePlayer(0, m);
        if (score == oldscore) {
          py += m;
        }
        oldscore = score;
      }

      if (input.equals("jump") || input.equals("jr")) {
        score += game.movePlayer(2*m, 0);
        if (score == oldscore) {
          px += 2 * m;
        }
        oldscore = score;
      }
      if (input.equals("jumpleft") || input.equals("jl")) {
        score += game.movePlayer(-2*m, 0);
        if (score == oldscore) {
          px -= 2 * m;
        }
        oldscore = score;
      }
      if (input.equals("jumpup") || input.equals("ju")) {
        score += game.movePlayer(0, -2*m);
        if (score == oldscore) {
          py -= 2 * m;
        }
        oldscore = score;
      }
      if (input.equals("jumpdown") || input.equals("jd")) {
        score += game.movePlayer(0, 2*m);
        if (score == oldscore) {
          py += 2 * m;
        }
        oldscore = score;
      }

      if (input.equals("help") || input.equals("?")) {
        System.out.println("Valid commands: right, r, left, l, up, u, down, d, jump, jr, jumpleft, jl, jumpup, ju, jumpdown, jd, pickup, p, quit, q, replay, help");
      }
      if (input.equals("quit") || input.equals("q")) {
        score += game.endGame();
      }
      if (input.equals("replay")) {
        score += game.replay();
      }

    }

    score += game.endGame();

    System.out.println("score=" + score);
    System.out.println("steps=" + game.getSteps());
  }
}
