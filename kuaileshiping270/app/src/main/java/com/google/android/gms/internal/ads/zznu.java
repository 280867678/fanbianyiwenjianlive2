package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes6.dex */
public final class zznu extends Handler {
    public final /* synthetic */ zznw zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zznu(zznw zznwVar, Looper looper) {
        super(looper);
        this.zza = zznwVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        zznw.zza(this.zza, message);
    }
}
