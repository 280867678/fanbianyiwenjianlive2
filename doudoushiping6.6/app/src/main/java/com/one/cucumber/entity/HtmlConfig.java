package com.one.cucumber.entity;

import java.io.Serializable;

/* loaded from: classes4.dex */
public class HtmlConfig implements Serializable {
    private Class clazz = null;
    private boolean isDynamicTitle;
    private String title;
    private String url;

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public boolean isDynamicTitle() {
        return this.isDynamicTitle;
    }

    public void setDynamicTitle(boolean z) {
        this.isDynamicTitle = z;
    }

    public Class getClazz() {
        return this.clazz;
    }

    public void setClazz(Class cls) {
        this.clazz = cls;
    }
}
