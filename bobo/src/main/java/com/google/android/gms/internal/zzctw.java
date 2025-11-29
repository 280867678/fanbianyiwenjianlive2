package com.google.android.gms.internal;

import android.database.ContentObserver;
import android.os.Handler;

final class zzctw extends ContentObserver {
    private /* synthetic */ zzctv zzjwj;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    zzctw(zzctv zzctv, Handler handler) {
        super(null);
        this.zzjwj = zzctv;
    }

    public final void onChange(boolean z) {
        this.zzjwj.zzbcn();
    }
}
