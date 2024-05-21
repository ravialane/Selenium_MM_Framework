package org.veeva.selenium.util;

import org.openqa.selenium.JavascriptExecutor;

/**
 * Author: Ravi Alane
 * Date:21/05/24
 */
public class JavaScriptUtil {

    /**
     * Method to scroll-down to bottom of the page
     * @param js
     */
    public static void scrollDownPageJs(JavascriptExecutor js){
        try {
            long lastHeight=((Number)js.executeScript("return document.body.scrollHeight")).longValue();
            while (true) {
                js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
                Thread.sleep(5000);

                long newHeight = ((Number)js.executeScript("return document.body.scrollHeight")).longValue();
                if (newHeight == lastHeight) {
                    break;
                }
                lastHeight = newHeight;
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
