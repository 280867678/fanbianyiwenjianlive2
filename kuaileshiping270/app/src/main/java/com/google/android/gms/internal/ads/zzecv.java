package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: classes6.dex */
public final class zzecv implements zzgpr<String> {
    public final zzgqe<Context> zza;

    public zzecv(zzgqe<Context> zzgqeVar) {
        this.zza = zzgqeVar;
    }

    /* renamed from: zza */
    public final String zzb() {
        String packageName = ((zzffh) this.zza).zza().getPackageName();
        zzgpz.zzb(packageName);
        return packageName;
    }
}
