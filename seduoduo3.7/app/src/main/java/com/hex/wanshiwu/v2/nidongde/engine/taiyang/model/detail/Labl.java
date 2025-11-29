package com.hex.wanshiwu.v2.nidongde.engine.taiyang.model.detail;

import com.google.gson.annotations.SerializedName;
import com.lody.virtual.server.p371pm.VUserManagerService;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.taiyang.model.detail.Labl */
/* loaded from: classes2.dex */
public class Labl {
    @SerializedName(VUserManagerService.ATTR_ID)
    public Long mId;
    @SerializedName(VUserManagerService.TAG_NAME)
    public String mName;

    public Long getId() {
        return this.mId;
    }

    public String getName() {
        return this.mName;
    }

    public void setId(Long l) {
        this.mId = l;
    }

    public void setName(String str) {
        this.mName = str;
    }
}
