package fr.jessee.dBProvider.feature;

import org.jetbrains.annotations.NotNull;

public class Credentials {
    private final String HOST;
    private final String USER;
    private final String PASS;
    private final String DB_NAME;
    private final int PORT;
    private final String TYPE;

    public Credentials(
            @NotNull final String HOST,
            @NotNull final String USER,
            @NotNull final String PASS,
            @NotNull final String DB_NAME,
            final int PORT,
            @NotNull final String TYPE) {

        this.HOST = HOST;
        this.USER = USER;
        this.PASS = PASS;
        this.DB_NAME = DB_NAME;
        this.PORT = PORT;
        this.TYPE = TYPE;
    }

    public String toURI() {

        return "jdbc:" + this.TYPE + "://" +
                this.HOST +
                ":" +
                this.PORT +
                "/" +
                this.DB_NAME;
    }

    public String getUSER() {
        return USER;
    }

    public String getPASS() {
        return PASS;
    }

    public String getTYPE() {
        return TYPE;
    }
}
