package com.hex.wanshiwu.v2.nidongde.engine.wowoshequ.model.response.home;

import com.google.gson.annotations.SerializedName;
import com.lody.virtual.server.p371pm.VUserManagerService;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.wowoshequ.model.response.home.ClassifyList */
/* loaded from: classes2.dex */
public class ClassifyList {
    @SerializedName("classifyIcon")
    public String mClassifyIcon;
    @SerializedName(VUserManagerService.ATTR_ID)
    public Long mId;
    @SerializedName(VUserManagerService.TAG_NAME)
    public String mName;

    public String getClassifyIcon() {
        return this.mClassifyIcon;
    }

    public Long getId() {
        return this.mId;
    }

    public String getName() {
        return this.mName;
    }

    public void setClassifyIcon(String str) {
        this.mClassifyIcon = str;
    }

    public void setId(Long l) {
        this.mId = l;
    }

    public void setName(String str) {
        this.mName = str;
    }
}
