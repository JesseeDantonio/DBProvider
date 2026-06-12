package fr.jessee.dBProvider;

import fr.jessee.dBProvider.feature.ConfigFile;
import fr.jessee.dBProvider.feature.Credentials;
import fr.jessee.dBProvider.feature.HikariDatabaseProvider;
import fr.jessee.dBProvider.util.TypeDatabase;
import org.bukkit.Bukkit;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

public final class DBProvider extends JavaPlugin {

    private static Plugin instance;
    private static ConfigFile configFile;
    private static ConfigFile langFile;
    private static HikariDatabaseProvider hikariProvider;

    @Override
    public void onEnable() {
        // Plugin startup logic
        instance = this;
        saveDefaultConfig();
        configFile = new ConfigFile("config");
        langFile = new ConfigFile("lang");

        PluginCommand command = getCommand("dbprovider");

        if (command == null) {
            getLogger().severe("NullPointerException: Command 'dbprovider' not found.");
            Bukkit.getPluginManager().disablePlugin(this);
            return;
        }

        command.setExecutor(new fr.jessee.dBProvider.command.DBCommand());
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
        getServer().getServicesManager().unregisterAll(this);

        if (hikariProvider != null) {
            hikariProvider.shutdown();
        }
    }

    public static DBProvider getInstance() {
        if (instance == null) {
            throw new IllegalStateException("The DBProvider plugin is not yet initialized.");
        }
        return (DBProvider) instance;
    }

    public static ConfigFile getConfigFile() {
        return configFile;
    }

    public static ConfigFile getLangFile() {
        return langFile;
    }

    public static HikariDatabaseProvider getHikariProvider() {
        return hikariProvider;
    }

    public void reload() {
        if (getHikariProvider().isConnected()) {
            getHikariProvider().shutdown();
        }

        DBProvider.getConfigFile().reload();
        DBProvider.getLangFile().reload();

        try {
            hikariProvider = new HikariDatabaseProvider(new Credentials(
                    configFile.getString("database.host"),
                    configFile.getString("database.username"),
                    configFile.getString("database.password"),
                    configFile.getString("database.name"),
                    configFile.getInt("database.port"),
                    TypeDatabase.POSTGRESQL
            ));

            DBProviderAPI.register(hikariProvider);
        } catch (Exception e) {
            getLogger().severe("Erreur lors de l'initialisation de la base de données." + e.getMessage());
            getServer().getPluginManager().disablePlugin(this);
        }
    }
}
