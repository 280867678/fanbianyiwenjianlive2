package com.one.cucumber;

import java.io.Serializable;

/* loaded from: classes4.dex */
public class ChannelRecommendBean implements Serializable {
    private String cover;

    /* renamed from: id */
    private int f27747id;
    private String intro;
    private int navCls;
    private String navName;

    public String getCover() {
        return this.cover;
    }

    public void setCover(String str) {
        this.cover = str;
    }

    public int getNavCls() {
        return this.navCls;
    }

    public void setNavCls(int i) {
        this.navCls = i;
    }

    public String getIntro() {
        return this.intro;
    }

    public void setIntro(String str) {
        this.intro = str;
    }

    public String getNavName() {
        return this.navName;
    }

    public void setNavName(String str) {
        this.navName = str;
    }

    public int getId() {
        return this.f27747id;
    }

    public void setId(int i) {
        this.f27747id = i;
    }
}
