package com.alex.abstractfactory.factories;

import com.alex.abstractfactory.buttons.Button;
import com.alex.abstractfactory.buttons.WindowsButton;
import com.alex.abstractfactory.checkboxes.Checkbox;
import com.alex.abstractfactory.checkboxes.WindowsCheckbox;

public class WindowsFactory implements GUIFactory {

    @Override
    public Button createButton() {
        return new WindowsButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new WindowsCheckbox();
    }
}