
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
                turnLeft();
            }else if (command == 'R'){
                turnRight();
            }else{
                throw new IllegalArgumentException("Wrong command");
            }
        }
    }
    private void moveBack() {
        move(-1);
    }

    private void moveForward() {
        move(1);
    }

    private void move(int multiplier) {
        switch (direction) {
            case N -> y += multiplier;
            case S -> y -= multiplier;
            case W -> x -= multiplier;
            case E -> x += multiplier;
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

    private void turnLeft() {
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



    public String report() {
        return String.format("(%d, %d) %s", x, y, direction);
    }
}
