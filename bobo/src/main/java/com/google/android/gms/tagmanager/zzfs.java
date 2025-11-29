package com.google.android.gms.tagmanager;

import android.os.Handler;
import android.os.Message;

/* access modifiers changed from: package-private */
public final class zzfs implements zzfr {
    private Handler handler;
    final /* synthetic */ zzfo zzkjw;

    private zzfs(zzfo zzfo) {
        this.zzkjw = zzfo;
        this.handler = new Handler(this.zzkjw.zzkjk.getMainLooper(), new zzft(this));
    }

    /* synthetic */ zzfs(zzfo zzfo, zzfp zzfp) {
        this(zzfo);
    }

    private final Message obtainMessage() {
        return this.handler.obtainMessage(1, zzfo.zzkjj);
    }

    @Override // com.google.android.gms.tagmanager.zzfr
    public final void cancel() {
        this.handler.removeMessages(1, zzfo.zzkjj);
    }

    @Override // com.google.android.gms.tagmanager.zzfr
    public final void zzbgj() {
        this.handler.removeMessages(1, zzfo.zzkjj);
        this.handler.sendMessage(obtainMessage());
    }

    @Override // com.google.android.gms.tagmanager.zzfr
    public final void zzs(long j) {
        this.handler.removeMessages(1, zzfo.zzkjj);
        this.handler.sendMessageDelayed(obtainMessage(), j);
    }
}
