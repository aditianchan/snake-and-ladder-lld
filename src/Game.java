import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

public class Game {
    Board board;
    List<Player> playerList;
    int size;

    Game(Board board, List<Player> players) {
        this.board = board;
        this.playerList = players;
        this.size = this.board.getSize();
    }

    void initialiseGame(int[][] snakes,int[][] ladders) {

        int count = 1;
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                this.board.board[i][j] = new Cell(count, null);
                count++;
            }
        }
        for (int i = 0; i < snakes.length; i++) {
            int row = (snakes[i][0] - 1) / size;
            int col = (snakes[i][0] - 1) % size;
            Jump jump = new Snake(snakes[i][0], snakes[i][1]);
            this.board.board[row][col].setJump(jump);

        }
        for (int i = 0; i < ladders.length; i++) {
            int row = (ladders[i][0] - 1) / size;
            int col = (ladders[i][0] - 1) % size;
            Jump jump = new Ladder(ladders[i][0], ladders[i][1]);
            this.board.board[row][col].setJump(jump);

        }
    }

        void StartGame(){
        Dice dice = new Dice();
            Deque<Player> players = new ArrayDeque<>(playerList);
            while(true){ // make it true instead
                   Player player = players.getFirst();
                   System.out.println("player" + player.getId() + "is playing");
                   players.removeFirst();

                    int currentPosition = player.getPosition();
                    int diceNumber =  dice.rollDice();
                System.out.println("Current position is" + currentPosition);
                    System.out.println("Dice is rolled" + diceNumber);


                    int newPosition = currentPosition+diceNumber;
                if(newPosition >= this.size*this.size){
                    System.out.println("Winner found" + player.getId() + " is the winner");
                    break;
                }
                    int row = (newPosition-1)/size;
                    int column = (newPosition-1)%size;
                    if(this.board.board[row][column].getJump() != null){
                       newPosition = this.board.board[row][column].getJump().afterJump();
                       if(this.board.board[row][column].getJump() instanceof Snake){
                           System.out.println("Snake found ");
                       }
                       else{
                           System.out.println("Ladder found ");
                       }

                    }
                    System.out.println("new position " + newPosition);
                    player.setPosition(newPosition);
                    players.addLast(player);


            }


        }







}
