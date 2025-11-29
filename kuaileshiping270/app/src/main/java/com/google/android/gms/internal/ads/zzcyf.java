package com.google.android.gms.internal.ads;

import android.view.View;
import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public final class zzcyf extends zzdav {
    public final View zzc;
    @Nullable
    public final zzcop zzd;
    public final zzfdo zze;
    public final int zzf;
    public final boolean zzg;
    public final boolean zzh;
    public final zzcxx zzi;
    @Nullable
    public zzazx zzj;

    public zzcyf(zzdau zzdauVar, View view, @Nullable zzcop zzcopVar, zzfdo zzfdoVar, int i, boolean z, boolean z2, zzcxx zzcxxVar) {
        super(zzdauVar);
        this.zzc = view;
        this.zzd = zzcopVar;
        this.zze = zzfdoVar;
        this.zzf = i;
        this.zzg = z;
        this.zzh = z2;
        this.zzi = zzcxxVar;
    }

    public final int zza() {
        return this.zzf;
    }

    public final View zzb() {
        return this.zzc;
    }

    public final zzfdo zzc() {
        return zzfej.zzb(this.zzb.zzs, this.zze);
    }

    public final void zzd(zzazn zzaznVar) {
        this.zzd.zzaj(zzaznVar);
    }

    public final boolean zze() {
        return this.zzg;
    }

    public final boolean zzf() {
        return this.zzh;
    }

    public final boolean zzg() {
        return this.zzd.zzay();
    }

    public final boolean zzh() {
        return this.zzd.zzP() != null && this.zzd.zzP().zzJ();
    }

    public final void zzi(long j, int i) {
        this.zzi.zza(j, i);
    }

    @Nullable
    public final zzazx zzj() {
        return this.zzj;
    }

    public final void zzk(zzazx zzazxVar) {
        this.zzj = zzazxVar;
    }
}
