package org.bukkit.craftbukkit.util;

import io.papermc.paper.log.LoggerShutdown;
import io.papermc.paper.log.StoneLogger;
import io.papermc.paper.log.StoneRecovery;
import io.papermc.paper.log.StoneEmergency;
import net.minecraft.server.MinecraftServer;

public class ServerShutdownThread extends Thread {
    private final MinecraftServer server;

    public ServerShutdownThread(MinecraftServer server) {
        this.server = server;
    }

    @Override
    public void run() {
        try {
            StoneLogger.bilgi("StoneMC güvenli şekilde kapatılıyor...");
            // Paper start - try to shutdown on main
            server.safeShutdown(false, false);
            for (int i = 1000; i > 0 && !server.hasStopped(); i -= 100) {
                Thread.sleep(100);
            }
            if (server.hasStopped()) {
                while (!server.hasFullyShutdown) Thread.sleep(1000);
                StoneRecovery.markClean();
                StoneLogger.bilgi("StoneMC başarıyla kapatıldı.");
                return;
            }
            // Looks stalled, close async
            StoneEmergency.emergency("Güvenli kapanış zamanında tamamlanamadı. Kurtarma devreye giriyor.");
            server.forceTicks = true;
            this.server.close();
            while (!server.hasFullyShutdown) Thread.sleep(1000);
            StoneRecovery.markClean();
            StoneLogger.bilgi("StoneMC kurtarma sonrasında kapatıldı.");
        } catch (InterruptedException e) {
            StoneEmergency.beklenmeyenHata("Kapanış işlemi kesintiye uğradı.", e);
            e.printStackTrace();
            // Paper end
        } finally {
            LoggerShutdown.shutdownLogging();
        }
    }
}
