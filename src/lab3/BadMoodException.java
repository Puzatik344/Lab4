package lab3;

public class BadMoodException extends RuntimeException {
    private final String characterName;
    public BadMoodException(String characterName) {
        this.characterName = characterName;
    }
    @Override
    public String getMessage() {
        return "Критически плохое настроение у персонажа "+ characterName + ": утро испорчено, прогулка отменяется.";
    }

}
