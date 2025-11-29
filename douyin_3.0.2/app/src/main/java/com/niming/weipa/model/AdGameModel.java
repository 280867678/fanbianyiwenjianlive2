package com.niming.weipa.model;

import androidx.annotation.Keep;

@Keep
/* loaded from: classes2.dex */
public class AdGameModel {
    private String banner_icon;
    private String created_at;

    /* renamed from: id */
    private int f27022id;
    private String sk_icon;
    private int status;
    private String updated_at;

    public int getId() {
        return this.f27022id;
    }

    public void setId(int i) {
        this.f27022id = i;
    }

    public String getSk_icon() {
        return this.sk_icon;
    }

    public void setSk_icon(String str) {
        this.sk_icon = str;
    }

    public String getBanner_icon() {
        return this.banner_icon;
    }

    public void setBanner_icon(String str) {
        this.banner_icon = str;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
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
