package com.myapp;

import com.codename1.ui.*;
import com.codename1.ui.layouts.*;
import com.codename1.ui.util.Resources;

public class HomeForm extends Form {
    public HomeForm() {
        super("Главная", new BorderLayout());

        Container categories = new Container(new GridLayout(2, 2, 10, 10));
        categories.add(createCategoryButton("Здоровье", 0xFF6F61, () -> new HealthForm().show()));
        categories.add(createCategoryButton("Финансы", 0x6B5B95, () -> new FinanceForm().show()));
        categories.add(createCategoryButton("Заметки", 0x88B04B, () -> new NotesForm().show()));
        categories.add(createCategoryButton("Задачи", 0xF7CAC9, () -> new TasksForm().show()));

        add(BorderLayout.CENTER, categories);

        Container bottomBar = new Container(new GridLayout(1, 5));
        bottomBar.add(createNavButton("Зд", () -> new HealthForm().show()));
        bottomBar.add(createNavButton("Фи", () -> new FinanceForm().show()));
        bottomBar.add(createNavButton("За", () -> new NotesForm().show()));
        bottomBar.add(createNavButton("Де", () -> new TasksForm().show()));
        bottomBar.add(createNavButton("Ещё", () -> new MoreForm().show()));

        add(BorderLayout.SOUTH, bottomBar);
    }

    private Button createCategoryButton(String title, int color, Runnable action) {
        Button btn = new Button(title);
        btn.getAllStyles().setBgColor(color);
        btn.getAllStyles().setBgTransparency(255);
        btn.addActionListener(e -> action.run());
        return btn;
    }

    private Button createNavButton(String label, Runnable action) {
        Button btn = new Button(label);
        btn.addActionListener(e -> action.run());
        return btn;
    }
}
