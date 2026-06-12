package fr.jessee.dBProvider.feature;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import fr.jessee.dBProvider.iface.DatabaseProvider;

import java.sql.Connection;
import java.sql.SQLException;

import static fr.jessee.dBProvider.DBProvider.getConfigFile;

public class HikariDatabaseProvider implements DatabaseProvider {
    private final HikariDataSource dataSource;

    public HikariDatabaseProvider(Credentials credentials) {
        HikariConfig config = new HikariConfig();

        config.setJdbcUrl(credentials.toURI());
        config.setUsername(credentials.getUSER());
        config.setPassword(credentials.getPASS());
        config.setMaximumPoolSize(getConfigFile().getInt("max-pool-size"));

        // Optimisations
        config.addDataSourceProperty("cachePrepStmts", "true");
        config.addDataSourceProperty("prepStmtCacheSize", "250");
        config.addDataSourceProperty("prepStmtCacheSqlLimit", "2048");

        this.dataSource = new HikariDataSource(config);
    }

    @Override
    public Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }

    @Override
    public boolean isConnected() {
        return !dataSource.isClosed();
    }

    public void shutdown() {
        if (dataSource != null && !dataSource.isClosed()) {
            dataSource.close();
        }
    }
}
