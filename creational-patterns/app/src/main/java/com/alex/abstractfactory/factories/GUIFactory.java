package com.alex.abstractfactory.factories;

import com.alex.abstractfactory.buttons.Button;
import com.alex.abstractfactory.checkboxes.Checkbox;

public interface GUIFactory {
    Button createButton();
    Checkbox createCheckbox();
}