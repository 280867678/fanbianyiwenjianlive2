package com.hex.wanshiwu.v2.nidongde.engine.yumi.model.home;

import com.google.gson.annotations.SerializedName;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.yumi.model.home.Area */
/* loaded from: classes2.dex */
public class Area {
    @SerializedName("areaid")
    public Long mAreaid;
    @SerializedName("areaname")
    public String mAreaname;
    @SerializedName("sortnum")
    public Long mSortnum;

    public Long getAreaid() {
        return this.mAreaid;
    }

    public String getAreaname() {
        return this.mAreaname;
    }

    public Long getSortnum() {
        return this.mSortnum;
    }

    public void setAreaid(Long l) {
        this.mAreaid = l;
    }

    public void setAreaname(String str) {
        this.mAreaname = str;
    }

    public void setSortnum(Long l) {
        this.mSortnum = l;
    }
}
