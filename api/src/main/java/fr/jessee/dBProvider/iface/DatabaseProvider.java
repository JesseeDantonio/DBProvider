package fr.jessee.dBProvider.iface;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.concurrent.CompletableFuture;

public interface DatabaseProvider {
    /**
     * Fournit une connexion à la base de données.
     * @return Connection SQL
     * @throws SQLException si la connexion échoue
     */
    Connection getConnection() throws SQLException;

    /**
     * Savoir si la connexion est active.
     * @return boolean
     */
    boolean isConnected();
}
