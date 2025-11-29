package com.google.android.gms.tagmanager;

final class zzav implements Runnable {
    private /* synthetic */ zzat zzkfa;
    private /* synthetic */ zzaq zzkfb;

    zzav(zzat zzat, zzaq zzaq) {
        this.zzkfa = zzat;
        this.zzkfb = zzaq;
    }

    public final void run() {
        this.zzkfb.zzak(this.zzkfa.zzbel());
    }
}
