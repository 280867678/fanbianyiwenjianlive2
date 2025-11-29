package com.slzhibo.library.p095ui.view.sticker.core;

import android.text.TextUtils;

/* renamed from: com.slzhibo.library.ui.view.sticker.core.IMGText */
public class IMGText {
    private int color = -1;
    private String text;

    public IMGText(String str, int i) {
        this.text = str;
        this.color = i;
    }

    public String getText() {
        return this.text;
    }

    public int getColor() {
        return this.color;
    }

    public boolean isEmpty() {
        return TextUtils.isEmpty(this.text);
    }

    public String toString() {
        return "IMGText{text='" + this.text + '\'' + ", color=" + this.color + '}';
    }
}
