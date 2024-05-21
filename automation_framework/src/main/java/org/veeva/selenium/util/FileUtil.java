package org.veeva.selenium.util;

import io.qameta.allure.Attachment;
import org.apache.log4j.Logger;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;

/**
 * Author: Ravi Alane
 * Date:21/05/24
 */
public class FileUtil {

    public static Logger logger = Logger.getLogger(FileUtil.class);

    /**
     * generating unique file name with testName and current date&time
     * @param testName
     * @return
     */
    public static String generateNameForFileOrScreenshot(String testName){

        logger.info("Getting current date and time");
        Calendar cal = new GregorianCalendar();
        int month = cal.get(Calendar.MONTH);
        int year = cal.get(Calendar.YEAR);
        int sec = cal.get(Calendar.SECOND);
        int min = cal.get(Calendar.MINUTE);
        int date = cal.get(Calendar.DATE);
        int day = cal.get(Calendar.HOUR_OF_DAY);

        logger.info("Create unique screenshot file with: test name, current date and time");
        String destFile = System.getProperty("user.dir") +
                File.separator + "screenshots" + File.separator + testName +
                "_" + year + date + (month+1) + "_" + day + ":" + min + ":" + sec + ".png";

        return destFile;
    }

    /**
     * Method to write list of Strings to a File
     *
     * @param filePath
     * @param list
     * @return
     * @throws IOException
     */
    public static File writeListToFile(String filePath, List<String> list) throws IOException {
        File file = new File(filePath);
        FileWriter fileWriter = new FileWriter(filePath);
        for (String s : list) {
            fileWriter.write(s + System.lineSeparator());
        }
        fileWriter.close();
        return file;
    }

}
