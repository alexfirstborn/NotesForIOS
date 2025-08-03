package com.myapp;

import com.codename1.ui.Form;
import com.codename1.ui.Toolbar;
import com.codename1.ui.layouts.BoxLayout;
import com.codename1.ui.util.UITimer;
import com.codename1.ui.Display;

public class Main {
    public void init(Object context) {
        Toolbar.setGlobalToolbar(true);
    }

    public void start() {
        if (Display.getInstance().getCurrent() != null) {
            Display.getInstance().getCurrent().show();
            return;
        }
        new HomeForm().show();
    }

    public void stop() {}

    public void destroy() {}
}
