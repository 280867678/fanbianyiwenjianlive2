package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* loaded from: classes6.dex */
public final class zzoa {
    public long zza;
    public long zzb;
    public boolean zzc;

    private final long zzd(long j) {
        return this.zza + Math.max(0L, ((this.zzb - 529) * 1000000) / j);
    }

    public final long zza(zzab zzabVar) {
        return zzd(zzabVar.zzA);
    }

    public final long zzb(zzab zzabVar, zzda zzdaVar) {
        if (this.zzb == 0) {
            this.zza = zzdaVar.zzd;
        }
        if (this.zzc) {
            return zzdaVar.zzd;
        }
        ByteBuffer byteBuffer = zzdaVar.zzb;
        if (byteBuffer != null) {
            int i = 0;
            for (int i2 = 0; i2 < 4; i2++) {
                i = (i << 8) | (byteBuffer.get(i2) & 255);
            }
            int zzc = zzxk.zzc(i);
            if (zzc == -1) {
                this.zzc = true;
                this.zzb = 0L;
                this.zza = zzdaVar.zzd;
                return zzdaVar.zzd;
            }
            long zzd = zzd(zzabVar.zzA);
            this.zzb += zzc;
            return zzd;
        }
        throw null;
    }

    public final void zzc() {
        this.zza = 0L;
        this.zzb = 0L;
        this.zzc = false;
    }
}
