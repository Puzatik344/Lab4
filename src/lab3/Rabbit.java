package lab3;

import java.util.ArrayList;
import java.util.Objects;

public class Rabbit extends Character {
    private final int urgencyLevel;
    public Rabbit(String name, Mood mood, int urgencyLevel) {
        super(name, mood);
        this.urgencyLevel = urgencyLevel;
    }
    @Override
    public void reactToEnvironment(ForestEnvironment env) {
        if (env.getState() == ForestState.DEAD_SILENCE) {
            say("В лесу стало совсем тихо-тихо");
        } else if (env.getState() == ForestState.BIRD_SINGING) {
            say("Только жаворонок поет, а Кристофера Робина нигде нету");
        }
        if (this.mood == Mood.FRUSTRATED && urgencyLevel>= 9) {
            throw new BadMoodException(getName());

        }

    }
    public void knockOnDoor(Door door) throws DoorLockedException {
        say("Тук-тук, Кристофер Робин, ты дома?");
        door.open(this);

    }
    public void shout(String phrase) {
        this.mood = Mood.ANXIOUS;
        say("Эй! " + phrase + "!");
    }
    public void listen(ForestEnvironment env) {
        System.out.println(getName() + " замирает и внимательно прислушывается к звукам в лесу (" + env.getState() + ").");
    }
    public GroundItem inspectGround(ArrayList<GroundItem> items) {
        System.out.println(getName() + " осмтривает землю у дерева");
        for (GroundItem item : items) {
            if (item.name().contains("Записка") || item.hasPin()) {
                say("Смотрите! На земле лежит " + item.name() + "(" + item.description() + ")!");
                return item;

            }
        }
        return null;

    }
    public int getUrgencyLevel() {
        return urgencyLevel;
    }
    @Override
    public String toString() {
        return "Rabbit{name='" + getName() + "', mood=" + mood + ",urgencyLevel=" + urgencyLevel + "}";

    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Rabbit rabbit = (Rabbit) o;
        return urgencyLevel == rabbit.urgencyLevel;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), urgencyLevel);
    }
}
