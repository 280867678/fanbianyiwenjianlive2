package com.hex.wanshiwu.v2.nidongde.engine.yumi.model.home;

import com.google.gson.annotations.SerializedName;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.yumi.model.home.Definition */
/* loaded from: classes2.dex */
public class Definition {
    @SerializedName("keyid")
    public Long mKeyid;
    @SerializedName("value")
    public String mValue;

    public Long getKeyid() {
        return this.mKeyid;
    }

    public String getValue() {
        return this.mValue;
    }

    public void setKeyid(Long l) {
        this.mKeyid = l;
    }

    public void setValue(String str) {
        this.mValue = str;
    }
}
