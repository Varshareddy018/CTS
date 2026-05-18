package utilities;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

    private Properties prop;

    public ConfigReader() {
        try {
            FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
            prop = new Properties();
            prop.load(fis);
        } catch (Exception e) {
            System.out.println("Error loading config file");
            e.printStackTrace();
        }
    }

    public String getUrl() { return prop.getProperty("baseUrl"); }
    public String getBrowser() { return prop.getProperty("browser"); }
    public String getScreenshotPath() { return prop.getProperty("screenshotPath"); }

    public String getDestination() { return prop.getProperty("destination"); }
    public String getInvalidDestination() { return prop.getProperty("invalidDestination"); }

    public String getFirstName() { return prop.getProperty("firstName"); }
    public String getLastName() { return prop.getProperty("lastName"); }
    public String getEmail() { return prop.getProperty("email"); }
    public String getPhone() { return prop.getProperty("phone"); }

    public String getAltFirstName() { return prop.getProperty("altFirstName"); }
    public String getAltLastName() { return prop.getProperty("altLastName"); }
    public String getAltEmail() { return prop.getProperty("altEmail"); }
    public String getAltPhone() { return prop.getProperty("altPhone"); }
}