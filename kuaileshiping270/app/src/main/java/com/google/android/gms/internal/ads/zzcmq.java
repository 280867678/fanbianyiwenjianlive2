package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class zzcmq {
    public long zza;

    public final long zza(ByteBuffer byteBuffer) {
        zzaii zzaiiVar;
        zzaih zzaihVar;
        long j = this.zza;
        if (j > 0) {
            return j;
        }
        try {
            ByteBuffer duplicate = byteBuffer.duplicate();
            duplicate.flip();
            Iterator<zzaif> it = new zzaid(new zzcmp(duplicate), zzcms.zzb).zze().iterator();
            while (true) {
                zzaiiVar = null;
                if (!it.hasNext()) {
                    zzaihVar = null;
                    break;
                }
                zzaif next = it.next();
                if (next instanceof zzaih) {
                    zzaihVar = (zzaih) next;
                    break;
                }
            }
            Iterator<zzaif> it2 = zzaihVar.zze().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                zzaif next2 = it2.next();
                if (next2 instanceof zzaii) {
                    zzaiiVar = (zzaii) next2;
                    break;
                }
            }
            long zzd = (zzaiiVar.zzd() * 1000) / zzaiiVar.zze();
            this.zza = zzd;
            return zzd;
        } catch (IOException | RuntimeException unused) {
            return 0L;
        }
    }
}
