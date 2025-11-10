public class Robot {

    private int x = 0;
    private int y = 0;
    private String direction = "UP";

    public void moveForward() {
        switch (direction) {
            case "UP"    -> y++;
            case "DOWN"  -> y--; 
            case "LEFT"  -> x--;
            case "RIGHT" -> x++;
        }

        updatePosition();
    }

    public void turnLeft() {
        switch (direction) {
            case "UP"    -> direction = "LEFT";
            case "LEFT"  -> direction = "DOWN";
            case "DOWN"  -> direction = "RIGHT";
            case "RIGHT" -> direction = "UP";
        }

        updatePosition();
    }

    public void turnRight() {
        switch (direction) {
            case "UP"    -> direction = "RIGHT";
            case "RIGHT" -> direction = "DOWN";
            case "DOWN"  -> direction = "LEFT";
            case "LEFT"  -> direction = "UP";
        }

        updatePosition();
    }
.
    private void updatePosition() {
        sendToRobot(x, y, direction);
    }

    private void sendToRobot(int x, int y, String direction) {
        System.out.printf("Команда отправлена: position(%d, %d), direction(%s)%n", x, y, direction);
    }

    public static void main(String[] args) {
        Robot robot = new Robot();

        robot.moveForward();
        robot.turnRight();
        robot.moveForward();
        robot.turnLeft();
        robot.moveForward();
    }
}
