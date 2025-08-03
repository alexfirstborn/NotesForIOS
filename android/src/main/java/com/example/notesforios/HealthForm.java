package com.myapp;

import com.codename1.ui.Form;
import com.codename1.ui.Label;
import com.codename1.ui.layouts.BoxLayout;

public class HealthForm extends Form {
    public HealthForm() {
        super("Здоровье", BoxLayout.y());
        add(new Label("Это экран: Здоровье"));
    }
}
