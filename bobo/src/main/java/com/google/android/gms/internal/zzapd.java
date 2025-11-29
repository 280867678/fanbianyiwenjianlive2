package com.google.android.gms.internal;

import android.text.TextUtils;
import com.google.android.gms.analytics.zzh;
import com.slzhibo.library.utils.LogConstants;
import java.util.HashMap;

public final class zzapd extends zzh<zzapd> {
    private String mAppId;
    private String zzdqz;
    private String zzdra;
    private String zzdrb;

    public final String getAppId() {
        return this.mAppId;
    }

    public final void setAppId(String str) {
        this.mAppId = str;
    }

    public final void setAppInstallerId(String str) {
        this.zzdrb = str;
    }

    public final void setAppName(String str) {
        this.zzdqz = str;
    }

    public final void setAppVersion(String str) {
        this.zzdra = str;
    }

    public final String toString() {
        HashMap hashMap = new HashMap();
        hashMap.put("appName", this.zzdqz);
        hashMap.put(LogConstants.APP_VERSION, this.zzdra);
        hashMap.put(LogConstants.APP_ID, this.mAppId);
        hashMap.put("appInstallerId", this.zzdrb);
        return zzl(hashMap);
    }

    /* renamed from: zza */
    public final void zzb(zzapd zzapd) {
        if (!TextUtils.isEmpty(this.zzdqz)) {
            zzapd.zzdqz = this.zzdqz;
        }
        if (!TextUtils.isEmpty(this.zzdra)) {
            zzapd.zzdra = this.zzdra;
        }
        if (!TextUtils.isEmpty(this.mAppId)) {
            zzapd.mAppId = this.mAppId;
        }
        if (!TextUtils.isEmpty(this.zzdrb)) {
            zzapd.zzdrb = this.zzdrb;
        }
    }

    public final String zzvi() {
        return this.zzdqz;
    }

    public final String zzvj() {
        return this.zzdra;
    }

    public final String zzvk() {
        return this.zzdrb;
    }
}
