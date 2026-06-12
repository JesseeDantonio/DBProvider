package fr.jessee.dBProvider.command.sub;

import fr.jessee.dBProvider.DBProvider;
import fr.jessee.dBProvider.util.AbstractSubCommand;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.List;

public class Reload extends AbstractSubCommand {
    @Override
    public String getName() {
        return "reload";
    }
    @Override
    public List<String> getAliases() {
        return List.of("restart");
    }
    @Override
    public String getDescription() {
        return "Reload the plugin configuration";
    }
    @Override
    public String getUsage() {
        return "/dbprovider reload";
    }
    @Override
    public String getPermission() {
        return "db.reload";
    }

    @Override
    public void executePlayer(CommandSender sender, String[] args) {
        if (!(sender instanceof Player p)) return;
        if (!p.hasPermission(getPermission())) {
            p.sendMessage(DBProvider.getLangFile().getString("no_permission"));
            return;
        }

        DBProvider.getInstance().reload();
        p.sendMessage(DBProvider.getLangFile().getString("reload_success"));
    }

    @Override
    public void executeConsole(CommandSender sender, String[] args) {
        if (sender instanceof Player) return;

        DBProvider.getInstance().reload();
        sender.sendMessage(DBProvider.getLangFile().getString("reload_success"));
    }
}
