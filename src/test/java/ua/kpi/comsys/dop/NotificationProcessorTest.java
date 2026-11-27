package ua.kpi.comsys.dop;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NotificationProcessorTest {
    private final NotificationProcessor processor = new NotificationProcessor();

    @Test
    void formatsTextMsg() {
        assertEquals("Notification: TEXT\nFrom: Diana\nMessage: Hello",
                processor.process(new TextMsg("Diana", "Hello")));
    }

    @Test
    void formatsImageMsg() {
        assertEquals("Notification: IMAGE\nFrom: Diana\nURL: photo.jpg (24 KB)",
                processor.process(new ImageMsg("Diana", "photo.jpg", 24)));
    }

    @Test
    void formatsAudioMsg() {
        assertEquals("Notification: AUDIO\nFrom: Diana\nDuration: 12 seconds",
                processor.process(new AudioMsg("Diana", 12)));
    }

    @Test
    void rejectsNullNotification() {
        var error = assertThrows(IllegalArgumentException.class, () -> processor.process(null));
        assertEquals("Notification cannot be null", error.getMessage());
    }

    @Test
    void rejectsMissingTextFields() {
        for (String value : new String[]{null, "", "   "}) {
            assertThrows(IllegalArgumentException.class, () -> new TextMsg(value, "Hi"));
            assertThrows(IllegalArgumentException.class, () -> new TextMsg("A", value));
            assertThrows(IllegalArgumentException.class, () -> new ImageMsg(value, "img", 1));
            assertThrows(IllegalArgumentException.class, () -> new ImageMsg("A", value, 1));
            assertThrows(IllegalArgumentException.class, () -> new AudioMsg(value, 1));
        }
    }

    @Test
    void rejectsNonPositiveSizesAndDurations() {
        for (int value : new int[]{0, -1}) {
            assertThrows(IllegalArgumentException.class, () -> new ImageMsg("A", "img", value));
            assertThrows(IllegalArgumentException.class, () -> new AudioMsg("A", value));
        }
    }
}
