package lab3;
import java.sql.SQLOutput;
import java.util.Objects;

public abstract class Character {
    private final String name;
    protected Mood mood;
    public Character(String name, Mood mood) {
        this.name = name;
        this.mood = mood;

    }
    public abstract void reactToEnvironment(ForestEnvironment env);
    public void say(String phrase) {
        System.out.println(name + " (" + mood + "): «" + phrase + "»");
    }
    public String getName() {
        return name;

    }

    public Mood getMood() {
        return mood;
    }

    public void setMood(Mood mood) {
        this.mood = mood;
    }
    @Override
    public String toString() {
        return getClass().getSimpleName() + "{name='" + name + "', mood=" + mood + "}";

    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Character character = (Character) o;
        return Objects.equals(name, character.name) && mood == character.mood;
    }
    @Override
    public int hashCode() {
        return Objects.hash(name, mood);

    }
}
