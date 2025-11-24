package ua.ucu.apps.lab11;

public class BirthdayLetter implements LetterStrategy {
    @Override
    public String createLetter(Client client) {
        return "Happy Birthday, " + client.getName() + "!";
    }
}
