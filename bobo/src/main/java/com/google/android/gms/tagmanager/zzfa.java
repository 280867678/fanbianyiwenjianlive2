package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzdiy;

final class zzfa implements Runnable {
    private /* synthetic */ zzey zzkij;
    private /* synthetic */ zzdiy zzkik;

    zzfa(zzey zzey, zzdiy zzdiy) {
        this.zzkij = zzey;
        this.zzkik = zzdiy;
    }

    public final void run() {
        this.zzkij.zzb(this.zzkik);
    }
}
