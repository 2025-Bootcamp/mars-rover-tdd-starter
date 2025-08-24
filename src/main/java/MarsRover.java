public class MarsRover {
    private final Position position;

    MarsRover(int x, int y, Direction direction) {
        position = new Position(x, y, direction);
    }

    public String report() {
        return String.format("(%d, %d) %s", position.getX(), position.getY(), position.getDirection());
    }

    public void execute(String Commands) {
        if (Commands.equals("M")){
            moveForward();
        }
        if (Commands.equals("B")){
            moveBackward();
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
}
