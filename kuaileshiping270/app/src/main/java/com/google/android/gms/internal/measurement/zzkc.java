package com.google.android.gms.internal.measurement;

import sun.misc.Unsafe;

/* loaded from: classes6.dex */
public final class zzkc extends zzke {
    public zzkc(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.measurement.zzke
    public final void zza(Object obj, long j, byte b) {
        if (zzkf.zzb) {
            zzkf.zzD(obj, j, b);
        } else {
            zzkf.zzE(obj, j, b);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzke
    public final boolean zzb(Object obj, long j) {
        if (zzkf.zzb) {
            return zzkf.zzv(obj, j);
        }
        return zzkf.zzw(obj, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzke
    public final void zzc(Object obj, long j, boolean z) {
        if (zzkf.zzb) {
            zzkf.zzD(obj, j, r3 ? (byte) 1 : (byte) 0);
        } else {
            zzkf.zzE(obj, j, r3 ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzke
    public final float zzd(Object obj, long j) {
        return Float.intBitsToFloat(zzk(obj, j));
    }

    @Override // com.google.android.gms.internal.measurement.zzke
    public final void zze(Object obj, long j, float f) {
        zzl(obj, j, Float.floatToIntBits(f));
    }

    @Override // com.google.android.gms.internal.measurement.zzke
    public final double zzf(Object obj, long j) {
        return Double.longBitsToDouble(zzm(obj, j));
    }

    @Override // com.google.android.gms.internal.measurement.zzke
    public final void zzg(Object obj, long j, double d) {
        zzn(obj, j, Double.doubleToLongBits(d));
    }
}
