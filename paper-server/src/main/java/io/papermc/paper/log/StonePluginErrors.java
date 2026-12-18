package io.papermc.paper.log;

import org.bukkit.plugin.Plugin;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.Instant;

public final class StonePluginErrors {

    private static final Path LOG_FILE =
        Path.of("logs", "stonemc-plugins.log");

    private StonePluginErrors() {}

    public static synchronized void kaydet(
        String message,
        Throwable error,
        Plugin plugin
    ) {
        String pluginName = plugin == null
            ? "Bilinmeyen eklenti"
            : plugin.getName();

        StringWriter stackTrace = new StringWriter();

        if (error != null) {
            error.printStackTrace(new PrintWriter(stackTrace));
        }

        String report = """

            ========================================
            STONEMC EKLENTİ HATA RAPORU
            ========================================
            Tarih: %s
            Eklenti: %s
            Hata türü: %s
            Hata mesajı: %s
            Paper açıklaması: %s

            HATA DETAYLARI:
            %s
            ========================================
            """.formatted(
                Instant.now(),
                pluginName,
                error == null ? "Bilinmiyor" : error.getClass().getName(),
                error == null ? "Ayrıntı yok" : String.valueOf(error.getMessage()),
                message,
                stackTrace
            );

        try {
            Files.createDirectories(LOG_FILE.getParent());

            Files.writeString(
                LOG_FILE,
                report,
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND
            );

            StoneLogger.uyari(
                "Eklenti hatası yakalandı: " + pluginName
                + " | Ayrıntılar: logs/stonemc-plugins.log"
            );

        } catch (IOException writeError) {
            StoneEmergency.beklenmeyenHata(
                "Eklenti hata raporu dosyaya yazılamadı.",
                writeError
            );
        }
    }
}
