package com.tomatolive.library.ui.view.sticker.core;

import android.text.TextUtils;

/* loaded from: classes2.dex */
public class IMGText {
    private int color;
    private String id;
    private String text;

    public IMGText(String str, int i) {
        this.color = -1;
        this.text = str;
        this.color = i;
    }

    public int getColor() {
        return this.color;
    }

    public String getId() {
        return this.id;
    }

    public String getText() {
        return this.text;
    }

    public boolean isEmpty() {
        return TextUtils.isEmpty(this.text);
    }

    public int length() {
        if (isEmpty()) {
            return 0;
        }
        return this.text.length();
    }

    public void setColor(int i) {
        this.color = i;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setText(String str) {
        this.text = str;
    }

    public String toString() {
        return "IMGText{text='" + this.text + "', color=" + this.color + '}';
    }

    public IMGText(String str, String str2, int i) {
        this.color = -1;
        this.id = str;
        this.text = str2;
        this.color = i;
    }
}
