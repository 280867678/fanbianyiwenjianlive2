package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Message;
import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public final class zzfh implements zzeh {
    @Nullable
    public Message zza;
    @Nullable
    public zzfi zzb;

    public zzfh() {
    }

    public /* synthetic */ zzfh(zzfg zzfgVar) {
    }

    private final void zzd() {
        this.zza = null;
        this.zzb = null;
        zzfi.zzk(this);
    }

    @Override // com.google.android.gms.internal.ads.zzeh
    public final void zza() {
        Message message = this.zza;
        if (message != null) {
            message.sendToTarget();
            zzd();
            return;
        }
        throw null;
    }

    public final zzfh zzb(Message message, zzfi zzfiVar) {
        this.zza = message;
        this.zzb = zzfiVar;
        return this;
    }

    public final boolean zzc(Handler handler) {
        Message message = this.zza;
        if (message != null) {
            boolean sendMessageAtFrontOfQueue = handler.sendMessageAtFrontOfQueue(message);
            zzd();
            return sendMessageAtFrontOfQueue;
        }
        throw null;
    }
}
