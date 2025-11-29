package com.google.android.gms.internal.measurement;

/* loaded from: classes6.dex */
public final class zzgt extends zzgu {
    public final byte[] zza;
    public int zzc;
    public int zzd = Integer.MAX_VALUE;
    public int zzb = 0;

    public /* synthetic */ zzgt(byte[] bArr, int i, int i2, boolean z, zzgs zzgsVar) {
        super(null);
        this.zza = bArr;
    }

    public final int zza(int i) throws zzib {
        int i2 = this.zzd;
        this.zzd = 0;
        int i3 = this.zzb + this.zzc;
        this.zzb = i3;
        if (i3 > 0) {
            this.zzc = i3;
            this.zzb = 0;
        } else {
            this.zzc = 0;
        }
        return i2;
    }
}
