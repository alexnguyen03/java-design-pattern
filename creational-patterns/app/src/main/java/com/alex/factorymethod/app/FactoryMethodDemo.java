package com.alex.factorymethod.app;

import com.alex.factorymethod.factory.Dialog;
import com.alex.factorymethod.factory.HtmlDialog;
import com.alex.factorymethod.factory.WindowsDialog;

public class FactoryMethodDemo {
    private static Dialog dialog;

    public void run() {
        System.err.println("\n==============Factory method Pattern==============\n");
        configure();
        runBusinessLogic();
        System.err.println("\n==============End Factory method Pattern==============\n");

        /**
         * The concrete factory is usually chosen depending on configuration or
         * environment options.
         */
    }

    public static void configure() {
        if (System.getProperty("os.name").equals("Windows 10")) {
            dialog = new WindowsDialog();
        } else {
            dialog = new HtmlDialog();
        }
    }

    /**
     * All of the client code should work with factories and products through
     * abstract interfaces. This way it does not care which factory it works
     * with and what kind of product it returns.
     */
    public static void runBusinessLogic() {
        dialog.renderWindow();
    }
}
