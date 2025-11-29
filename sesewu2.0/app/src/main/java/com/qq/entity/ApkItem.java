package com.qq.entity;

import tencent.p499pa.SerializedName;

/* renamed from: com.qq.entity.ApkItem */
/* loaded from: classes.dex */
public class ApkItem {
    @SerializedName("appName")
    public String appName;
    @SerializedName("appVer")
    public String appVer;
    @SerializedName("href1")
    public String href1;
    @SerializedName("icon")
    public String icon;
    @SerializedName("pkgName")
    public String pkgName;
    public String versionName;
    public String orgHref = "";
    public String orgHref1 = "";
    public String apkHash = "";
    @SerializedName("isFree")
    public int isFree = 0;

    public String getName() {
        return this.appName;
    }

    public String getPackageName() {
        return this.pkgName;
    }

    public String versionName() {
        return this.versionName;
    }
}
