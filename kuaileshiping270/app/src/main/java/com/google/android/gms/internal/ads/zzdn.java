package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public final class zzdn implements zzdh {
    @Nullable
    public zzdx zzb;
    @Nullable
    public String zzc;
    public boolean zzf;
    public final zzdu zza = new zzdu();
    public int zzd = 8000;
    public int zze = 8000;

    public final zzdn zzb(boolean z) {
        this.zzf = true;
        return this;
    }

    public final zzdn zzc(int i) {
        this.zzd = i;
        return this;
    }

    public final zzdn zzd(int i) {
        this.zze = i;
        return this;
    }

    public final zzdn zze(@Nullable zzdx zzdxVar) {
        this.zzb = zzdxVar;
        return this;
    }

    public final zzdn zzf(@Nullable String str) {
        this.zzc = str;
        return this;
    }

    /* renamed from: zzg */
    public final zzdp zza() {
        zzdp zzdpVar = new zzdp(this.zzc, this.zzd, this.zze, this.zzf, this.zza);
        zzdx zzdxVar = this.zzb;
        if (zzdxVar != null) {
            zzdpVar.zzb(zzdxVar);
        }
        return zzdpVar;
    }
}
