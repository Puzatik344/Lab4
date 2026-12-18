package lab3;

import java.util.ArrayList;
import java.util.Objects;

public class ForestEnvironment {
    private ForestState state;
    private final ArrayList<Character> characters;
    private final ArrayList<GroundItem> groundItems;
    public ForestEnvironment(ForestState initialState) {
        this.state = initialState;
        this.characters = new ArrayList<>();
        this.groundItems = new ArrayList<>();

    }
    public void changeState(ForestState newState) {
        this.state = newState;
        System.out.println("[Лес] Состояние природы изменилось на: " + newState);

    }
    public void addGroundItem(GroundItem item) {
        groundItems.add(item);
        System.out.println("[Лес] На землю упал/появился предмет: " + item.name());

    }
    public void addCharacter(Character character) {
        characters.add(character);

    }

    public ForestState getState() {
        return state;
    }

    public ArrayList<Character> getCharacters() {
        return characters;
    }

    public ArrayList<GroundItem> getGroundItems() {
        return groundItems;
    }
    @Override
    public String toString() {
        return "ForestEnvironment{state=" + state + ", characters=" + characters + ", groundItems=" + groundItems + "}";

    }
    @Override
    public boolean equals(Object o) {
        if(this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ForestEnvironment that = (ForestEnvironment) o;
        return state == that.state && Objects.equals(characters, that.characters) && Objects.equals(groundItems, that.groundItems);
    }
    @Override
    public int hashCode() {
        return Objects.hash(state, characters, groundItems);
    }
}
