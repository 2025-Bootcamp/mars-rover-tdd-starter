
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
            }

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
