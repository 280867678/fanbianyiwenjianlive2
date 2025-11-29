package com.gg.ssp.video.videoview.e;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* access modifiers changed from: package-private */
/* compiled from: TimerCounterProxy */
public class m extends Handler {
    final /* synthetic */ l a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    m(l lVar, Looper looper) {
        super(looper);
        this.a = lVar;
    }

    public void handleMessage(Message message) {
        super.handleMessage(message);
        if (message.what == 1 && (this.a.c)) {
            if (this.a.d != null) {
                this.a.d.a();
            }
            this.a.c();
        }
    }
}
