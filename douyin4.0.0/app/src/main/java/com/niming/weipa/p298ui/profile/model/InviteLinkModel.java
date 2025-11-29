package com.niming.weipa.p298ui.profile.model;

import androidx.annotation.Keep;

@Keep
/* renamed from: com.niming.weipa.ui.profile.model.InviteLinkModel */
/* loaded from: classes2.dex */
public class InviteLinkModel {
    private String created_at;
    private String icon;

    /* renamed from: id */
    private int f31395id;
    private int sort;
    private String title;
    private String updated_at;
    private String url;

    public int getId() {
        return this.f31395id;
    }

    public void setId(int i) {
        this.f31395id = i;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String str) {
        this.url = str;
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

    public String getCreated_at() {
        return this.created_at;
    }

    public void setCreated_at(String str) {
        this.created_at = str;
    }

    public String getUpdated_at() {
        return this.updated_at;
    }

    public void setUpdated_at(String str) {
        this.updated_at = str;
    }
}
