/* PawPrintProvider.java
change this 
*/
package dev.rootkitten;

public class PawPrintProvider {
    private static PawPrint pawPrint;

    public static PawPrint get() { // get the 
        if (pawPrint == null) {
            PawPrintConfig config = new PawPrintConfig();

            config.setDatabaseUrl("jdbc:postgresql://localhost:5432/pawprint");
            config.setDatabaseUsername("postgres");
            config.setDatabasePassword("YOUR_POSTGRES_PASSWORD_HERE");

            config.setJwtSecret("change-this-secret-change-this-secret-change-this-secret");
            config.setJwtExpirationMinutes(60);

            pawPrint = new PawPrint(config);
        }

        return pawPrint;
    }
}