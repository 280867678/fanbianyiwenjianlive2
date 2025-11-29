package com.google.android.gms.internal;

import android.text.TextUtils;
import com.google.android.gms.analytics.zzh;
import java.util.HashMap;

public final class zzapp extends zzh<zzapp> {
    public String mCategory;
    public String zzdrq;
    public String zzdsj;
    public long zzdsk;

    public final String toString() {
        HashMap hashMap = new HashMap();
        hashMap.put("variableName", this.zzdsj);
        hashMap.put("timeInMillis", Long.valueOf(this.zzdsk));
        hashMap.put("category", this.mCategory);
        hashMap.put("label", this.zzdrq);
        return zzl(hashMap);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.google.android.gms.analytics.zzh] */
    @Override // com.google.android.gms.analytics.zzh
    public final /* synthetic */ void zzb(zzapp zzapp) {
        zzapp zzapp2 = zzapp;
        if (!TextUtils.isEmpty(this.zzdsj)) {
            zzapp2.zzdsj = this.zzdsj;
        }
        long j = this.zzdsk;
        if (j != 0) {
            zzapp2.zzdsk = j;
        }
        if (!TextUtils.isEmpty(this.mCategory)) {
            zzapp2.mCategory = this.mCategory;
        }
        if (!TextUtils.isEmpty(this.zzdrq)) {
            zzapp2.zzdrq = this.zzdrq;
        }
    }
}
