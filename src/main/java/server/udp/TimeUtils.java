package server.udp;

import java.time.*;
import java.time.format.DateTimeFormatter;

public class TimeUtils {
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static String computeLocalStart(LocalTime startUTC, int utcOffsetHours) {
        LocalDateTime utcDateTime = LocalDateTime.of(LocalDate.now(ZoneOffset.UTC), startUTC);
        ZoneOffset offset = ZoneOffset.ofHours(utcOffsetHours);
        return utcDateTime.atZone(ZoneOffset.UTC).withZoneSameInstant(offset).format(formatter);
    }
}
