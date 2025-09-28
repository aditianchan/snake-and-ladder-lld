public class Cell {
    int position;

    public Jump getJump() {
        return jump;
    }

    public void setJump(Jump jump) {
        this.jump = jump;
    }

    Jump jump;

    Cell(int position, Jump jump){
        this.position = position;
        this.jump = jump;
    }

    public void jump(){
        this.position = this.jump.afterJump();
    }
}
