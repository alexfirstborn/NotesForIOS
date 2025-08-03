package com.myapp;

import com.codename1.ui.Form;
import com.codename1.ui.Label;
import com.codename1.ui.layouts.BoxLayout;

public class NotesForm extends Form {
    public NotesForm() {
        super("Заметки", BoxLayout.y());
        add(new Label("Это экран: Заметки"));
    }
}
