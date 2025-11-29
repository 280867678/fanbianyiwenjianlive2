package com.google.android.gms.internal;

import android.text.TextUtils;
import com.google.android.gms.analytics.zzh;
import java.util.HashMap;

public final class zzapl extends zzh<zzapl> {
    public String zzdrs;
    public boolean zzdrt;

    public final String toString() {
        HashMap hashMap = new HashMap();
        hashMap.put("description", this.zzdrs);
        hashMap.put("fatal", Boolean.valueOf(this.zzdrt));
        return zzl(hashMap);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.google.android.gms.analytics.zzh] */
    @Override // com.google.android.gms.analytics.zzh
    public final /* synthetic */ void zzb(zzapl zzapl) {
        zzapl zzapl2 = zzapl;
        if (!TextUtils.isEmpty(this.zzdrs)) {
            zzapl2.zzdrs = this.zzdrs;
        }
        boolean z = this.zzdrt;
        if (z) {
            zzapl2.zzdrt = z;
        }
    }
}
