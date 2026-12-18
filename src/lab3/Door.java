package lab3;
import java.util.Objects;

public class Door {
    private boolean isLocked;
    private GroundItem attachedNote;
    public Door(boolean isLocked, GroundItem attachedNote) {
        this.isLocked = isLocked;
        this.attachedNote = attachedNote;

    }
    public void open(Character character) throws DoorLockedException {
        System.out.println(character.getName() + " пытается открыть дверь...");
        if (isLocked) {
            throw new DoorLockedException("Кристофер Робин");
        }
        System.out.println("Дверь открылась! Кристофер робин окаался дома и приветствует гостей!");
        }

    public GroundItem dropNote() {
        if (attachedNote != null) {
            GroundItem dropped = attachedNote;
            attachedNote = null;
            return dropped;
        }
        return null;
    }

    public boolean isLocked() {
        return isLocked;
    }

    public GroundItem getAttachedNote() {
        return attachedNote;
    }
    @Override
    public String toString() {
        return "Door{isLocked=" + isLocked + ", attachedNote=" + attachedNote + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Door door = (Door) o;
        return isLocked == door.isLocked && Objects.equals(attachedNote, door.attachedNote);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isLocked, attachedNote);
    }
}

