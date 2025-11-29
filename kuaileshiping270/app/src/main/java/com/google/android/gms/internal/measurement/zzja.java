package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* loaded from: classes6.dex */
public final class zzja<T> implements zzjh<T> {
    public final zziw zza;
    public final zzjv<?, ?> zzb;
    public final boolean zzc;
    public final zzhe<?> zzd;

    public zzja(zzjv<?, ?> zzjvVar, zzhe<?> zzheVar, zziw zziwVar) {
        this.zzb = zzjvVar;
        this.zzc = zzheVar.zza(zziwVar);
        this.zzd = zzheVar;
        this.zza = zziwVar;
    }

    public static <T> zzja<T> zzf(zzjv<?, ?> zzjvVar, zzhe<?> zzheVar, zziw zziwVar) {
        return new zzja<>(zzjvVar, zzheVar, zziwVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzjh
    public final T zza() {
        return (T) this.zza.zzbH().zzaD();
    }

    @Override // com.google.android.gms.internal.measurement.zzjh
    public final boolean zzb(T t, T t2) {
        if (!this.zzb.zzd(t).equals(this.zzb.zzd(t2))) {
            return false;
        }
        if (!this.zzc) {
            return true;
        }
        this.zzd.zzb(t);
        this.zzd.zzb(t2);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzjh
    public final int zzc(T t) {
        int hashCode = this.zzb.zzd(t).hashCode();
        if (!this.zzc) {
            return hashCode;
        }
        this.zzd.zzb(t);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzjh
    public final void zzd(T t, T t2) {
        zzjj.zzF(this.zzb, t, t2);
        if (this.zzc) {
            zzjj.zzE(this.zzd, t, t2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzjh
    public final int zze(T t) {
        zzjv<?, ?> zzjvVar = this.zzb;
        int zzg = zzjvVar.zzg(zzjvVar.zzd(t));
        if (!this.zzc) {
            return zzg;
        }
        this.zzd.zzb(t);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzjh
    public final void zzh(T t, byte[] bArr, int i, int i2, zzgf zzgfVar) throws IOException {
        zzhr zzhrVar = (zzhr) t;
        if (zzhrVar.zzc == zzjw.zza()) {
            zzhrVar.zzc = zzjw.zzb();
        }
        zzho zzhoVar = (zzho) t;
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzjh
    public final void zzi(T t) {
        this.zzb.zze(t);
        this.zzd.zzc(t);
    }

    @Override // com.google.android.gms.internal.measurement.zzjh
    public final boolean zzj(T t) {
        this.zzd.zzb(t);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzjh
    public final void zzm(T t, zzgz zzgzVar) throws IOException {
        this.zzd.zzb(t);
        throw null;
    }
}
