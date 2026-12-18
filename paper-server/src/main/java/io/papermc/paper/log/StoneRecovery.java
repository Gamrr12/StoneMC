package io.papermc.paper.log;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public final class StoneRecovery {

    private static final Path SESSION_FILE = Path.of("stonemc-session.dat");

    private StoneRecovery() {}

    public static void begin() {
        try {
            if (Files.exists(SESSION_FILE)) {
                String previous = Files.readString(SESSION_FILE, StandardCharsets.UTF_8).trim();

                if ("RUNNING".equals(previous)) {
                    StoneLogger.uyari("Önceki oturum düzgün kapatılmamış olabilir!");
                } else {
                    StoneLogger.bilgi("Önceki oturum temiz kapatılmış.");
                }
            } else {
                StoneLogger.bilgi("İlk StoneMC oturumu veya önceki kayıt bulunamadı.");
            }

            Files.writeString(
                SESSION_FILE, "RUNNING", StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING,
                StandardOpenOption.WRITE
            );
        } catch (IOException e) {
            StoneEmergency.beklenmeyenHata("Oturum başlangıç kaydı yazılamadı.", e);
        }
    }

    public static void markClean() {
        try {
            Files.writeString(
                SESSION_FILE, "CLEAN", StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING,
                StandardOpenOption.WRITE
            );
            StoneLogger.bilgi("Oturum kapanışı doğrulandı ve kaydedildi.");
        } catch (IOException e) {
            StoneEmergency.beklenmeyenHata("Temiz kapanış kaydı yazılamadı.", e);
        }
    }
}
