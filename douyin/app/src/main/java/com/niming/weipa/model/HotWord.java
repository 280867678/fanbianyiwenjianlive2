package com.niming.weipa.model;

import java.io.Serializable;

/* loaded from: classes2.dex */
public class HotWord implements Serializable {
    private String id;
    private String title;

    public String getId() {
        return this.id;
    }

    public String getTitle() {
        return this.title;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}
