package com.google.android.gms.common.api.internal;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.gms.common.internal.zzbq;

/* access modifiers changed from: package-private */
public final class zzcj extends Handler {
    private /* synthetic */ zzci zzfum;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public zzcj(zzci zzci, Looper looper) {
        super(looper);
        this.zzfum = zzci;
    }

    public final void handleMessage(Message message) {
        boolean z = true;
        if (message.what != 1) {
            z = false;
        }
        zzbq.checkArgument(z);
        this.zzfum.zzb((zzcl) message.obj);
    }
}
