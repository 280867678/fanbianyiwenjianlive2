package com.google.android.gms.internal;

/* access modifiers changed from: package-private */
public final class zzapu implements Runnable {
    private /* synthetic */ zzapr zzdsu;
    private /* synthetic */ String zzdsw;
    private /* synthetic */ Runnable zzdsx;

    zzapu(zzapr zzapr, String str, Runnable runnable) {
        this.zzdsu = zzapr;
        this.zzdsw = str;
        this.zzdsx = runnable;
    }

    public final void run() {
        this.zzdsu.zzdss.zzec(this.zzdsw);
        Runnable runnable = this.zzdsx;
        if (runnable != null) {
            runnable.run();
        }
    }
}
