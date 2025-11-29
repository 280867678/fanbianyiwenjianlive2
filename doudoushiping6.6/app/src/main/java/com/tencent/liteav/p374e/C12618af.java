package com.tencent.liteav.p374e;

import android.os.HandlerThread;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.p374e.AbstractC12625d;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.tencent.liteav.e.af */
/* loaded from: classes5.dex */
public class C12618af extends AbstractC12625d {

    /* renamed from: V */
    private final String f43559V = "VideoDecAndDemuxGenerateGivenTimes";

    /* renamed from: W */
    private boolean f43560W;

    public C12618af() {
        this.f43603S = 0;
        this.f43604T = 0;
        this.f43605U = new AtomicBoolean(true);
        this.f43602R = new ArrayList();
        this.f43626z = new HandlerThread("video_handler_thread");
        this.f43626z.start();
        this.f43625y = new AbstractC12625d.HandlerC12627b(this.f43626z.getLooper());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.liteav.p374e.AbstractC12625d
    /* renamed from: l */
    public void mo29046l() {
        if (this.f43624x.get() == 2) {
            TXCLog.m29916e("VideoDecAndDemuxGenerateGivenTimes", "start ignore, state = " + this.f43624x.get());
            return;
        }
        if (this.f43625y != null) {
            if (this.f43560W) {
                this.f43625y.sendEmptyMessage(5);
            } else {
                this.f43625y.sendEmptyMessage(8);
            }
        }
        this.f43624x.set(2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.liteav.p374e.AbstractC12625d
    /* renamed from: m */
    public void mo29045m() {
        if (this.f43624x.get() == 1) {
            TXCLog.m29916e("VideoDecAndDemuxGenerateGivenTimes", "stop ignore, mCurrentState = " + this.f43624x.get());
        } else if (this.f43625y != null) {
            this.f43625y.sendEmptyMessage(7);
        }
    }

    @Override // com.tencent.liteav.p374e.AbstractC12625d
    /* renamed from: p */
    public synchronized void mo29044p() {
        this.f43605U.set(true);
    }

    @Override // com.tencent.liteav.p374e.C12624c
    /* renamed from: k */
    public void mo29019k() {
        if (this.f43626z != null) {
            this.f43626z.quit();
            this.f43625y = null;
        }
    }

    @Override // com.tencent.liteav.p374e.AbstractC12625d
    /* renamed from: a */
    public void mo29047a(boolean z) {
        this.f43560W = z;
    }
}
