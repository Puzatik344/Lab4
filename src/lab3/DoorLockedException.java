package lab3;

public class DoorLockedException extends Exception {
    private final String doorOwner;
    public DoorLockedException(String doorOwner) {
        this.doorOwner = doorOwner;
    }
    @Override
    public String getMessage() {
        return "Дверь заперта! Хозяин (" + doorOwner + ") отсутствует дома!";
    }
}
