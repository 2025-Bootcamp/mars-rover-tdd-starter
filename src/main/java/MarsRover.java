
public class MarsRover {
    private int x;
    private int y;
    private Direction direction;

    public MarsRover(int x, int y, Direction direction) {
        this.x = x;
        this.y = y;
        this.direction = direction;
    }

    public void execute(String commands) {
        for (char command : commands.toCharArray()) {
            if (command == 'M') {
                moveForward();
            }else if (command == 'B') {
                moveBack();
            }else if (command == 'L') {
                turnleft();
            }else if (command == 'R'){
                turnRight();
            }else{
                throw new IllegalArgumentException("Wrong command");
            }
        }
    }

    private void turnRight() {
        if (direction == Direction.N) {
            direction = Direction.E;
        }else if (direction == Direction.S){
            direction = Direction.W;
        }else if (direction == Direction.E){
            direction = Direction.S;
        }else if (direction == Direction.W){
            direction = Direction.N;
        }
    }

    private void turnleft() {
        if (direction == Direction.N) {
            direction = Direction.W;
        }else if (direction == Direction.S){
            direction = Direction.E;
        }else if (direction == Direction.E){
            direction = Direction.N;
        }else if (direction == Direction.W){
            direction = Direction.S;
        }
    }

    private void moveBack() {
        if (direction == Direction.N) {
            y -= 1;
        }else if (direction == Direction.S){
            y += 1;
        }else if (direction == Direction.W){
            x += 1;
        }else if (direction == Direction.E){
            x -= 1;
        }
    }

    private void moveForward() {
        if (direction == Direction.N) {
            y += 1;
        }else if (direction == Direction.S){
            y -= 1;
        }else if (direction == Direction.W){
            x -= 1;
        }else if (direction == Direction.E){
            x += 1;
        }
    }

    public String report() {
        return String.format("(%d, %d) %s", x, y, direction);
    }
}
