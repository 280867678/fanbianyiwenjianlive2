package com.google.android.gms.internal.ads;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;

/* loaded from: classes6.dex */
public final class zzetz implements zzgpr<zzety> {
    public final zzgqe<ApplicationInfo> zza;
    public final zzgqe<PackageInfo> zzb;

    public zzetz(zzgqe<ApplicationInfo> zzgqeVar, zzgqe<PackageInfo> zzgqeVar2) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzety(((zzecp) this.zza).zzb(), this.zzb.zzb());
    }
}
