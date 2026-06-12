package fr.jessee.dBProvider.command;

import fr.jessee.dBProvider.DBProvider;
import fr.jessee.dBProvider.util.SubCommand;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;
import org.reflections.Reflections;
import org.reflections.scanners.Scanners;

import java.lang.reflect.Modifier;
import java.util.*;

public class DBCommand implements CommandExecutor {
    private final Map<String, SubCommand> subCommands = new HashMap<>();

    public DBCommand() {
        // Scan le package des sous-commandes
        Reflections reflections = new Reflections(
                "fr.jessee.dBProvider.command.sub",
                Scanners.SubTypes
        );
        Set<Class<? extends SubCommand>> commandClasses = reflections.getSubTypesOf(SubCommand.class);

        for (Class<? extends SubCommand> cmdClass : commandClasses) {
            try {
                // ⚠️ Ignore les classes abstraites ou interfaces
                if (Modifier.isAbstract(cmdClass.getModifiers()) || Modifier.isInterface(cmdClass.getModifiers())) {
                    continue;
                }

                SubCommand sub = cmdClass.getDeclaredConstructor().newInstance();
                subCommands.put(sub.getName().toLowerCase(), sub);
                for (String alias : sub.getAliases()) {
                    subCommands.put(alias.toLowerCase(), sub);
                }
            } catch (Exception e) {
                DBProvider.getInstance().getLogger().warning("Unable to instantiate the subcommand: " + cmdClass.getName());
                DBProvider.getInstance().getLogger().severe(e.getMessage());
            }
        }
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, String @NonNull [] args) {
        if (sender instanceof Player p) {
            if (args.length == 0) {
                subCommands.get("help").executePlayer(sender, args);
                return true;
            }

            SubCommand sub = subCommands.get(args[0].toLowerCase());
            if (sub == null) {
                p.sendMessage(DBProvider.getLangFile().getString("unknown_subcommand"));
                return true;
            }
            sub.executePlayer(sender, Arrays.copyOfRange(args, 1, args.length));
        } else {
            if (args.length == 0) {
                subCommands.get("help").executeConsole(sender, args);
                return true;
            }

            SubCommand sub = subCommands.get(args[0].toLowerCase());
            if (sub == null) {
                Bukkit.getConsoleSender().sendMessage(DBProvider.getLangFile().getString("unknown_subcommand"));
                return true;
            }
            sub.executeConsole(sender, Arrays.copyOfRange(args, 1, args.length));
        }

        return true;
    }
}

