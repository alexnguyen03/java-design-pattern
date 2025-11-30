package com.alex.factorymethod.factory;

import com.alex.factorymethod.buttons.Button;
import com.alex.factorymethod.buttons.HtmlButton;

public class HtmlDialog extends Dialog {

    @Override
    public Button createButton() {
        return new HtmlButton();
    }
}