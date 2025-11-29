package com.google.android.gms.internal;

import android.text.TextUtils;
import com.facebook.react.uimanager.events.TouchesHelper;
import com.google.android.gms.analytics.zzh;
import java.util.HashMap;

public final class zzapo extends zzh<zzapo> {
    public String zzdrp;
    public String zzdsh;
    public String zzdsi;

    public final String toString() {
        HashMap hashMap = new HashMap();
        hashMap.put("network", this.zzdsh);
        hashMap.put("action", this.zzdrp);
        hashMap.put(TouchesHelper.TARGET_KEY, this.zzdsi);
        return zzl(hashMap);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.google.android.gms.analytics.zzh] */
    @Override // com.google.android.gms.analytics.zzh
    public final /* synthetic */ void zzb(zzapo zzapo) {
        zzapo zzapo2 = zzapo;
        if (!TextUtils.isEmpty(this.zzdsh)) {
            zzapo2.zzdsh = this.zzdsh;
        }
        if (!TextUtils.isEmpty(this.zzdrp)) {
            zzapo2.zzdrp = this.zzdrp;
        }
        if (!TextUtils.isEmpty(this.zzdsi)) {
            zzapo2.zzdsi = this.zzdsi;
        }
    }
}
