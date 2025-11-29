package com.seven.movie.commonservice.systemsetting.bean;

import android.text.TextUtils;

/* loaded from: classes10.dex */
public class ChannelErrorInfo {
    private String apkUrl;
    private String bagVersion;
    private boolean isForceUpdate = true;
    private String updateDesc;

    public boolean isForceUpdate() {
        return this.isForceUpdate;
    }

    public void setForceUpdate(boolean z) {
        this.isForceUpdate = z;
    }

    public String getBagVersion() {
        return TextUtils.isEmpty(this.bagVersion) ? "version" : this.bagVersion;
    }

    public void setBagVersion(String str) {
        this.bagVersion = str;
    }

    public String getUpdateDesc() {
        return this.updateDesc;
    }

    public void setUpdateDesc(String str) {
        this.updateDesc = str;
    }

    public String getApkUrl() {
        return this.apkUrl;
    }

    public void setApkUrl(String str) {
        this.apkUrl = str;
    }
}
