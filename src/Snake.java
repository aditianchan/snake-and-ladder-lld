public class Snake implements Jump{  //snake and ladder does the same thing
    int start;
    int end;

    Snake(int start,int end){
        this.start = start;
        this.end = end;
    }

    @Override
    public int afterJump() {
        return end;
    }
}
