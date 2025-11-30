package com.alex.abstractfactory.factories;

import com.alex.abstractfactory.buttons.Button;
import com.alex.abstractfactory.buttons.MacOSButton;
import com.alex.abstractfactory.checkboxes.Checkbox;
import com.alex.abstractfactory.checkboxes.MacOSCheckbox;

public class MacOSFactory implements GUIFactory {

    @Override
    public Button createButton() {
        return new MacOSButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new MacOSCheckbox();
    }
}