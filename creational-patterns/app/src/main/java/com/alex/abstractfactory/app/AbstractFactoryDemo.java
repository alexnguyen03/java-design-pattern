package com.alex.abstractfactory.app;

import com.alex.abstractfactory.buttons.Button;
import com.alex.abstractfactory.checkboxes.Checkbox;
import com.alex.abstractfactory.factories.GUIFactory;
import com.alex.abstractfactory.factories.MacOSFactory;
import com.alex.abstractfactory.factories.WindowsFactory;

public class AbstractFactoryDemo {
    private Button button;
    private Checkbox checkbox;

    public AbstractFactoryDemo(GUIFactory factory) {
        button = factory.createButton();
        checkbox = factory.createCheckbox();
    }

    public void paint() {
        button.paint();
        checkbox.paint();
    }

    public static AbstractFactoryDemo configureApplication() {
        AbstractFactoryDemo app;
        GUIFactory factory;
        String osName = System.getProperty("os.name").toLowerCase();
        if (osName.contains("mac")) {
            factory = new MacOSFactory();
        } else {
            factory = new WindowsFactory();
        }
        app = new AbstractFactoryDemo(factory);
        return app;
    }
}