package lab3;

import java.util.Random;

public class StoryScenario {
    private ForestEnvironment environment;
    private final Random random;
    public StoryScenario() {
        this.random = new Random();
    }
    public void run() {
        System.out.println("НАЧАЛО ИСТОРИИ В ДРЕМУЧЕМ ЛЕСУ");
        ForestState initialForestState = random.nextBoolean() ? ForestState.NOISY : ForestState.DEAD_SILENCE;
        boolean isDoorLocked = random.nextInt(100) < 80;
        boolean noteFalls = random.nextBoolean();
        int rabbitUrgency = random.nextInt(10) + 1;
        boolean pigletAfraid = random.nextBoolean();

        environment = new ForestEnvironment(initialForestState);
        environment.addGroundItem(new GroundItem("Желудь", "Дубовый желудь на тропинке", false));
        environment.addGroundItem(new GroundItem("Еловая шишка", "Маленькая сухая шишка", false ));

        GroundItem note = new GroundItem("Записка", "<<Ушел, скоро буду! К.Р.>>", true);
        Door greenDoor = new Door(isDoorLocked, note);

        Rabbit rabbit = new Rabbit("Кролик", Mood.ANXIOUS, rabbitUrgency);
        Piglet piglet = new Piglet("Пятачок", Mood.CALM, pigletAfraid);
        WinnieThePooh pooh = new WinnieThePooh("Винни-Пух", Mood.CALM);

        environment.addCharacter(rabbit);
        environment.addCharacter(piglet);
        environment.addCharacter(pooh);
        System.out.println("\n--- Герои подходят к дереву Кристофера Робина ---");
        try {
            rabbit.knockOnDoor(greenDoor);
            rabbit.setMood(Mood.CALM);
            rabbit.say("Как хорошо, что ты дома Кристофер Робин!");

        } catch (DoorLockedException e) {
            System.out.println("[Событие] " + e.getMessage());
            rabbit.setMood(Mood.FRUSTRATED);
            System.out.println("\n--- Поиски в лесу ---");
rabbit.shout("Кристофер Робин! Ты где?!");
environment.changeState(ForestState.DEAD_SILENCE);
rabbit.listen(environment);
if (random.nextBoolean()) {
    environment.changeState(ForestState.BIRD_SINGING);
}
if (noteFalls) {
    GroundItem droppedNote = greenDoor.dropNote();
    if (droppedNote != null) {
        environment.addGroundItem(droppedNote);
    }
}
GroundItem foundNote = rabbit.inspectGround(environment.getGroundItems());
if (foundNote == null) {
    rabbit.say("Записка все еще висит высоко на двери!");
}
            System.out.println("\n--- Реакция персонажей и решение ---");
 try {
     for (Character character : environment.getCharacters()) {
         character.reactToEnvironment(environment);
     }
     pooh.suggestTrip();
     piglet.getScared();
 } catch  (BadMoodException badMoodException) {
     System.out.println("[Прерывание] " + badMoodException.getMessage());
     rabbit.say("Я домой! С меня хватит!");
 }
            System.out.println("\n КОНЕЦ ИСТОРИИ ");
        }
    }
}
