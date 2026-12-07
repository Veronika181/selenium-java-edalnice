package cz.veronika.edalnice.config;

/** Nastavení testů ze system properties (viz pom.xml), s rozumnými výchozími hodnotami. */
public final class Config {

    private Config() {
    }

    public static String baseUrl() {
        return System.getProperty("baseUrl", "https://edalnice.gov.cz");
    }

    public static String browser() {
        return System.getProperty("browser", "chrome").toLowerCase();
    }

    public static boolean headless() {
        return Boolean.parseBoolean(System.getProperty("headless", "true"));
    }

    /** Adresa Selenium Gridu, např. http://localhost:4444. Prázdná = prohlížeč běží lokálně. */
    public static String gridUrl() {
        return System.getProperty("gridUrl", "").trim();
    }
}
