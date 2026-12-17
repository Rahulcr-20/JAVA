class SystemSettings {
    public static final String applicationName;
    public static final String version;
    public static final int maxUserSessions;

    static {
        applicationName = "Student Portal";
        version = "2.1";
        maxUserSessions = 500;
    }

    public static void displayConfiguration() {
        System.out.println("Application Name: " + applicationName);
        System.out.println("Version: " + version);
        System.out.println("Maximum User Sessions: " + maxUserSessions);
    }

    public static boolean supportsVersion(String requestedVersion) {
        return version.equals(requestedVersion);
    }
}

public class ConfigurationDemo {
    public static void main(String[] args) {
        SystemSettings.displayConfiguration();

        String requestedVersion = "2.1";

        if (SystemSettings.supportsVersion(requestedVersion)) {
            System.out.println("Version " + requestedVersion + " is supported.");
        } else {
            System.out.println("Version " + requestedVersion + " is not supported.");
        }
    }
}