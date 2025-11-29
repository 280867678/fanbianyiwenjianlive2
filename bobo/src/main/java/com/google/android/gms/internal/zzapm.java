package com.google.android.gms.internal;

import android.text.TextUtils;
import com.google.android.gms.analytics.zzh;
import com.google.android.gms.common.internal.zzbq;
import java.util.HashMap;

public final class zzapm extends zzh<zzapm> {
    private String zzauv;
    private String zzdru;
    private String zzdrv;
    private String zzdrw;
    private boolean zzdrx;
    private String zzdry;
    private boolean zzdrz;
    private double zzdsa;

    public final String getUserId() {
        return this.zzauv;
    }

    public final void setClientId(String str) {
        this.zzdrv = str;
    }

    public final void setUserId(String str) {
        this.zzauv = str;
    }

    public final String toString() {
        HashMap hashMap = new HashMap();
        hashMap.put("hitType", this.zzdru);
        hashMap.put("clientId", this.zzdrv);
        hashMap.put("userId", this.zzauv);
        hashMap.put("androidAdId", this.zzdrw);
        hashMap.put("AdTargetingEnabled", Boolean.valueOf(this.zzdrx));
        hashMap.put("sessionControl", this.zzdry);
        hashMap.put("nonInteraction", Boolean.valueOf(this.zzdrz));
        hashMap.put("sampleRate", Double.valueOf(this.zzdsa));
        return zzl(hashMap);
    }

    public final void zzai(boolean z) {
        this.zzdrx = z;
    }

    public final void zzaj(boolean z) {
        this.zzdrz = true;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.google.android.gms.analytics.zzh] */
    @Override // com.google.android.gms.analytics.zzh
    public final /* synthetic */ void zzb(zzapm zzapm) {
        zzapm zzapm2 = zzapm;
        if (!TextUtils.isEmpty(this.zzdru)) {
            zzapm2.zzdru = this.zzdru;
        }
        if (!TextUtils.isEmpty(this.zzdrv)) {
            zzapm2.zzdrv = this.zzdrv;
        }
        if (!TextUtils.isEmpty(this.zzauv)) {
            zzapm2.zzauv = this.zzauv;
        }
        if (!TextUtils.isEmpty(this.zzdrw)) {
            zzapm2.zzdrw = this.zzdrw;
        }
        boolean z = true;
        if (this.zzdrx) {
            zzapm2.zzdrx = true;
        }
        if (!TextUtils.isEmpty(this.zzdry)) {
            zzapm2.zzdry = this.zzdry;
        }
        boolean z2 = this.zzdrz;
        if (z2) {
            zzapm2.zzdrz = z2;
        }
        double d = this.zzdsa;
        if (d != 0.0d) {
            if (d < 0.0d || d > 100.0d) {
                z = false;
            }
            zzbq.checkArgument(z, "Sample rate must be between 0% and 100%");
            zzapm2.zzdsa = d;
        }
    }

    public final void zzdp(String str) {
        this.zzdru = str;
    }

    public final void zzdq(String str) {
        this.zzdrw = str;
    }

    public final String zzvy() {
        return this.zzdru;
    }

    public final String zzvz() {
        return this.zzdrv;
    }

    public final String zzwa() {
        return this.zzdrw;
    }

    public final boolean zzwb() {
        return this.zzdrx;
    }

    public final String zzwc() {
        return this.zzdry;
    }

    public final boolean zzwd() {
        return this.zzdrz;
    }

    public final double zzwe() {
        return this.zzdsa;
    }
}
