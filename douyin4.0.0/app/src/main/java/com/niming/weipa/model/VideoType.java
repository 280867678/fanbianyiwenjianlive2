package com.niming.weipa.model;

import java.io.Serializable;

/* loaded from: classes2.dex */
public class VideoType implements Serializable {

    /* renamed from: id */
    private String f29342id;
    private boolean isSelect;
    private String title;

    public boolean isSelect() {
        return this.isSelect;
    }

    public void setSelect(boolean z) {
        this.isSelect = z;
    }

    public String getId() {
        return this.f29342id;
    }

    public void setId(String str) {
        this.f29342id = str;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}
