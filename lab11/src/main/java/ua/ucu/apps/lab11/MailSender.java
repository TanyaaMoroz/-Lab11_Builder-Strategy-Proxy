package ua.ucu.apps.lab11;

public class MailSender {
    public void sendMail(MailInfo mailInfo, LetterStrategy strategy) {
        String letter = strategy.createLetter(mailInfo.getClient());
        System.out.println("Sending email to " + mailInfo.getClient().getName() + ": " + letter);
    }
}
