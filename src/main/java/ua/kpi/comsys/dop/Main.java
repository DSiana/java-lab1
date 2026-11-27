package ua.kpi.comsys.dop;

public class Main {
    public static void main(String[] args) {
        var processor = new NotificationProcessor();
        System.out.println(processor.process(new TextMsg("Diana", "Hello")));
        System.out.println(processor.process(new ImageMsg("Diana", "photo.jpg", 24)));
        System.out.println(processor.process(new AudioMsg("Diana", 12)));
    }
}
