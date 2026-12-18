package lab3;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class WinnieThePooh extends Character {
    private final ArrayList<String> friendsToVisit;
    public WinnieThePooh(String name, Mood mood) {
        super(name,mood);
        this.friendsToVisit = new ArrayList<>(List.of("Кенга", "Ру", "Тигра"));
    }
    @Override
    public void reactToEnvironment(ForestEnvironment env) {
        if (env.getState() == ForestState.BIRD_SINGING) {
            say("Какая славная песня жаворонка! Самое время проведать друзей!");
        } else {
            say("Хм, раз Кристофера Робина нет, надо подумать, что делать дальше");
        }
    }
    public String suggestTrip() {
        String suggestion = "А давайте пойдем проведаем наших друзей: " + String.join(", ", friendsToVisit) + "!";
        say(suggestion);
        return suggestion;
    }

    public ArrayList<String> getFriendsToVisit() {
        return friendsToVisit;
    }
    @Override
    public String toString() {
        return "WinnieThePooh{name='" + getName() + "', mood=" + mood + ", friendsToVisit=" + friendsToVisit + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        WinnieThePooh that = (WinnieThePooh) o;
        return Objects.equals(friendsToVisit, that.friendsToVisit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), friendsToVisit);
    }
}
