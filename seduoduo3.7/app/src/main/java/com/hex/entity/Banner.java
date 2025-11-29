package com.hex.entity;

import com.google.gson.annotations.SerializedName;
import com.lody.virtual.server.p371pm.VUserManagerService;

/* loaded from: classes2.dex */
public class Banner {
    @SerializedName("href")
    public String href;
    @SerializedName(VUserManagerService.ATTR_ICON_PATH)
    public String icon;
    @SerializedName("index")
    public int index;
    @SerializedName("linktype")
    public int linktype;
}
