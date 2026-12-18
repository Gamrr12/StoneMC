package io.papermc.paper.log;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class StoneEmergency {

    private static final Logger LOGGER = LogManager.getLogger("StoneMC-Emergency");

    private StoneEmergency() {}

    public static void kritik(String message) {
        LOGGER.fatal("[KRİTİK] " + message);
    }

    public static void acil(String message) {
        LOGGER.fatal("[ACİL] " + message);
    }

    public static void emergency(String message) {
        LOGGER.fatal("[EMERGENCY] " + message);
    }

    public static void beklenmeyenHata(String message, Throwable error) {
        LOGGER.error("[HATA] " + message, error);
    }

    public static void kilitlenme(String message) {
        LOGGER.fatal("[EMERGENCY] SUNUCU KİLİTLENMESİ: " + message);
    }
}
