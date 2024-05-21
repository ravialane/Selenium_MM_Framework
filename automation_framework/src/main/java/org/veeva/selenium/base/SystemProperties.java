package org.veeva.selenium.base;


/**
 * Author: Ravi Alane
 * Date:20/05/24
 *
 * Setting up all required run configuration properties.
 *      Priority from System.Property values, if not present assigning default values
 */
public class SystemProperties {

    public static final String env = System.getProperty("env") !=null ? System.getProperty("env"): "stg";
    public static final String browser = System.getProperty("browser") !=null ? System.getProperty("browser"): "chrome";

    public static final String target = System.getProperty("target") !=null ? System.getProperty("target"): "LOCAL";
    public static final String grid_url = System.getProperty("grid_url") != null ? System.getProperty("grid_url"): "http://localhost:4444/wd/hub";
    public static final String log_file = System.getProperty("user.dir") + "/src/main/resources/logs/logs.log";

}
