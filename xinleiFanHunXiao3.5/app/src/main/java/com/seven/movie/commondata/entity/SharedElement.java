package com.seven.movie.commondata.entity;

import android.view.View;

/* loaded from: classes10.dex */
public class SharedElement {
    private String targetName;
    private View view;

    public SharedElement(View view, String str) {
        this.view = view;
        this.targetName = str;
    }

    public View getView() {
        return this.view;
    }

    public void setView(View view) {
        this.view = view;
    }

    public String getTargetName() {
        return this.targetName;
    }

    public void setTargetName(String str) {
        this.targetName = str;
    }
}
