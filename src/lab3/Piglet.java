package lab3;

import java.util.Objects;

public class Piglet extends Character implements Scared {
    private final boolean isAfraidOfTigger;

    public Piglet(String name, Mood mood, boolean isAfraidOfTigger) {
        super (name, mood);
        this.isAfraidOfTigger = isAfraidOfTigger;

    }
    @Override
    public void reactToEnvironment(ForestEnvironment env) {
        if (env.getState() == ForestState.DEAD_SILENCE) {
            jump();
            wipePaws();

        } else {
            say("Ой ой, как бы чего не вышло");
        }
    }
    @Override
    public void jump() {
        System.out.println(getName() + " нервно подпрыгивает на месте вверх-вниз!");
    }
    @Override
    public void getScared() {
        if (isAfraidOfTigger) {
            this.mood = Mood.SCARED;
            say("Д-д-давай п-п-пойдем к Тигре, если он не очень прыгучий...");

        } else {
            say("Я сегодня не боюсь Тигру, пошли скорее!");
        }
    }
    public void wipePaws() {
        System.out.println(getName() + " старательно вытирает свои лапки друг о друга");
    }

    public boolean isAfraidOfTigger() {
        return isAfraidOfTigger;
    }
    @Override
    public String toString() {
        return "Piglet{name='" + getName() + "', mood=" + mood + ", isAfraidOfTigger=" + isAfraidOfTigger + "}";
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Piglet piglet = (Piglet) o;
        return isAfraidOfTigger == piglet.isAfraidOfTigger;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), isAfraidOfTigger);
    }
}
