package com.hex.wanshiwu.v2.nidongde.engine.yumi.model.home;

import com.google.gson.annotations.SerializedName;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.yumi.model.home.Category */
/* loaded from: classes2.dex */
public class Category {
    @SerializedName("cateid")
    public Long mCateid;
    @SerializedName("catename")
    public String mCatename;
    @SerializedName("parentid")
    public Long mParentid;
    @SerializedName("uuid")
    public String mUuid;

    public Long getCateid() {
        return this.mCateid;
    }

    public String getCatename() {
        return this.mCatename;
    }

    public Long getParentid() {
        return this.mParentid;
    }

    public String getUuid() {
        return this.mUuid;
    }

    public void setCateid(Long l) {
        this.mCateid = l;
    }

    public void setCatename(String str) {
        this.mCatename = str;
    }

    public void setParentid(Long l) {
        this.mParentid = l;
    }

    public void setUuid(String str) {
        this.mUuid = str;
    }
}
