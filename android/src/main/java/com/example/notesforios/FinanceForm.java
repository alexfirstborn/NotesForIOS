package com.myapp;

import com.codename1.ui.Form;
import com.codename1.ui.Label;
import com.codename1.ui.layouts.BoxLayout;

public class FinanceForm extends Form {
    public FinanceForm() {
        super("Финансы", BoxLayout.y());
        add(new Label("Это экран: Финансы"));
    }
}
