package com.niming.weipa.p298ui.vip;

import java.io.Serializable;

/* renamed from: com.niming.weipa.ui.vip.VipPrivilege */
/* loaded from: classes2.dex */
public class VipPrivilege implements Serializable {
    private String icon;

    /* renamed from: id */
    private String f32268id;
    private int sort;
    private String sub_title;
    private String title;

    public String getId() {
        return this.f32268id;
    }

    public void setId(String str) {
        this.f32268id = str;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getIcon() {
        return this.icon;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public int getSort() {
        return this.sort;
    }

    public void setSort(int i) {
        this.sort = i;
    }

    public String getSub_title() {
        return this.sub_title;
    }

    public void setSub_title(String str) {
        this.sub_title = str;
    }
}
