public class MarsRover {
    private final Position position;

    MarsRover(int x, int y, Direction direction) {
        position = new Position(x, y, direction);
    }

    public String report() {
        return String.format("(%d, %d) %s", position.getX(), position.getY(), position.getDirection());
    }

    public void execute(String Commands) {
        if (Commands.equals("M")) {
            moveForward();
        }
        if (Commands.equals("B")) {
            moveBackward();
        }
        if (Commands.equals("L")){
            turnLeft();
        }
        if (Commands.equals("R")){
            turnRight();
        }
    }

    private void moveForward() {
        switch (position.getDirection()) {
            case N -> position.setY(position.getY() + 1);
            case E -> position.setX(position.getX() + 1);
            case S -> position.setY(position.getY() - 1);
            case W -> position.setX(position.getX() - 1);
        }
    }

    private void moveBackward() {
        switch (position.getDirection()) {
            case N -> position.setY(position.getY() - 1);
            case E -> position.setX(position.getX() - 1);
            case S -> position.setY(position.getY() + 1);
            case W -> position.setX(position.getX() + 1);
        }
    }

    private void turnLeft() {
        switch (position.getDirection()) {
            case N -> position.setDirection(Direction.W);
            case W -> position.setDirection(Direction.S);
            case S -> position.setDirection(Direction.E);
            case E -> position.setDirection(Direction.N);
        }
    }

    private void turnRight() {
        switch (position.getDirection()) {
            case N -> position.setDirection(Direction.E);
            case E -> position.setDirection(Direction.S);
            case S -> position.setDirection(Direction.W);
            case W -> position.setDirection(Direction.N);
        }
    }
}
