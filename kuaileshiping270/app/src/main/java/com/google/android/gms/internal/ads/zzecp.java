package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.ApplicationInfo;

/* loaded from: classes6.dex */
public final class zzecp implements zzgpr<ApplicationInfo> {
    public final zzgqe<Context> zza;

    public zzecp(zzgqe<Context> zzgqeVar) {
        this.zza = zzgqeVar;
    }

    /* renamed from: zza */
    public final ApplicationInfo zzb() {
        ApplicationInfo applicationInfo = this.zza.zzb().getApplicationInfo();
        zzgpz.zzb(applicationInfo);
        return applicationInfo;
    }
}
