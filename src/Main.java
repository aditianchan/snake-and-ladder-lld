import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Board board = new Board(5);
        List<Player> playerList = new ArrayList<>();
        playerList.add(new Player(0,0));
        playerList.add(new Player(0,1));
playerList.add(new Player(0,2));
        Game game = new Game(board,playerList);
        int[][] snake = {{24,8},{19,5},{17,3}};
        int[][] ladder = {{4,14},{7,20},{11,25}};
        game.initialiseGame(snake,ladder);
        game.StartGame();
    }
}


//snake and ladder does the same thing