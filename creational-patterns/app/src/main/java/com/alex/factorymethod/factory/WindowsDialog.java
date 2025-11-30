package com.alex.factorymethod.factory;

import com.alex.factorymethod.buttons.Button;
import com.alex.factorymethod.buttons.WindowsButton;

public class WindowsDialog extends Dialog {

    @Override
    public Button createButton() {
        return new WindowsButton();
    }
}