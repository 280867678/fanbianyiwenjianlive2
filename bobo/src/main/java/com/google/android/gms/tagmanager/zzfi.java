package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzbs;

/* access modifiers changed from: package-private */
public final class zzfi {
    private zzea<zzbs> zzkjb;
    private zzbs zzkjc;

    public zzfi(zzea<zzbs> zzea, zzbs zzbs) {
        this.zzkjb = zzea;
        this.zzkjc = zzbs;
    }

    public final int getSize() {
        int zzdam = this.zzkjb.getObject().zzdam();
        zzbs zzbs = this.zzkjc;
        return zzdam + (zzbs == null ? 0 : zzbs.zzdam());
    }

    public final zzea<zzbs> zzbfx() {
        return this.zzkjb;
    }

    public final zzbs zzbfy() {
        return this.zzkjc;
    }
}
