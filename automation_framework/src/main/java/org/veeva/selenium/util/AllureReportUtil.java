package org.veeva.selenium.util;

import io.qameta.allure.Allure;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;

/**
 * Author: Ravi Alane
 * Date:21/05/24
 */
public class AllureReportUtil {

    /**
     * Method to attach file to Allure report
     * @param attachmentName
     * @param file
     * @throws IOException
     */
    public static void attachFileToTheReport(String attachmentName, File file) throws IOException {
        Allure.addAttachment(attachmentName, FileUtils.openInputStream(file));
    }

}
