public class Board {
    Cell[][] board;

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public Cell[][] getBoard() {
        return board;
    }

    public void setBoard(Cell[][] board) {
        this.board = board;
    }

    int size;

    public Board(int size) {
        this.size = size;
        this.board = new Cell[size][size];
    }
}
