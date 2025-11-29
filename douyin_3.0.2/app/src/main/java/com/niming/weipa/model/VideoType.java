package com.niming.weipa.model;

import java.io.Serializable;

/* loaded from: classes2.dex */
public class VideoType implements Serializable {

    /* renamed from: id */
    private String f27066id;
    private boolean isSelect;
    private String title;

    public boolean isSelect() {
        return this.isSelect;
    }

    public void setSelect(boolean z) {
        this.isSelect = z;
    }

    public String getId() {
        return this.f27066id;
    }

    public void setId(String str) {
        this.f27066id = str;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}
