package com.google.android.gms.internal;

final class zzaqj implements Runnable {
    private /* synthetic */ zzarr zzdue;
    private /* synthetic */ zzaqi zzduf;

    zzaqj(zzaqi zzaqi, zzarr zzarr) {
        this.zzduf = zzaqi;
        this.zzdue = zzarr;
    }

    public final void run() {
        if (!this.zzduf.zzdub.isConnected()) {
            this.zzduf.zzdub.zzdv("Connected to service after a timeout");
            this.zzduf.zzdub.zza((zzaqg) this.zzdue);
        }
    }
}
