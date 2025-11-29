package com.tencent.liteav.p374e;

import android.annotation.TargetApi;
import android.os.HandlerThread;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.p372c.C12570f;
import com.tencent.liteav.p374e.AbstractC12625d;
import com.tencent.liteav.p378i.C12757a;

@TargetApi(16)
/* renamed from: com.tencent.liteav.e.v */
/* loaded from: classes5.dex */
public class C12660v extends AbstractC12625d {

    /* renamed from: V */
    private final String f43722V = "VideoDecAndDemuxGenerate";

    @Override // com.tencent.liteav.p374e.AbstractC12625d
    /* renamed from: a */
    public void mo29047a(boolean z) {
    }

    public C12660v() {
        this.f43626z = new HandlerThread("video_handler_thread");
        this.f43626z.start();
        this.f43625y = new AbstractC12625d.HandlerC12627b(this.f43626z.getLooper());
        this.f43586B = new HandlerThread("audio_handler_thread");
        this.f43586B.start();
        this.f43585A = new AbstractC12625d.HandlerC12626a(this.f43586B.getLooper());
    }

    @Override // com.tencent.liteav.p374e.AbstractC12625d
    /* renamed from: l */
    public synchronized void mo29046l() {
        if (!(this.f43624x.get() == 2 || this.f43624x.get() == 3)) {
            this.f43624x.set(2);
            this.f43600P.set(false);
            this.f43601Q.getAndSet(false);
            this.f43620t.getAndSet(false);
            this.f43621u.getAndSet(false);
            this.f43622v.getAndSet(false);
            this.f43623w.getAndSet(false);
            this.f43581i = 0;
            C12757a.C12765h b = C12570f.m29484a().m29482b();
            if (b == null) {
                m29157b(0L, 0L);
            } else {
                m29157b(b.f44371a * 1000, b.f44372b * 1000);
            }
            m29163a(this.f43579g.get());
            this.f43625y.sendEmptyMessage(101);
            if (m29166h()) {
                this.f43585A.sendEmptyMessage(201);
            }
            return;
        }
        TXCLog.m29916e("VideoDecAndDemuxGenerate", "start ignore, mCurrentState = " + this.f43624x.get());
    }

    @Override // com.tencent.liteav.p374e.AbstractC12625d
    /* renamed from: m */
    public synchronized void mo29045m() {
        if (this.f43624x.get() == 1) {
            TXCLog.m29916e("VideoDecAndDemuxGenerate", "stop ignore, mCurrentState is STATE_INIT");
            return;
        }
        this.f43624x.set(1);
        this.f43625y.sendEmptyMessage(103);
        if (m29166h()) {
            this.f43585A.sendEmptyMessage(203);
        }
    }

    @Override // com.tencent.liteav.p374e.C12624c
    /* renamed from: k */
    public void mo29019k() {
        if (this.f43626z != null) {
            this.f43626z.quit();
        }
        if (this.f43586B != null) {
            this.f43586B.quit();
        }
    }
}
