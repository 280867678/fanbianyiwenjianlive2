package com.hex.wanshiwu.v2.nidongde.engine.taiyang.model.home;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.taiyang.model.home.Datum */
/* loaded from: classes2.dex */
public class Datum {
    @SerializedName("auther_no")
    public Object autherNo;
    @Expose
    public String authername;
    @Expose
    public String coverpath;
    @Expose

    /* renamed from: id */
    public Long f29671id;
    @Expose
    public String title;

    public Object getAutherNo() {
        return this.autherNo;
    }

    public String getAuthername() {
        return this.authername;
    }

    public String getCoverpath() {
        return this.coverpath;
    }

    public Long getId() {
        return this.f29671id;
    }

    public String getTitle() {
        return this.title;
    }

    public void setAutherNo(Object obj) {
        this.autherNo = obj;
    }

    public void setAuthername(String str) {
        this.authername = str;
    }

    public void setCoverpath(String str) {
        this.coverpath = str;
    }

    public void setId(Long l) {
        this.f29671id = l;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}
