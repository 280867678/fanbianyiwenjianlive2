package com.google.android.gms.internal;

import android.text.TextUtils;
import com.google.android.gms.analytics.zzh;
import com.microsoft.appcenter.ingestion.models.CommonProperties;
import java.util.HashMap;

public final class zzapk extends zzh<zzapk> {
    private String mCategory;
    private String zzdrp;
    private String zzdrq;
    private long zzdrr;

    public final String getAction() {
        return this.zzdrp;
    }

    public final String getCategory() {
        return this.mCategory;
    }

    public final String getLabel() {
        return this.zzdrq;
    }

    public final long getValue() {
        return this.zzdrr;
    }

    public final String toString() {
        HashMap hashMap = new HashMap();
        hashMap.put("category", this.mCategory);
        hashMap.put("action", this.zzdrp);
        hashMap.put("label", this.zzdrq);
        hashMap.put(CommonProperties.VALUE, Long.valueOf(this.zzdrr));
        return zzl(hashMap);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.google.android.gms.analytics.zzh] */
    @Override // com.google.android.gms.analytics.zzh
    public final /* synthetic */ void zzb(zzapk zzapk) {
        zzapk zzapk2 = zzapk;
        if (!TextUtils.isEmpty(this.mCategory)) {
            zzapk2.mCategory = this.mCategory;
        }
        if (!TextUtils.isEmpty(this.zzdrp)) {
            zzapk2.zzdrp = this.zzdrp;
        }
        if (!TextUtils.isEmpty(this.zzdrq)) {
            zzapk2.zzdrq = this.zzdrq;
        }
        long j = this.zzdrr;
        if (j != 0) {
            zzapk2.zzdrr = j;
        }
    }
}
