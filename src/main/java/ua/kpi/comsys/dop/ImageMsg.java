package ua.kpi.comsys.dop;

public record ImageMsg(String sender, String url, int sizeKb) implements Notification {
    public ImageMsg {
        if (sender == null || sender.isBlank()) {
            throw new IllegalArgumentException("sender must contain text");
        }
        if (url == null || url.isBlank()) {
            throw new IllegalArgumentException("url must contain text");
        }
        if (sizeKb <= 0) {
            throw new IllegalArgumentException("sizeKb must be positive");
        }
    }
}
