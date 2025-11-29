package com.hex.wanshiwu.v2.nidongde.engine.yumi.model.home;

import com.google.gson.annotations.SerializedName;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.yumi.model.home.Year */
/* loaded from: classes2.dex */
public class Year {
    @SerializedName("sortnum")
    public Long mSortnum;
    @SerializedName("yearid")
    public Long mYearid;
    @SerializedName("yearname")
    public String mYearname;

    public Long getSortnum() {
        return this.mSortnum;
    }

    public Long getYearid() {
        return this.mYearid;
    }

    public String getYearname() {
        return this.mYearname;
    }

    public void setSortnum(Long l) {
        this.mSortnum = l;
    }

    public void setYearid(Long l) {
        this.mYearid = l;
    }

    public void setYearname(String str) {
        this.mYearname = str;
    }
}
