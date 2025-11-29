package com.google.android.gms.tagmanager;

final class zzaw implements Runnable {
    private /* synthetic */ zzat zzkfa;
    private /* synthetic */ String zzkfc;

    zzaw(zzat zzat, String str) {
        this.zzkfa = zzat;
        this.zzkfc = str;
    }

    public final void run() {
        this.zzkfa.zzlj(this.zzkfc);
    }
}
