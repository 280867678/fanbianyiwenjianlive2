package com.google.android.gms.internal;

/* access modifiers changed from: package-private */
public final class zzaps implements Runnable {
    private /* synthetic */ int zzdst;
    private /* synthetic */ zzapr zzdsu;

    zzaps(zzapr zzapr, int i) {
        this.zzdsu = zzapr;
        this.zzdst = i;
    }

    public final void run() {
        this.zzdsu.zzdss.zzr(((long) this.zzdst) * 1000);
    }
}
