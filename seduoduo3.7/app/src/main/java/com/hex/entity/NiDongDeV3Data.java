package com.hex.entity;

import com.google.gson.annotations.SerializedName;
import com.hex.wanshiwu.v2.model.p352ad.ADConfig;
import java.util.List;

/* loaded from: classes2.dex */
public class NiDongDeV3Data {
    @SerializedName("ads")
    public List<ADConfig> ads;
    @SerializedName("apps")
    public List<AppItems> apps;
}
