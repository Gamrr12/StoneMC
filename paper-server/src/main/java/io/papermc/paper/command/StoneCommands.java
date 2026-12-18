package io.papermc.paper.command;

import java.util.List;
import java.util.stream.Collectors;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;

public final class StoneCommands extends Command {

    public StoneCommands(String name) {
        super(name);
        this.description = "StoneMC Türkçe komutları";
        this.usageMessage = "/" + name;

        switch (name) {
            case "yardım" -> this.setAliases(List.of("yardim"));
            case "sürüm" -> this.setAliases(List.of("surum"));
            case "durdur" -> this.setPermission("bukkit.command.stop");
        }
    }

    @Override
    public boolean execute(CommandSender sender, String alias, String[] args) {
        if (!this.testPermission(sender)) {
            return true;
        }

        switch (this.getName()) {
            case "yardım" -> {
                sender.sendMessage("§6§lStoneMC §7- Türkçe Komutlar");
                sender.sendMessage("§e/durum §7- Sunucu TPS bilgisi");
                sender.sendMessage("§e/oyuncular §7- Çevrimiçi oyuncular");
                sender.sendMessage("§e/sürüm §7- Sunucu sürümü");
                sender.sendMessage("§e/durdur §7- Sunucuyu güvenli kapat");
            }
            case "oyuncular" -> {
                String players = Bukkit.getOnlinePlayers().stream()
                    .map(player -> player.getName())
                    .collect(Collectors.joining(", "));

                sender.sendMessage("§6Çevrimiçi oyuncular: §e"
                    + Bukkit.getOnlinePlayers().size()
                    + "/" + Bukkit.getMaxPlayers());

                sender.sendMessage(players.isEmpty()
                    ? "§7Şu anda çevrimiçi oyuncu yok."
                    : "§f" + players);
            }
            case "sürüm" -> {
                sender.sendMessage("§6StoneMC sunucu sürümü:");
                sender.sendMessage("§f" + Bukkit.getVersion());
            }
            case "durdur" -> {
                sender.sendMessage("§cStoneMC güvenli şekilde kapatılıyor...");
                Bukkit.shutdown();
            }
            default -> sender.sendMessage("§cBilinmeyen StoneMC komutu.");
        }

        return true;
    }
}
