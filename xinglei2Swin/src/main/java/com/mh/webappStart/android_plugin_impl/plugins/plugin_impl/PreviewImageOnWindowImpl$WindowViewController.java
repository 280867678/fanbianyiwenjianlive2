package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import android.view.View;
import android.view.WindowManager;

public class PreviewImageOnWindowImpl$WindowViewController {
    private WindowManager mWindowManager;
    private View view;

    public PreviewImageOnWindowImpl$WindowViewController(WindowManager windowManager, View view) {
        this.mWindowManager = windowManager;
        this.view = view;
    }

    public void remove() {
        this.mWindowManager.removeView(this.view);
    }
}
