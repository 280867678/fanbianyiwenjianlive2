package com.tencent.liteav.p374e;

import android.annotation.TargetApi;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.AbstractC0209ag;
import android.util.LongSparseArray;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.p372c.C12571g;
import com.tencent.liteav.p372c.C12573i;
import com.tencent.liteav.p373d.C12586e;
import com.tencent.liteav.p375f.C12686g;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

@TargetApi(16)
/* renamed from: com.tencent.liteav.e.x */
/* loaded from: classes5.dex */
public class C12662x extends C12624c {

    /* renamed from: A */
    private int f43724A;

    /* renamed from: D */
    private int f43727D;

    /* renamed from: F */
    private long f43729F;

    /* renamed from: G */
    private int f43730G;

    /* renamed from: N */
    private C12586e f43737N;

    /* renamed from: Q */
    private long f43740Q;

    /* renamed from: w */
    private C12586e f43754w;

    /* renamed from: x */
    private C12586e f43755x;

    /* renamed from: k */
    private final String f43742k = "VideoDecAndDemuxPreview";

    /* renamed from: y */
    private volatile boolean f43756y = true;

    /* renamed from: z */
    private long f43757z = -1;

    /* renamed from: B */
    private long f43725B = 0;

    /* renamed from: C */
    private long f43726C = 0;

    /* renamed from: E */
    private boolean f43728E = false;

    /* renamed from: H */
    private long f43731H = -1;

    /* renamed from: I */
    private long f43732I = -1;

    /* renamed from: J */
    private long f43733J = -1;

    /* renamed from: K */
    private long f43734K = -1;

    /* renamed from: L */
    private long f43735L = -1;

    /* renamed from: O */
    private long f43738O = -1;

    /* renamed from: m */
    private LongSparseArray<C12586e> f43744m = new LongSparseArray<>();

    /* renamed from: l */
    private LongSparseArray<C12586e> f43743l = new LongSparseArray<>();

    /* renamed from: v */
    private AtomicInteger f43753v = new AtomicInteger(1);

    /* renamed from: r */
    private AtomicBoolean f43749r = new AtomicBoolean(false);

    /* renamed from: s */
    private AtomicBoolean f43750s = new AtomicBoolean(false);

    /* renamed from: R */
    private AtomicBoolean f43741R = new AtomicBoolean(false);

    /* renamed from: t */
    private AtomicBoolean f43751t = new AtomicBoolean(false);

    /* renamed from: u */
    private AtomicBoolean f43752u = new AtomicBoolean(false);

    /* renamed from: M */
    private AtomicBoolean f43736M = new AtomicBoolean(false);

    /* renamed from: P */
    private AtomicBoolean f43739P = new AtomicBoolean(false);

    /* renamed from: o */
    private HandlerThread f43746o = new HandlerThread("video_handler_thread");

    /* renamed from: n */
    private HandlerC12664b f43745n = new HandlerC12664b(this.f43746o.getLooper());

    /* renamed from: q */
    private HandlerThread f43748q = new HandlerThread("audio_handler_thread");

    /* renamed from: p */
    private HandlerC12663a f43747p = new HandlerC12663a(this.f43748q.getLooper());

    public C12662x() {
        this.f43579g = new AtomicLong(0L);
        this.f43580h = new AtomicLong(0L);
        this.f43746o.start();
        this.f43748q.start();
    }

    /* renamed from: l */
    public synchronized void m29017l() {
        TXCLog.m29915i("VideoDecAndDemuxPreview", "start(), mCurrentState = " + this.f43753v);
        if (this.f43753v.get() == 2) {
            TXCLog.m29916e("VideoDecAndDemuxPreview", "start ignore, mCurrentState = " + this.f43753v.get());
            return;
        }
        this.f43743l.clear();
        this.f43736M.set(false);
        this.f43741R.set(true);
        this.f43739P.getAndSet(false);
        this.f43749r.getAndSet(false);
        this.f43750s.getAndSet(false);
        this.f43751t.getAndSet(false);
        this.f43752u.getAndSet(false);
        this.f43737N = null;
        this.f43756y = true;
        this.f43731H = -1L;
        if (this.f43753v.get() == 3) {
            TXCLog.m29915i("VideoDecAndDemuxPreview", "start(), state pause, seek then send MSG_VIDEO_DECODE_START and MSG_AUDIO_DECODE_START");
            this.f43753v.set(2);
            m29037b(this.f43579g.get());
            this.f43745n.sendEmptyMessage(102);
            if (m29166h()) {
                this.f43747p.sendEmptyMessage(202);
            }
        } else if (this.f43753v.get() == 4) {
            TXCLog.m29915i("VideoDecAndDemuxPreview", "start(), state preview at time, stop then start");
            m29015m();
            m29017l();
        } else {
            TXCLog.m29915i("VideoDecAndDemuxPreview", "start(), state init, seek then send MSG_VIDEO_DECODE_CONFIG and MSG_AUDIO_DECODE_CONFIG");
            this.f43753v.set(2);
            m29037b(this.f43579g.get());
            this.f43745n.sendEmptyMessage(101);
            if (m29166h()) {
                this.f43747p.sendEmptyMessage(201);
            }
        }
    }

