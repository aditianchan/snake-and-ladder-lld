public class Ladder implements Jump{
    public Ladder(int start, int end) {
        this.start = start;
        this.end = end;
    }

    int start;
    int end;
    @Override
    public int afterJump() {
        return end;
    }
}
