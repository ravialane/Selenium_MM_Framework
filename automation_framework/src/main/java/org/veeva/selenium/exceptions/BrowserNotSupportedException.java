package org.veeva.selenium.exceptions;


/**
 * Author: Ravi Alane
 * Date:21/05/24
 *
 * CustomException class to throw Browser not supported exception.
 *  Scenario: To handle run config browser value which is not supported bu current framework
 */
public class BrowserNotSupportedException extends RuntimeException{

    public BrowserNotSupportedException(){
        super("Provided browser not supperted at present");
    }

    public BrowserNotSupportedException(String msg){
        super(msg);
    }
}
