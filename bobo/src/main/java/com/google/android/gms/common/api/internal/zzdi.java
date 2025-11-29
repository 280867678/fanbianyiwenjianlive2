package com.google.android.gms.common.api.internal;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;

/* access modifiers changed from: package-private */
public final class zzdi extends Handler {
    private /* synthetic */ zzdg zzfvf;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public zzdi(zzdg zzdg, Looper looper) {
        super(looper);
        this.zzfvf = zzdg;
    }

    public final void handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            PendingResult<?> pendingResult = (PendingResult) message.obj;
            synchronized (this.zzfvf.zzfou) {
                if (pendingResult == null) {
                    this.zzfvf.zzfuy.zzd((zzdg) new Status(13, "Transform returned null"));
                } else if (pendingResult instanceof zzct) {
                    this.zzfvf.zzfuy.zzd((zzdg) ((zzct) pendingResult).getStatus());
                } else {
                    this.zzfvf.zzfuy.zza(pendingResult);
                }
            }
        } else if (i != 1) {
            int i2 = message.what;
            StringBuilder sb = new StringBuilder(70);
            sb.append("TransformationResultHandler received unknown message type: ");
            sb.append(i2);
            Log.e("TransformedResultImpl", sb.toString());
        } else {
            RuntimeException runtimeException = (RuntimeException) message.obj;
            String valueOf = String.valueOf(runtimeException.getMessage());
            Log.e("TransformedResultImpl", valueOf.length() != 0 ? "Runtime exception on the transformation worker thread: ".concat(valueOf) : new String("Runtime exception on the transformation worker thread: "));
            throw runtimeException;
        }
    }
}