    /* renamed from: m */
    public void m29015m() {
        if (this.f43753v.get() == 1) {
            TXCLog.m29916e("VideoDecAndDemuxPreview", "stop(), mCurrentState in stop, ignore");
            return;
        }
        this.f43753v.set(1);
        TXCLog.m29915i("VideoDecAndDemuxPreview", "stop(), send MSG_VIDEO_DECODE_STOP");
        this.f43745n.sendEmptyMessage(103);
        if (m29166h()) {
            TXCLog.m29915i("VideoDecAndDemuxPreview", "stop(), send MSG_AUDIO_DECODE_STOP");
            this.f43747p.sendEmptyMessage(203);
        }
    }

    /* renamed from: n */
    public synchronized void m29013n() {
        int i = this.f43753v.get();
        if (!(i == 3 || i == 1)) {
            this.f43753v.set(3);
            TXCLog.m29915i("VideoDecAndDemuxPreview", "pause(), send MSG_VIDEO_DECODE_PAUSE");
            this.f43745n.sendEmptyMessage(104);
            if (m29166h()) {
                TXCLog.m29915i("VideoDecAndDemuxPreview", "pause(), send MSG_AUDIO_DECODE_PAUSE");
                this.f43747p.sendEmptyMessage(204);
            }
            return;
        }
        TXCLog.m29916e("VideoDecAndDemuxPreview", "pause ignore, current state = " + i);
    }

    /* renamed from: o */
    public synchronized void m29011o() {
        int i = this.f43753v.get();
        if (!(i == 1 || i == 2 || i == 4)) {
            this.f43753v.set(2);
            TXCLog.m29915i("VideoDecAndDemuxPreview", "resume(), send MSG_VIDEO_DECODE_START");
            this.f43745n.sendEmptyMessage(102);
            if (m29166h()) {
                TXCLog.m29915i("VideoDecAndDemuxPreview", "resume(), send MSG_AUDIO_DECODE_START");
                this.f43747p.sendEmptyMessage(202);
            }
            return;
        }
        TXCLog.m29916e("VideoDecAndDemuxPreview", "resume ignore, state = " + i);
    }

    /* renamed from: a */
    public void m29043a(long j) {
        this.f43740Q = j * 1000;
        if (this.f43753v.get() == 3 || this.f43753v.get() == 4) {
            TXCLog.m29915i("VideoDecAndDemuxPreview", "previewAtTime, state = " + this.f43753v.get() + ", send MSG_VIDEO_DECODE_PREVIEW_START");
            this.f43753v.set(4);
            this.f43745n.sendEmptyMessage(5);
            return;
        }
        TXCLog.m29915i("VideoDecAndDemuxPreview", "previewAtTime, state = " + this.f43753v.get() + ", send MSG_VIDEO_DECODE_PREVIEW_CONFIG");
        this.f43753v.set(4);
        synchronized (this) {
            m29005r();
        }
        this.f43745n.sendEmptyMessage(6);
    }

    /* renamed from: a */
    public void m29038a(boolean z) {
        this.f43756y = z;
    }

