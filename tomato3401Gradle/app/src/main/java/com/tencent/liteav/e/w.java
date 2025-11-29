package com.tencent.liteav.e;

import android.os.HandlerThread;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.e.d;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: VideoDecAndDemuxGenerateGivenTimes.java */
/* loaded from: classes3.dex */
public class w extends d {
    private final String V = "VideoDecAndDemuxGenerateGivenTimes";

    @Override // com.tencent.liteav.e.d
    public void a(boolean z) {
    }

    public w() {
        this.S = 0;
        this.T = 0;
        this.U = new AtomicBoolean(true);
        this.R = new ArrayList();
        this.z = new HandlerThread("video_handler_thread");
        this.z.start();
        this.y = new d.b(this.z.getLooper());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.liteav.e.d
    public void l() {
        if (this.x.get() == 2) {
            TXCLog.e("VideoDecAndDemuxGenerateGivenTimes", "start ignore, state = " + this.x.get());
            return;
        }
        a(this.g.get());
        this.y.sendEmptyMessage(5);
        this.x.set(2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.liteav.e.d
    public void m() {
        if (this.x.get() == 1) {
            TXCLog.e("VideoDecAndDemuxGenerateGivenTimes", "stop ignore, mCurrentState = " + this.x.get());
            return;
        }
        this.y.sendEmptyMessage(7);
    }

    @Override // com.tencent.liteav.e.d
    public synchronized void p() {
        this.U.set(true);
    }

    @Override // com.tencent.liteav.e.c
    public void k() {
        HandlerThread handlerThread = this.z;
        if (handlerThread != null) {
            handlerThread.quit();
        }
    }
}
