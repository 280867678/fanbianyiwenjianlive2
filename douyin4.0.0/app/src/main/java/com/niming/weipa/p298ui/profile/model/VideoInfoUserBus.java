package com.niming.weipa.p298ui.profile.model;

import java.io.Serializable;

/* renamed from: com.niming.weipa.ui.profile.model.VideoInfoUserBus */
/* loaded from: classes2.dex */
public class VideoInfoUserBus implements Serializable {
    private String cover_path;

    /* renamed from: id */
    private int f31400id;
    private String nikename;

    public VideoInfoUserBus(String str, String str2, int i) {
        this.cover_path = str;
        this.nikename = str2;
        this.f31400id = i;
    }

    public String getCover_path() {
        return this.cover_path;
    }

    public void setCover_path(String str) {
        this.cover_path = str;
    }

    public String getNikename() {
        return this.nikename;
    }

    public void setNikename(String str) {
        this.nikename = str;
    }

    public int getId() {
        return this.f31400id;
    }

    public void setId(int i) {
        this.f31400id = i;
    }
}
