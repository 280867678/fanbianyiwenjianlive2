package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzfvg;

/* loaded from: classes6.dex */
public final class zzfxf extends zzfvg.zzi<Void> implements Runnable {
    public final Runnable zza;

    public zzfxf(Runnable runnable) {
        if (runnable != null) {
            this.zza = runnable;
            return;
        }
        throw null;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.zza.run();
        } catch (Throwable th) {
            zzt(th);
            zzfqt.zzb(th);
            throw new RuntimeException(th);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfvg
    public final String zzd() {
        String valueOf = String.valueOf(this.zza);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 7);
        sb.append("task=[");
        sb.append(valueOf);
        sb.append("]");
        return sb.toString();
    }
}
