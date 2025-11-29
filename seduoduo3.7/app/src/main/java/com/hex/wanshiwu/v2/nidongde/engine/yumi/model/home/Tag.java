package com.hex.wanshiwu.v2.nidongde.engine.yumi.model.home;

import com.google.gson.annotations.SerializedName;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.yumi.model.home.Tag */
/* loaded from: classes2.dex */
public class Tag {
    @SerializedName("coverpic")
    public String mCoverpic;
    @SerializedName("tagid")
    public Long mTagid;
    @SerializedName("tagname")
    public String mTagname;
    @SerializedName("tagtype")
    public Long mTagtype;

    public String getCoverpic() {
        return this.mCoverpic;
    }

    public Long getTagid() {
        return this.mTagid;
    }

    public String getTagname() {
        return this.mTagname;
    }

    public Long getTagtype() {
        return this.mTagtype;
    }

    public void setCoverpic(String str) {
        this.mCoverpic = str;
    }

    public void setTagid(Long l) {
        this.mTagid = l;
    }

    public void setTagname(String str) {
        this.mTagname = str;
    }

    public void setTagtype(Long l) {
        this.mTagtype = l;
    }
}
