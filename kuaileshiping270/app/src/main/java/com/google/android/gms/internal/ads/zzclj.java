package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.zzt;

/* loaded from: classes6.dex */
public final class zzclj implements Runnable {
    public final zzckv zza;
    public boolean zzb = false;

    public zzclj(zzckv zzckvVar) {
        this.zza = zzckvVar;
    }

    private final void zzc() {
        zzt.zza.removeCallbacks(this);
        zzt.zza.postDelayed(this, 250L);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.zzb) {
            this.zza.zzr();
            zzc();
        }
    }

    public final void zza() {
        this.zzb = true;
        this.zza.zzr();
    }

    public final void zzb() {
        this.zzb = false;
        zzc();
    }
}
