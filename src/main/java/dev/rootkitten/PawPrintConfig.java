/* PawPrintConfig.java
this class is responsible for holding configuration settings for the pawprint system. it includes database connection details, JWT secret and expiration settings, and the name of the accounts table in the database. this allows for easy configuration of the system without needing to hardcode values throughout the codebase. users of the pawprint library can create an instance of this class, set their desired configuration values, and pass it to the pawprint constructor when initializing the system. 
*/
package dev.rootkitten;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PawPrintConfig {
    private String databaseUrl;
    private String databaseUsername;
    private String databasePassword;
    private String accountTableName;
    private String jwtSecret;
    private int jwtExpirationMinutes;

    public PawPrintConfig() { // constructor for PawPrintConfig
        this.databaseUrl = "jdbc:postgresql://localhost:5432/pawprint";
        this.databaseUsername = "postgres";
        this.databasePassword = "";
        this.accountTableName = "accounts";
        this.jwtSecret = "change-this-secret-change-this-secret-change-this-secret";
        this.jwtExpirationMinutes = 60;
    }

    public static PawPrintConfig loadFromProperties(String filePath) throws IOException { // method to load configuration from a properties file
        Properties props = new Properties();
        try (FileInputStream fis = new FileInputStream(filePath)) {
            props.load(fis);
        }

        PawPrintConfig config = new PawPrintConfig();
        if (props.containsKey("databaseUrl")) config.setDatabaseUrl(props.getProperty("databaseUrl"));
        if (props.containsKey("databaseUsername")) config.setDatabaseUsername(props.getProperty("databaseUsername"));
        if (props.containsKey("databasePassword")) config.setDatabasePassword(props.getProperty("databasePassword"));
        if (props.containsKey("accountTableName")) config.setAccountTableName(props.getProperty("accountTableName"));
        if (props.containsKey("jwtSecret")) config.setJwtSecret(props.getProperty("jwtSecret"));
        if (props.containsKey("jwtExpirationMinutes")) config.setJwtExpirationMinutes(Integer.parseInt(props.getProperty("jwtExpirationMinutes")));
        return config;
    }

    public String getJwtSecret() { // get the jwtsecret
        return jwtSecret;
    }

    public void setJwtSecret(String jwtSecret) { // set the jwtsecret
        this.jwtSecret = jwtSecret;
    }

    public int getJwtExpirationMinutes() { // get the jwtexpirationminutes
        return jwtExpirationMinutes;
    }

    public void setJwtExpirationMinutes(int jwtExpirationMinutes) { // set the jwtexpirationminutes
        this.jwtExpirationMinutes = jwtExpirationMinutes;
    }
    public String getDatabaseUrl() { // get the databaseurl
        return databaseUrl;
    }

    public void setDatabaseUrl(String databaseUrl) { // set the databaseurl
        this.databaseUrl = databaseUrl;
    }

    public String getDatabaseUsername() { // get the databaseusername
        return databaseUsername;
    }

    public void setDatabaseUsername(String databaseUsername) { // set the databaseusername
        this.databaseUsername = databaseUsername;
    }

    public String getDatabasePassword() { // get the databasepassword
        return databasePassword;
    }

    public void setDatabasePassword(String databasePassword) { // set the databasepassword
        this.databasePassword = databasePassword;
    }

    public String getAccountTableName() { // get the accounttablename
        return accountTableName;
    }

    public void setAccountTableName(String accountTableName) { // set the accounttablename
        this.accountTableName = accountTableName;
    }
}