package com.one.tomato.entity;

import java.io.Serializable;

/* loaded from: classes.dex */
public class HtmlConfig implements Serializable {
    private boolean isDynamicTitle;
    private String title;
    private String url;
    private Class clazz = null;
    private boolean isPay = false;
    private boolean isInstallPay = false;

    public Class getClazz() {
        return this.clazz;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean isDynamicTitle() {
        return this.isDynamicTitle;
    }

    public boolean isInstallPay() {
        return this.isInstallPay;
    }

    public boolean isPay() {
        return this.isPay;
    }

    public void setClazz(Class cls) {
        this.clazz = cls;
    }

    public void setDynamicTitle(boolean z) {
        this.isDynamicTitle = z;
    }

    public void setInstallPay(boolean z) {
        this.isInstallPay = z;
    }

    public void setPay(boolean z) {
        this.isPay = z;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
