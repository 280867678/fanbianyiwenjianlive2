package com.google.android.gms.iid;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* access modifiers changed from: package-private */
public final class zzm extends Handler {
    private /* synthetic */ zzl zzigd;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    zzm(zzl zzl, Looper looper) {
        super(looper);
        this.zzigd = zzl;
    }

    public final void handleMessage(Message message) {
        this.zzigd.zzc(message);
    }
}
