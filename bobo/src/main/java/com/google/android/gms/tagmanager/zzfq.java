package com.google.android.gms.tagmanager;

final class zzfq implements Runnable {
    private /* synthetic */ zzfo zzkjw;

    zzfq(zzfo zzfo) {
        this.zzkjw = zzfo;
    }

    public final void run() {
        this.zzkjw.zzkjl.dispatch();
    }
}
