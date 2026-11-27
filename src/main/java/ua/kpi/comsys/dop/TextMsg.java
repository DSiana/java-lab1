package ua.kpi.comsys.dop;

public record TextMsg(String sender, String text) implements Notification {
    public TextMsg {
        if (sender == null || sender.isBlank()) {
            throw new IllegalArgumentException("sender must contain text");
        }
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException("text must contain text");
        }
    }
}
