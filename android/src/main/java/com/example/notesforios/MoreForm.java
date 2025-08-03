package com.myapp;

import com.codename1.ui.Form;
import com.codename1.ui.Label;
import com.codename1.ui.layouts.BoxLayout;

public class MoreForm extends Form {
    public MoreForm() {
        super("Ещё", BoxLayout.y());
        add(new Label("Это экран: Ещё"));
    }
}
