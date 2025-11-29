package com.google.android.gms.tagmanager;

import android.os.Handler;
import android.os.Message;

/* access modifiers changed from: package-private */
public final class zzft implements Handler.Callback {
    private /* synthetic */ zzfs zzkjx;

    zzft(zzfs zzfs) {
        this.zzkjx = zzfs;
    }

    public final boolean handleMessage(Message message) {
        if (1 == message.what && zzfo.zzkjj.equals(message.obj)) {
            this.zzkjx.zzkjw.dispatch();
            if (!(this.zzkjx.zzkjw.isPowerSaveMode())) {
                zzfs zzfs = this.zzkjx;
                zzfs.zzs((long) zzfs.zzkjw.zzkjn);
            }
        }
        return true;
    }
}
