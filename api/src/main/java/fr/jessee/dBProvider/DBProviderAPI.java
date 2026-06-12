package fr.jessee.dBProvider;

import fr.jessee.dBProvider.iface.DatabaseProvider;

public class DBProviderAPI {
    private static DatabaseProvider provider = null;

    public static DatabaseProvider get() {
        if (provider == null) {
            throw new IllegalStateException("L'interface DatabaseProvider n'est pas encore chargée !");
        }
        return provider;
    }

    public static void register(DatabaseProvider provider) {
        DBProviderAPI.provider = provider;
    }

    private DBProviderAPI() {}
}
