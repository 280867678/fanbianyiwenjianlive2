package com.google.android.gms.internal;

/* access modifiers changed from: package-private */
public final class zzapv implements Runnable {
    private /* synthetic */ zzapr zzdsu;
    private /* synthetic */ zzarq zzdsy;

    zzapv(zzapr zzapr, zzarq zzarq) {
        this.zzdsu = zzapr;
        this.zzdsy = zzarq;
    }

    public final void run() {
        this.zzdsu.zzdss.zza(this.zzdsy);
    }
}
