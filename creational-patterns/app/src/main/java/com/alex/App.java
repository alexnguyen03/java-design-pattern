package com.alex;

import com.alex.abstractfactory.app.AbstractFactoryDemo;
import com.alex.builder.app.BuilderDemo;
import com.alex.factorymethod.app.FactoryMethodDemo;
import com.alex.factorymethod.factory.Dialog;
import com.alex.factorymethod.factory.HtmlDialog;
import com.alex.factorymethod.factory.WindowsDialog;
import com.alex.prototype.app.PrototypeDemo;
import com.alex.singleton.SingletonDemo;

public class App {
    private static Dialog dialog;

    public static void main(String[] args) {
        // test abstract factory pattern
        AbstractFactoryDemo app = AbstractFactoryDemo.configureApplication();
        // app.paint();

        BuilderDemo builderDemo = new BuilderDemo();
        // builderDemo.run();

        FactoryMethodDemo factoryMethodDemo = new FactoryMethodDemo();
        // factoryMethodDemo.run();

        // test prototype pattern
        PrototypeDemo prototypeDemo = new PrototypeDemo();
        // prototypeDemo.run();

        SingletonDemo singletonSingleThreadDemo = new SingletonDemo();
        singletonSingleThreadDemo.run();
        singletonSingleThreadDemo.runMultiThread();
    }

    static void configure() {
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
    static void runBusinessLogic() {
        dialog.renderWindow();
    }
}
