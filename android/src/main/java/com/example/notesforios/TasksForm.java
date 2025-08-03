package com.myapp;

import com.codename1.ui.Form;
import com.codename1.ui.Label;
import com.codename1.ui.layouts.BoxLayout;

public class TasksForm extends Form {
    public TasksForm() {
        super("Задачи", BoxLayout.y());
        add(new Label("Это экран: Задачи"));
    }
}