    /* renamed from: a */
    public synchronized void m29042a(long j, long j2) {
        this.f43579g.getAndSet(j);
        this.f43580h.getAndSet(j2);
        m29005r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public void m29005r() {
        this.f43737N = null;
        this.f43755x = null;
        this.f43734K = -1L;
        this.f43735L = -1L;
        this.f43732I = -1L;
        this.f43733J = -1L;
        this.f43736M.set(false);
        TXCLog.m29917d("VideoDecAndDemuxPreview", "avsync video frame reset first systime " + this.f43733J);
        m29036b(this.f43725B, this.f43726C);
    }

    /* renamed from: b */
    public void m29036b(long j, long j2) {
        if (j == 0 && j2 == 0) {
            this.f43727D = 0;
        } else {
            this.f43727D = 3;
        }
        this.f43725B = j;
        this.f43726C = j2;
        this.f43728E = false;
    }

    /* renamed from: p */
    public int m29009p() {
        return this.f43573a.m28736f();
    }

    @Override // com.tencent.liteav.p374e.C12624c
    @TargetApi(18)
    /* renamed from: k */
    public void mo29019k() {
        HandlerThread handlerThread = this.f43746o;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        HandlerThread handlerThread2 = this.f43748q;
        if (handlerThread2 != null) {
            handlerThread2.quitSafely();
        }
        LongSparseArray<C12586e> longSparseArray = this.f43743l;
        if (longSparseArray != null) {
            longSparseArray.clear();
        }
        LongSparseArray<C12586e> longSparseArray2 = this.f43744m;
        if (longSparseArray2 != null) {
            longSparseArray2.clear();
        }
        this.f43754w = null;
        this.f43755x = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.liteav.e.x$b */
    /* loaded from: classes5.dex */
    public class HandlerC12664b extends Handler {
        public HandlerC12664b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 5) {
                try {
                    C12662x.this.f43573a.m28748a(C12662x.this.f43740Q);
                    C12586e c = C12662x.this.f43574b.mo27463c();
                    if (c != null) {
                        C12662x.this.f43574b.mo27468a(C12662x.this.f43573a.m28747a(c));
                        C12586e d = C12662x.this.f43574b.mo27462d();
                        if (d == null) {
                            TXCLog.m29916e("VideoDecAndDemuxPreview", "VideoDecodeHandler, preview at time, frame is null");
                            return;
                        }
                        d.m29320j(C12662x.this.m29170d());
                        d.m29318k(C12662x.this.m29169e());
                        d.m29330e(C12662x.this.m29009p());
                        if (C12571g.m29480a().m29478b() && d.m29331e() <= C12662x.this.f43579g.get()) {
                            C12662x.this.f43574b.m29211b(d);
                        }
                        C12662x.this.m29031c(d);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else if (i != 6) {
                switch (i) {
                    case 101:
                        TXCLog.m29915i("VideoDecAndDemuxPreview", "normal : configureVideo()");
                        C12662x.this.m29179a();
                        if (C12571g.m29480a().m29478b()) {
                            C12662x.this.f43573a.m28748a(C12662x.this.f43580h.get());
                            TXCLog.m29915i("VideoDecAndDemuxPreview", "VideoDecodeHandler, reverse, seekVideo time = " + C12662x.this.f43580h);
                        }
                        C12662x.this.f43745n.sendEmptyMessage(102);
                        return;
                    case 102:
                        try {
                            if (C12662x.this.f43734K >= 0) {
                                if (C12662x.this.f43737N.m29311p()) {
                                    TXCLog.m29915i("VideoDecAndDemuxPreview", "is end video frame, to stop decode");
                                    C12662x.this.m29031c(C12662x.this.f43737N);
                                    C12662x.this.f43745n.sendEmptyMessage(103);
                                    return;
                                } else if (C12662x.this.f43736M.get()) {
                                    C12662x.this.m29031c(C12662x.this.f43737N);
                                } else if (!C12662x.this.m29001t()) {
                                    C12662x.this.f43745n.sendEmptyMessageDelayed(102, 5L);
                                    return;
                                } else {
                                    C12662x.this.m29031c(C12662x.this.f43737N);
                                }
                            }
                            C12662x.this.m29000u();
                            C12586e s = C12662x.this.m29003s();
                            if (s == null) {
                                C12662x.this.f43745n.sendEmptyMessage(102);
                                return;
                            }
                            C12662x.this.f43737N = C12662x.this.m29035b(s);
                            if (C12662x.this.f43732I < 0) {
                                C12662x.this.f43732I = C12662x.this.f43734K;
                                if (C12662x.this.f43738O > 0) {
                                    C12662x.this.f43733J = C12662x.this.f43738O;
                                } else {
                                    C12662x.this.f43733J = System.currentTimeMillis();
                                }
                                TXCLog.m29917d("VideoDecAndDemuxPreview", "avsync first video frame ts : " + C12662x.this.f43732I + ", first systime : " + C12662x.this.f43733J + ", current systime " + System.currentTimeMillis());
                                C12662x.this.f43736M.set(true);
                                C12662x.this.f43745n.sendEmptyMessage(102);
                                return;
                            }
                            C12662x.this.f43736M.compareAndSet(true, false);
                            C12662x.this.f43745n.sendEmptyMessageDelayed(102, 5L);
                            return;
                        } catch (InterruptedException e2) {
                            e2.printStackTrace();
                            return;
                        }
                    case 103:
                        TXCLog.m29915i("VideoDecAndDemuxPreview", "VideoDecodeHandler, video decode stop!");
                        if (C12662x.this.f43751t.get() && C12662x.this.f43752u.get()) {
                            C12662x.this.f43753v.set(1);
                        }
                        C12662x.this.f43745n.removeMessages(102);
                        synchronized (C12662x.this) {
                            C12662x.this.m29005r();
                        }
                        if (C12662x.this.f43574b != null) {
                            C12662x.this.f43574b.mo27465b();
                            C12662x.this.f43574b = null;
                            return;
                        }
                        return;
                    case 104:
                        TXCLog.m29915i("VideoDecAndDemuxPreview", "video decode pause");
                        C12662x.this.f43745n.removeMessages(102);
                        synchronized (C12662x.this) {
                            C12662x.this.m29005r();
                        }
                        return;
                    default:
                        return;
                }
            } else {
                TXCLog.m29915i("VideoDecAndDemuxPreview", "preview at time : configureVideo()");
                C12662x.this.m29179a();
                C12662x.this.f43573a.m28748a(C12662x.this.f43740Q);
                C12662x.this.f43745n.sendEmptyMessage(5);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public C12586e m29035b(C12586e eVar) {
        if (!C12686g.m28851a().m28845c()) {
            eVar.m29338b(eVar.m29331e());
            return eVar;
        } else if (this.f43755x == null) {
            TXCLog.m29915i("VideoDecAndDemuxPreview", "processSpeedFrame, mLastVideoFrame is null, this is first frame, not to speed");
            return eVar;
        } else if (eVar.m29311p()) {
            TXCLog.m29915i("VideoDecAndDemuxPreview", "processSpeedFrame, this frame is end frame, not to speed");
            return eVar;
        } else {
            long t = this.f43755x.m29307t() + (((float) (eVar.m29331e() - this.f43755x.m29331e())) / C12686g.m28851a().m28849a(eVar.m29331e()));
            eVar.m29338b(t);
            this.f43734K = t / 1000;
            return eVar;
        }
    }

    /* renamed from: b */
    private synchronized void m29037b(long j) {
        if (this.f43739P.get()) {
            TXCLog.m29916e("VideoDecAndDemuxPreview", "seekPosition, had seeked");
            return;
        }
        TXCLog.m29917d("VideoDecAndDemuxPreview", "======================准备开始定位video和audio起点=====================开始时间mStartTime = " + this.f43579g);
        this.f43573a.m28748a(j);
        long p = this.f43573a.m28726p();
        this.f43573a.m28741c(p);
        long q = this.f43573a.m28725q();
        TXCLog.m29917d("VideoDecAndDemuxPreview", "======================定位结束=====================");
        TXCLog.m29917d("VideoDecAndDemuxPreview", "==============seekTime==========" + this.f43579g);
        TXCLog.m29917d("VideoDecAndDemuxPreview", "==============startVdts==========" + p);
        TXCLog.m29917d("VideoDecAndDemuxPreview", "==============startAdts==========" + q);
        this.f43739P.getAndSet(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m29031c(C12586e eVar) {
        if (this.f43578f != null) {
            this.f43578f.mo28941a(eVar);
        }
        this.f43755x = eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @AbstractC0209ag
    /* renamed from: s */
    public C12586e m29003s() {
        C12586e d = this.f43574b.mo27462d();
        if (d == null || d.m29312o() == null) {
            return null;
        }
        C12586e eVar = this.f43743l.get(d.m29331e());
        if (eVar != null) {
            d = this.f43574b.m29212a(eVar, d);
            if (C12571g.m29480a().m29478b()) {
                d.m29345a(eVar.m29305v());
            }
        } else {
            d.m29320j(m29170d());
            d.m29318k(m29169e());
        }
        if (d.m29331e() >= this.f43579g.get() || d.m29311p()) {
            if (d.m29331e() > this.f43580h.get()) {
                TXCLog.m29917d("VideoDecAndDemuxPreview", "VideoFrame pts :" + d.m29331e() + " after  duration (" + this.f43580h + ")");
                if (C12571g.m29480a().m29478b()) {
                    return null;
                }
                d = this.f43574b.m29211b(d);
            }
            if (d.m29311p()) {
                this.f43751t.getAndSet(true);
                TXCLog.m29917d("VideoDecAndDemuxPreview", "==================preview decode Video END==========================");
                if (!this.f43752u.get()) {
                    TXCLog.m29917d("VideoDecAndDemuxPreview", "-------------- preview Audio NOT END ----------------");
                    return d;
                }
                TXCLog.m29917d("VideoDecAndDemuxPreview", "================== VIDEO SEND END OF FILE ==========================" + d.toString());
            }
            this.f43737N = d;
            this.f43734K = this.f43737N.m29331e() / 1000;
            return d;
        }
        TXCLog.m29917d("VideoDecAndDemuxPreview", "VideoFrame pts :" + d.m29331e() + " before  startTime (" + this.f43579g + ")");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public boolean m29001t() {
        this.f43735L = System.currentTimeMillis();
        this.f43734K = this.f43737N.m29307t() / 1000;
        return Math.abs(this.f43734K - this.f43732I) < this.f43735L - this.f43733J;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public synchronized void m29000u() throws InterruptedException {
        boolean z;
        if (this.f43749r.get()) {
            TXCLog.m29916e("VideoDecAndDemuxPreview", "readVideoFrame, read video end of file, ignore");
            return;
        }
        C12586e c = this.f43574b.mo27463c();
        if (c != null) {
            if ((this.f43727D == 3 || this.f43727D == 2) && this.f43579g.get() <= this.f43725B && this.f43573a.m28724r() >= this.f43726C) {
                this.f43573a.m28748a(this.f43725B);
                this.f43727D--;
                this.f43728E = true;
            }
            C12586e a = this.f43573a.m28747a(c);
            if (this.f43724A <= 0) {
                this.f43724A = m29164j();
                if (this.f43724A != 0) {
                    this.f43730G = (1000 / this.f43724A) * 1000;
                }
            }
            if (this.f43728E) {
                a.m29345a(this.f43729F + this.f43730G);
            }
            this.f43729F = a.m29331e();
            if (this.f43731H < 0) {
                this.f43731H = this.f43729F;
            }
            if (C12571g.m29480a().m29478b()) {
                if (a.m29311p()) {
                    this.f43729F = m29176a(a);
                    this.f43731H = this.f43729F;
                }
                z = m29178a(this.f43729F, this.f43730G, a);
                if (!z) {
                    long abs = Math.abs(this.f43731H - this.f43729F);
                    TXCLog.m29915i("VideoDecAndDemuxPreview", "reverse newVPts = " + abs + ", mFirstVideoReadPTS = " + this.f43731H + ", curFixFrame.getSampleTime() = " + this.f43729F);
                    a.m29345a(abs);
                    a.m29335c(abs);
                    a.m29332d(this.f43729F);
                }
            } else {
                z = this.f43573a.m28740c(a);
            }
            if (z) {
                this.f43749r.set(true);
                TXCLog.m29917d("VideoDecAndDemuxPreview", "read video end");
            }
            this.f43743l.put(a.m29331e(), a);
            this.f43574b.mo27468a(a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.liteav.e.x$a */
    /* loaded from: classes5.dex */
    public class HandlerC12663a extends Handler {
        public HandlerC12663a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 201:
                    C12662x.this.m29172b();
                    C12662x.this.f43747p.sendEmptyMessage(202);
                    return;
                case 202:
                    TXCLog.m29915i("VideoDecAndDemuxPreview", "avsync audio frame start AudioDecodeHandler, mCurrentState = " + C12662x.this.f43753v + ", mAudioDecodeEOF = " + C12662x.this.f43752u);
                    while (C12662x.this.f43753v.get() != 1 && !C12662x.this.f43752u.get()) {
                        try {
                            if (C12662x.this.f43753v.get() == 3) {
                                C12662x.this.f43754w = null;
                                C12662x.this.f43738O = -1L;
                                Thread.sleep(10L);
                            } else if (C12662x.this.f43756y) {
                                C12662x.this.m28999v();
                                C12662x.this.m28998w();
                            }
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                            if (C12662x.this.f43753v.get() == 1) {
                            }
                        }
                    }
                    C12662x.this.f43754w = null;
                    C12662x.this.f43738O = -1L;
                    if (C12662x.this.f43753v.get() == 1) {
                        TXCLog.m29917d("VideoDecAndDemuxPreview", "AudioDecodeHandler, loop decode end state is init, ignore to stop");
                        return;
                    }
                    TXCLog.m29915i("VideoDecAndDemuxPreview", "AudioDecodeHandler, in MSG_AUDIO_DECODE_START, send MSG_AUDIO_DECODE_STOP");
                    C12662x.this.f43747p.sendEmptyMessage(203);
                    return;
                case 203:
                    TXCLog.m29915i("VideoDecAndDemuxPreview", "AudioDecodeHandler, audio decode stop!");
                    C12662x.this.f43747p.removeMessages(202);
                    if (C12662x.this.f43575c != null) {
                        C12662x.this.f43575c.mo27465b();
                        C12662x.this.f43575c = null;
                        return;
                    }
                    return;
                case 204:
                    C12662x.this.f43754w = null;
                    C12662x.this.f43738O = -1L;
                    C12662x.this.f43747p.removeMessages(202);
                    return;
                default:
                    return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public synchronized void m28999v() {
        if (!this.f43750s.get()) {
            C12586e c = this.f43575c.mo27463c();
            if (c != null) {
                C12586e b = this.f43573a.m28743b(c);
                if (this.f43573a.m28738d(b)) {
                    this.f43750s.set(true);
                    TXCLog.m29917d("VideoDecAndDemuxPreview", "audio endOfFile:" + this.f43750s.get());
                    TXCLog.m29917d("VideoDecAndDemuxPreview", "read audio end");
                }
                this.f43744m.put(b.m29331e(), b);
                this.f43575c.mo27468a(b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w */
    public synchronized void m28998w() {
        C12586e d = this.f43575c.mo27462d();
        if (d != null) {
            if (this.f43575c.m28719e() && this.f43741R.get()) {
                MediaFormat f = m29168f();
                f.setInteger("sample-rate", d.m29321j());
                C12573i.m29459a().m29457a(f);
                this.f43741R.set(false);
            }
            if (d.m29312o() != null) {
                C12586e eVar = this.f43744m.get(d.m29331e());
                C12586e a = eVar != null ? this.f43575c.m28722a(eVar, d) : d;
                if (a != null) {
                    if (a.m29331e() >= this.f43579g.get() || a.m29311p()) {
                        if (a.m29331e() > this.f43580h.get()) {
                            TXCLog.m29917d("VideoDecAndDemuxPreview", "AudioFrame pts :" + a.m29331e() + " after  duration (" + this.f43580h + ")");
                            a = this.f43575c.m28720b(a);
                        }
                        if (a.m29311p()) {
                            this.f43752u.set(true);
                            TXCLog.m29917d("VideoDecAndDemuxPreview", "==================preview decode Audio END==========================");
                            if (!this.f43751t.get()) {
                                TXCLog.m29917d("VideoDecAndDemuxPreview", "-------------- preview VIDEO NOT END ----------------");
                                return;
                            }
                            TXCLog.m29917d("VideoDecAndDemuxPreview", "================== AUDIO SEND END OF FILE ==========================" + a.toString());
                        }
                        if (this.f43754w == null) {
                            this.f43754w = d;
                            this.f43738O = System.currentTimeMillis();
                            TXCLog.m29917d("VideoDecAndDemuxPreview", "avsync first audio frame ts : " + this.f43754w.m29331e() + ", first systime : " + this.f43738O);
                        }
                        if (this.f43757z == -1) {
                            this.f43757z = System.currentTimeMillis();
                        }
                        if (this.f43577e != null) {
                            this.f43577e.mo28940a(a);
                        }
                        this.f43754w = a;
                        this.f43757z = System.currentTimeMillis();
                        return;
                    }
                    TXCLog.m29917d("VideoDecAndDemuxPreview", "AudioFrame pts :" + a.m29331e() + " before  startTime (" + this.f43579g + ")");
                }
            }
        }
    }

    /* renamed from: q */
    public boolean m29007q() {
        return this.f43751t.get();
    }
}
