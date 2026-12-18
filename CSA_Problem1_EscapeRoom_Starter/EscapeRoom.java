/*
* Problem 1: Escape Room
* Driver: Isaac A (swap between)
* Navigator: David K (swap between)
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
      //call function in UserInput.java to get user input and cross reference with valid commands - completed by Isaac
      String input = UserInput.getValidInput(validCommands);
      //start of if else chain - check if player wants to pick up something and add result to score - completed by David
      if (input.equals("pickup") || input.equals("p")) {
        score += game.pickupPrize();
      }
      //check if player inputted one of the valid inputs to move right using || - completed by Isaac
      else if (input.equals("right") || input.equals("r")) {
            //save returned value of movePlayer function, using m (distance moved) as argument
        int change = game.movePlayer(m, 0);
            //change score
        score += change;
            //check if score change represents actual movement and not running into wall or falling off the map
        if (change == 0) {
              //add change in x coord to current x position
          px += m;
        }
      }
      //check if player inputted one of the valid inputs to move left using || - completed by Isaac
      else if (input.equals("left") || input.equals("l")) {
            //save returned value of movePlayer function, using -m (distance moved) as argument
        int change = game.movePlayer(-m, 0);
            //change score
        score += change;
            //check if score change represents actual movement and not running into wall or falling off the map
        if (change == 0) {
          px -= m;
            //add change in x coord to current x position
        }
      }
      //check if player inputted one of the valid inputs to move up using || - completed by Isaac
      else if (input.equals("up") || input.equals("u")) {
            //save returned value of movePlayer function, using -m (distance moved) as argument
        int change = game.movePlayer(0, -m);
            //change score
        score += change;
            //check if score change represents actual movement and not running into wall or falling off the map
        if (change == 0) {
              //add change in y coord to current y position
          py -= m;
        }
      }
      //check if player inputted one of the valid inputs to move down using || - completed by Isaac
      else if (input.equals("down") || input.equals("d")) {
            //save returned value of movePlayer function, using m (distance moved) as argument
        int change = game.movePlayer(0, m);
            //change score
        score += change;
            //check if score change represents actual movement and not running into wall or falling off the map
        if (change == 0) {
              //add change in y coord to current y position
          py += m;
        }
      }
      //check if player inputted one of the valid inputs to jump right using || - completed by Isaac
      else if (input.equals("jump") || input.equals("jr")) {
            //save returned value of movePlayer function, using 2*m (double distance moved) as argument
        int change = game.movePlayer(2*m, 0);
            //change score
        score += change;
            //check if score change represents actual movement and not running into wall or falling off the map
        if (change == 0) {
            //add change in x coord to current x position
          px += 2*m;
        }
      }
      //check if player inputted one of the valid inputs to jump left using || - completed by Isaac
      else if (input.equals("jumpleft") || input.equals("jl")) {
            //save returned value of movePlayer function, using -2*m (double distance moved) as argument
        int change = game.movePlayer(-2*m, 0);
            //change score
        score += change;
            //check if score change represents actual movement and not running into wall or falling off the map
        if (change == 0) {
            //add change in x coord to current x position
          px -= 2*m;
        }
      }
      //check if player inputted one of the valid inputs to jump up using || - completed by Isaac
      else if (input.equals("jumpup") || input.equals("ju")) {
            //save returned value of movePlayer function, using -2*m (double distance moved) as argument
        int change = game.movePlayer(0, -2*m);
            //change score
        score += change;
            //check if score change represents actual movement and not running into wall or falling off the map
        if (change == 0) {
            //add change in y coord to current y position
          py -= 2*m;
        }
      }
      //check if player inputted one of the valid inputs to jump down using || - completed by Isaac
      else if (input.equals("jumpdown") || input.equals("jd")) {
            //save returned value of movePlayer function, using 2*m (double distance moved) as argument
        int change = game.movePlayer(0, 2*m);
            //change score
        score += change;
            //check if score change represents actual movement and not running into wall or falling off the map
        if (change == 0) {
            //add change in y coord to current y position
          py += 2*m;
        }
      }
      //check if player wants to spring a trap with the valid inputs using || - completed by Isaac
      else if (input.equals("spring") || input.equals("s")) {
        // Spring a trap at the player's current location.
        score += game.springTrap(0,0);
      }
      //check if player uses valid inputs using || to print out all valid commands - completed by Isaac
      else if (input.equals("help") || input.equals("?")) {
        System.out.println("Valid commands: right, r, left, l, up, u, down, d, jump, jr, jumpleft, jl, jumpup, ju, jumpdown, jd, pickup, p, spring, s, quit, q, replay, help");
      }
      //check if player uses valid inputs using || to quit the game - completed by David
      else if (input.equals("quit") || input.equals("q")) {
            //end game and stop the game play loop
        score += game.endGame();
        play = false;
      }
      //check if player uses valid input replay to restart the game - completed by David
      else if (input.equals("replay")) {
            //add replay score to total score
        score += game.replay();
            //reset player position
        px = 0;
        py = 0;
      }
      //check if there is a trap surrounding the player in all four directions every turn - completed by David
      boolean trapCheck = game.isTrap(m, 0);
      boolean trapCheck2 = game.isTrap(0, m);
      boolean trapCheck3 = game.isTrap(-m, 0);
      boolean trapCheck4 = game.isTrap(0, -m);

    }
      //print total score and steps when game ends
    System.out.println("score=" + score);
    System.out.println("steps=" + game.getSteps());
  }
}
