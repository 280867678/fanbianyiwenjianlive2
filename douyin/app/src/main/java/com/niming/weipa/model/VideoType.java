package com.niming.weipa.model;

import java.io.Serializable;

/* loaded from: classes2.dex */
public class VideoType implements Serializable {
    private String id;
    private boolean isSelect;
    private String title;

    public String getId() {
        return this.id;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean isSelect() {
        return this.isSelect;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setSelect(boolean z) {
        this.isSelect = z;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}
