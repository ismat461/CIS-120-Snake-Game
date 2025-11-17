=:=:=:=:=:=:=:=:=:=:=:=:=:=:=:=:=:=:=
CIS 120 Game Project README
PennKey: 86075679
=:=:=:=:=:=:=:=:=:=:=:=:=:=:=:=:=:=:=

===================
=: Core Concepts :=
===================

- List the four core concepts, the features they implement, and why each feature
  is an appropriate use of the concept. Incorporate the feedback you got after
  submitting your proposal.

  1. Linked List: I used a linked list so I could update the snake's size and direction based on
   on current elements in the list. It's also easy to remove and add to the list.

  2. Subtyping and Inheritance: I created 3 different prizes that each affect the snake differently.
  The incr prize increases the length of the snake by 2 and also increases the points by 2; the normal
  prize increases the snake's length by one and the score by 1; the speed prize makes it harder for
  the player because it increases the speed of the snake.

  3. File I/0: When the player saves the game, the location of the snake and the current prize will be saved.
  When the player loads the game, the game will continue from the last session

  4. JUnit Testing will test the logic of the game and File IO

=========================
=: Your Implementation :=
=========================

- Provide an overview of each of the classes in your code, and what their
  function is in the overall game.
    -> Circle: The individual circles that constitute the snake
    -> SnakeBody: Stores a linked list of circles. This class has the methods that draw, move the
    snake, detect collision/self intersection, and gaining points.
    -> Direction: The direction enums manage how the snake moves. The head of the snake stores the
    direction and moves in the direction of the associated keys (WASD). The snake can't move in
    diagonal lines
    -> File Line Iterator: Iterates through the text of a file line by line by using a buffered
     reader. I read the saved game state in GameState.txt and load in the previous game session.
    -> Game Court: The file where all of the game objects interact with each other. This is where
    the losing condition is managed, as well as drawing all the components and animation of the snake
    occurs.
    -> Square: A square object. The grid uses a 2d array to store a collection of squares and displays it
    as a grid
    -> Square Grid: A 2d array of squares that serves as a grid. The prizes' positions are randomized
    to be in any square of the grid.
    -> Prize: There's an abstract prize class and three subtypes of prizes. The incr prize increases the length of the snake by 2 and also increases the points by 2;
    the normal prize increases the snake's length by one and the score by 1; the speed prize makes
    it harder for the player because it increases the speed of the snake.
    -> Run Snake: Sets up the ui with buttons and other features that manage and display the game state,
    such as: the restart button, save game and load game button, the game board and snake, the prize,
    and the player's score.



- Were there any significant stumbling blocks while you were implementing your
  game (related to your design, or otherwise)?
  -> The hardest part was programming the snake's movement to look like a snake. At first I was going to
  use the direction stored in each circle to determine how to move the snake, but Jacob suggested that
  I just remove the last element and add it to the front of the snake to create the illusion of movement.
  This way I didn't have to check the direction of each circle and only had to manage the direction of
  the head to determine movement. I also had a lot of bugs that were frustrating to fix.
  -> The second hardest part is file io, because the queue is so long and I don't have much experience
  with file io.


- Evaluate your design. Is there a good separation of functionality? How well is
  private state encapsulated? What would you refactor, if given the chance?
  -> Because I used the starter code, there is a good separation of functionality because of the MVC
  design pattern. Each of the files is self contained as a result.
  -> I thought I was breaking my snake's encapsulation before, but now that I'm creating a new snake
  and modifying its linked list, I'm confident that I did not break sneakBody's encapsulation.


========================
=: External Resources :=
========================

- Cite any external resources (images, tutorials, etc.) that you may have used 
  while implementing your game.
