package com.limit.cache.bean;

import java.io.Serializable;

/* loaded from: classes.dex */
public class RechargeCopyOtherItemEntity implements Serializable {
    private boolean isChecked;
    private String name;

    /* renamed from: qq */
    private String f23116qq;
    private String title;
    private String weixin;

    public String getName() {
        return this.name;
    }

    public String getQq() {
        return this.f23116qq;
    }

    public String getTitle() {
        return this.title;
    }

    public String getWeixin() {
        return this.weixin;
    }

    public boolean isChecked() {
        return this.isChecked;
    }

    public void setChecked(boolean z) {
        this.isChecked = z;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setQq(String str) {
        this.f23116qq = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setWeixin(String str) {
        this.weixin = str;
    }
}
