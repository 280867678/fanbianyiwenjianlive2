package com.google.android.gms.internal.ads;

import android.os.Handler;

/* loaded from: classes6.dex */
public final class zzaqc {
    public final Handler zza;
    public final zzaqd zzb;

    public zzaqc(Handler handler, zzaqd zzaqdVar) {
        if (handler != null) {
            this.zza = handler;
            this.zzb = zzaqdVar;
            return;
        }
        throw null;
    }

    public final void zzb(int i) {
        this.zza.post(new zzaqb(this, i));
    }

    public final void zzc(int i, long j, long j2) {
        this.zza.post(new zzapz(this, i, j, j2));
    }

    public final void zzd(String str, long j, long j2) {
        this.zza.post(new zzapx(this, str, j, j2));
    }

    public final void zze(zzara zzaraVar) {
        this.zza.post(new zzaqa(this, zzaraVar));
    }

    public final void zzf(zzara zzaraVar) {
        this.zza.post(new zzapw(this, zzaraVar));
    }

    public final void zzg(zzapg zzapgVar) {
        this.zza.post(new zzapy(this, zzapgVar));
    }
}
