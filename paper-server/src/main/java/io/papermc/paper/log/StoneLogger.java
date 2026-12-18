package io.papermc.paper.log;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class StoneLogger {

    private static final Logger LOGGER = LogManager.getLogger("StoneMC");

    private StoneLogger() {}

    public static void bilgi(String message) {
        LOGGER.info(message);
    }

    public static void uyari(String message) {
        LOGGER.warn(message);
    }

    public static void hata(String message) {
        LOGGER.error(message);
    }

    public static void kritik(String message) {
        LOGGER.fatal("[KRİTİK] " + message);
    }

    public static void acil(String message) {
        LOGGER.fatal("[ACİL] " + message);
    }

    public static void emergency(String message) {
        LOGGER.fatal("[EMERGENCY] " + message);
    }
}
