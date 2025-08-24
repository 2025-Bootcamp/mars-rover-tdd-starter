public class MarsRover {
    private Position position;

    MarsRover(int x,int y,Direction direction){
        position = new Position(x, y, direction);
    }

    public String report() {
        return String.format("(%d, %d) %s", position.getX(), position.getY(), position.getDirection());
    }
}
