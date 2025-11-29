package com.tencent.liteav.e;

import android.annotation.TargetApi;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.Nullable;
import android.util.LongSparseArray;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.c.g;
import com.tencent.liteav.c.i;
import com.tencent.liteav.d.e;
import com.tencent.liteav.g.f;
import com.tencent.smtt.sdk.TbsListener;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: VideoDecAndDemuxPreview.java */
@TargetApi(16)
/* loaded from: classes3.dex */
public class x extends c {
    private int A;
    private int D;
    private long F;
    private int G;
    private e N;
    private long Q;
    private e w;
    private e x;
    private final String k = "VideoDecAndDemuxPreview";
    private volatile boolean y = true;
    private long z = -1;
    private long B = 0;
    private long C = 0;
    private boolean E = false;
    private long H = -1;
    private long I = -1;
    private long J = -1;
    private long K = -1;
    private long L = -1;
    private long O = -1;
    private LongSparseArray<e> m = new LongSparseArray<>();
    private LongSparseArray<e> l = new LongSparseArray<>();
    private AtomicInteger v = new AtomicInteger(1);
    private AtomicBoolean r = new AtomicBoolean(false);
    private AtomicBoolean s = new AtomicBoolean(false);
    private AtomicBoolean R = new AtomicBoolean(false);
    private AtomicBoolean t = new AtomicBoolean(false);
    private AtomicBoolean u = new AtomicBoolean(false);
    private AtomicBoolean M = new AtomicBoolean(false);
    private AtomicBoolean P = new AtomicBoolean(false);
    private HandlerThread o = new HandlerThread("video_handler_thread");
    private b n = new b(this.o.getLooper());
    private HandlerThread q = new HandlerThread("audio_handler_thread");
    private a p = new a(this.q.getLooper());

    public x() {
        this.g = new AtomicLong(0L);
        this.h = new AtomicLong(0L);
        this.o.start();
        this.q.start();
    }

    public synchronized void l() {
        TXCLog.i("VideoDecAndDemuxPreview", "start(), mCurrentState = " + this.v);
        if (this.v.get() == 2) {
            TXCLog.e("VideoDecAndDemuxPreview", "start ignore, mCurrentState = " + this.v.get());
            return;
        }
        this.l.clear();
        this.M.set(false);
        this.R.set(true);
        this.P.getAndSet(false);
        this.r.getAndSet(false);
        this.s.getAndSet(false);
        this.t.getAndSet(false);
        this.u.getAndSet(false);
        this.N = null;
        this.y = true;
        this.H = -1L;
        if (this.v.get() == 3) {
            TXCLog.i("VideoDecAndDemuxPreview", "start(), state pause, seek then send MSG_VIDEO_DECODE_START and MSG_AUDIO_DECODE_START");
            this.v.set(2);
            b(this.g.get());
            this.n.sendEmptyMessage(102);
            if (h()) {
                this.p.sendEmptyMessage(TbsListener.ErrorCode.APK_PATH_ERROR);
            }
        } else if (this.v.get() == 4) {
            TXCLog.i("VideoDecAndDemuxPreview", "start(), state preview at time, stop then start");
            m();
            l();
        } else {
            TXCLog.i("VideoDecAndDemuxPreview", "start(), state init, seek then send MSG_VIDEO_DECODE_CONFIG and MSG_AUDIO_DECODE_CONFIG");
            this.v.set(2);
            b(this.g.get());
            this.n.sendEmptyMessage(101);
            if (h()) {
                this.p.sendEmptyMessage(TbsListener.ErrorCode.EXCEED_UNZIP_RETRY_NUM);
            }
        }
    }

    public void m() {
        if (this.v.get() == 1) {
            TXCLog.e("VideoDecAndDemuxPreview", "stop(), mCurrentState in stop, ignore");
            return;
        }
        this.v.set(1);
        TXCLog.i("VideoDecAndDemuxPreview", "stop(), send MSG_VIDEO_DECODE_STOP");
        this.n.sendEmptyMessage(103);
        if (h()) {
            TXCLog.i("VideoDecAndDemuxPreview", "stop(), send MSG_AUDIO_DECODE_STOP");
            this.p.sendEmptyMessage(TbsListener.ErrorCode.APK_VERSION_ERROR);
        }
    }

    public synchronized void n() {
        int i = this.v.get();
        if (!(i == 3 || i == 1)) {
            this.v.set(3);
            TXCLog.i("VideoDecAndDemuxPreview", "pause(), send MSG_VIDEO_DECODE_PAUSE");
            this.n.sendEmptyMessage(104);
            if (h()) {
                TXCLog.i("VideoDecAndDemuxPreview", "pause(), send MSG_AUDIO_DECODE_PAUSE");
                this.p.sendEmptyMessage(TbsListener.ErrorCode.APK_INVALID);
            }
            return;
        }
        TXCLog.e("VideoDecAndDemuxPreview", "pause ignore, current state = " + i);
    }

    public synchronized void o() {
        int i = this.v.get();
        if (!(i == 1 || i == 2 || i == 4)) {
            this.v.set(2);
            TXCLog.i("VideoDecAndDemuxPreview", "resume(), send MSG_VIDEO_DECODE_START");
            this.n.sendEmptyMessage(102);
            if (h()) {
                TXCLog.i("VideoDecAndDemuxPreview", "resume(), send MSG_AUDIO_DECODE_START");
                this.p.sendEmptyMessage(TbsListener.ErrorCode.APK_PATH_ERROR);
            }
            return;
        }
        TXCLog.e("VideoDecAndDemuxPreview", "resume ignore, state = " + i);
    }

    public void a(long j) {
        this.Q = j * 1000;
        if (this.v.get() == 3 || this.v.get() == 4) {
            TXCLog.i("VideoDecAndDemuxPreview", "previewAtTime, state = " + this.v.get() + ", send MSG_VIDEO_DECODE_PREVIEW_START");
            this.v.set(4);
            this.n.sendEmptyMessage(5);
            return;
        }
        TXCLog.i("VideoDecAndDemuxPreview", "previewAtTime, state = " + this.v.get() + ", send MSG_VIDEO_DECODE_PREVIEW_CONFIG");
        this.v.set(4);
        synchronized (this) {
            r();
        }
        this.n.sendEmptyMessage(6);
    }

    public void a(boolean z) {
        this.y = z;
    }

    public synchronized void a(long j, long j2) {
        this.g.getAndSet(j);
        this.h.getAndSet(j2);
        r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        this.N = null;
        this.x = null;
        this.K = -1L;
        this.L = -1L;
        this.I = -1L;
        this.J = -1L;
        this.M.set(false);
        TXCLog.d("VideoDecAndDemuxPreview", "avsync video frame reset first systime " + this.J);
        b(this.B, this.C);
    }

    public void b(long j, long j2) {
        if (j == 0 && j2 == 0) {
            this.D = 0;
        } else {
            this.D = 3;
        }
        this.B = j;
        this.C = j2;
        this.E = false;
    }

    public int p() {
        return this.f1049a.f();
    }

    @Override // com.tencent.liteav.e.c
    @TargetApi(18)
    public void k() {
        HandlerThread handlerThread = this.o;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        HandlerThread handlerThread2 = this.q;
        if (handlerThread2 != null) {
            handlerThread2.quitSafely();
        }
        LongSparseArray<e> longSparseArray = this.l;
        if (longSparseArray != null) {
            longSparseArray.clear();
        }
        LongSparseArray<e> longSparseArray2 = this.m;
        if (longSparseArray2 != null) {
            longSparseArray2.clear();
        }
        this.w = null;
        this.x = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoDecAndDemuxPreview.java */
    /* loaded from: classes3.dex */
    public class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 5) {
                try {
                    x.this.f1049a.a(x.this.Q);
                    e c = x.this.f1050b.c();
                    if (c != null) {
                        x.this.f1050b.a(x.this.f1049a.a(c));
                        e d = x.this.f1050b.d();
                        if (d == null) {
                            TXCLog.e("VideoDecAndDemuxPreview", "VideoDecodeHandler, preview at time, frame is null");
                            return;
                        }
                        d.j(x.this.d());
                        d.k(x.this.e());
                        d.e(x.this.p());
                        if (g.a().b() && d.e() <= x.this.g.get()) {
                            x.this.f1050b.b(d);
                        }
                        x.this.c(d);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else if (i != 6) {
                switch (i) {
                    case 101:
                        TXCLog.i("VideoDecAndDemuxPreview", "normal : configureVideo()");
                        x.this.a();
                        if (g.a().b()) {
                            x xVar = x.this;
                            xVar.f1049a.a(xVar.h.get());
                            TXCLog.i("VideoDecAndDemuxPreview", "VideoDecodeHandler, reverse, seekVideo time = " + x.this.h);
                        }
                        x.this.n.sendEmptyMessage(102);
                        return;
                    case 102:
                        try {
                            if (x.this.K >= 0) {
                                if (x.this.N.p()) {
                                    TXCLog.i("VideoDecAndDemuxPreview", "is end video frame, to stop decode");
                                    x.this.c(x.this.N);
                                    x.this.n.sendEmptyMessage(103);
                                    return;
                                } else if (x.this.M.get()) {
                                    x.this.c(x.this.N);
                                } else if (!x.this.t()) {
                                    x.this.n.sendEmptyMessageDelayed(102, 5L);
                                    return;
                                } else {
                                    x.this.c(x.this.N);
                                }
                            }
                            x.this.u();
                            e s = x.this.s();
                            if (s == null) {
                                x.this.n.sendEmptyMessage(102);
                                return;
                            }
                            x.this.N = x.this.b(s);
                            if (x.this.I < 0) {
                                x.this.I = x.this.K;
                                if (x.this.O > 0) {
                                    x.this.J = x.this.O;
                                } else {
                                    x.this.J = System.currentTimeMillis();
                                }
                                TXCLog.d("VideoDecAndDemuxPreview", "avsync first video frame ts : " + x.this.I + ", first systime : " + x.this.J + ", current systime " + System.currentTimeMillis());
                                x.this.M.set(true);
                                x.this.n.sendEmptyMessage(102);
                                return;
                            }
                            x.this.M.compareAndSet(true, false);
                            x.this.n.sendEmptyMessageDelayed(102, 5L);
                            return;
                        } catch (InterruptedException e2) {
                            e2.printStackTrace();
                            return;
                        }
                    case 103:
                        TXCLog.i("VideoDecAndDemuxPreview", "VideoDecodeHandler, video decode stop!");
                        if (x.this.t.get() && x.this.u.get()) {
                            x.this.v.set(1);
                        }
                        x.this.n.removeMessages(102);
                        synchronized (x.this) {
                            x.this.r();
                        }
                        ac acVar = x.this.f1050b;
                        if (acVar != null) {
                            acVar.b();
                            x.this.f1050b = null;
                            return;
                        }
                        return;
                    case 104:
                        TXCLog.i("VideoDecAndDemuxPreview", "video decode pause");
                        x.this.n.removeMessages(102);
                        synchronized (x.this) {
                            x.this.r();
                        }
                        return;
                    default:
                        return;
                }
            } else {
                TXCLog.i("VideoDecAndDemuxPreview", "preview at time : configureVideo()");
                x.this.a();
                x xVar2 = x.this;
                xVar2.f1049a.a(xVar2.Q);
                x.this.n.sendEmptyMessage(5);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public e b(e eVar) {
        if (!com.tencent.liteav.f.g.a().c()) {
            eVar.b(eVar.e());
            return eVar;
        } else if (this.x == null) {
            TXCLog.i("VideoDecAndDemuxPreview", "processSpeedFrame, mLastVideoFrame is null, this is first frame, not to speed");
            return eVar;
        } else if (eVar.p()) {
            TXCLog.i("VideoDecAndDemuxPreview", "processSpeedFrame, this frame is end frame, not to speed");
            return eVar;
        } else {
            long t = this.x.t() + (((float) (eVar.e() - this.x.e())) / com.tencent.liteav.f.g.a().a(eVar.e()));
            eVar.b(t);
            this.K = t / 1000;
            return eVar;
        }
    }

    private synchronized void b(long j) {
        if (this.P.get()) {
            TXCLog.e("VideoDecAndDemuxPreview", "seekPosition, had seeked");
            return;
        }
        TXCLog.d("VideoDecAndDemuxPreview", "======================准备开始定位video和audio起点=====================开始时间mStartTime = " + this.g);
        this.f1049a.a(j);
        long p = this.f1049a.p();
        this.f1049a.c(p);
        long q = this.f1049a.q();
        TXCLog.d("VideoDecAndDemuxPreview", "======================定位结束=====================");
        TXCLog.d("VideoDecAndDemuxPreview", "==============seekTime==========" + this.g);
        TXCLog.d("VideoDecAndDemuxPreview", "==============startVdts==========" + p);
        TXCLog.d("VideoDecAndDemuxPreview", "==============startAdts==========" + q);
        this.P.getAndSet(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(e eVar) {
        k kVar = this.f;
        if (kVar != null) {
            kVar.a(eVar);
        }
        this.x = eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public e s() {
        e d = this.f1050b.d();
        if (d == null || d.o() == null) {
            return null;
        }
        e eVar = this.l.get(d.e());
        if (eVar != null) {
            d = this.f1050b.a(eVar, d);
            if (g.a().b()) {
                d.a(eVar.v());
            }
        } else {
            d.j(d());
            d.k(e());
        }
        if (d.e() >= this.g.get() || d.p()) {
            if (d.e() > this.h.get()) {
                TXCLog.d("VideoDecAndDemuxPreview", "VideoFrame pts :" + d.e() + " after  duration (" + this.h + ")");
                if (g.a().b()) {
                    return null;
                }
                d = this.f1050b.b(d);
            }
            if (d.p()) {
                this.t.getAndSet(true);
                TXCLog.d("VideoDecAndDemuxPreview", "==================preview decode Video END==========================");
                if (!this.u.get()) {
                    TXCLog.d("VideoDecAndDemuxPreview", "-------------- preview Audio NOT END ----------------");
                    return d;
                }
                TXCLog.d("VideoDecAndDemuxPreview", "================== VIDEO SEND END OF FILE ==========================" + d.toString());
            }
            this.N = d;
            this.K = this.N.e() / 1000;
            return d;
        }
        TXCLog.d("VideoDecAndDemuxPreview", "VideoFrame pts :" + d.e() + " before  startTime (" + this.g + ")");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean t() {
        this.L = System.currentTimeMillis();
        this.K = this.N.t() / 1000;
        return Math.abs(this.K - this.I) < this.L - this.J;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void u() throws InterruptedException {
        boolean z;
        if (this.r.get()) {
            TXCLog.e("VideoDecAndDemuxPreview", "readVideoFrame, read video end of file, ignore");
            return;
        }
        e c = this.f1050b.c();
        if (c != null) {
            if ((this.D == 3 || this.D == 2) && this.g.get() <= this.B && this.f1049a.r() >= this.C) {
                this.f1049a.a(this.B);
                this.D--;
                this.E = true;
            }
            e a2 = this.f1049a.a(c);
            if (this.A <= 0) {
                this.A = j();
                if (this.A != 0) {
                    this.G = (1000 / this.A) * 1000;
                }
            }
            if (this.E) {
                a2.a(this.F + this.G);
            }
            this.F = a2.e();
            if (this.H < 0) {
                this.H = this.F;
            }
            if (g.a().b()) {
                if (a2.p()) {
                    this.F = a(a2);
                    this.H = this.F;
                }
                z = a(this.F, this.G, a2);
                if (!z) {
                    long abs = Math.abs(this.H - this.F);
                    TXCLog.i("VideoDecAndDemuxPreview", "reverse newVPts = " + abs + ", mFirstVideoReadPTS = " + this.H + ", curFixFrame.getSampleTime() = " + this.F);
                    a2.a(abs);
                    a2.c(abs);
                    a2.d(this.F);
                }
            } else {
                z = this.f1049a.c(a2);
            }
            if (z) {
                this.r.set(true);
                TXCLog.d("VideoDecAndDemuxPreview", "read video end");
            }
            this.l.put(a2.e(), a2);
            this.f1050b.a(a2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoDecAndDemuxPreview.java */
    /* loaded from: classes3.dex */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case TbsListener.ErrorCode.EXCEED_UNZIP_RETRY_NUM /* 201 */:
                    x.this.b();
                    x.this.p.sendEmptyMessage(TbsListener.ErrorCode.APK_PATH_ERROR);
                    return;
                case TbsListener.ErrorCode.APK_PATH_ERROR /* 202 */:
                    TXCLog.i("VideoDecAndDemuxPreview", "avsync audio frame start AudioDecodeHandler, mCurrentState = " + x.this.v + ", mAudioDecodeEOF = " + x.this.u);
                    while (x.this.v.get() != 1 && !x.this.u.get()) {
                        try {
                            if (x.this.v.get() == 3) {
                                x.this.w = null;
                                x.this.O = -1L;
                                Thread.sleep(10L);
                            } else if (x.this.y) {
                                x.this.v();
                                x.this.w();
                            }
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                            if (x.this.v.get() == 1) {
                            }
                        }
                    }
                    x.this.w = null;
                    x.this.O = -1L;
                    if (x.this.v.get() == 1) {
                        TXCLog.d("VideoDecAndDemuxPreview", "AudioDecodeHandler, loop decode end state is init, ignore to stop");
                        return;
                    }
                    TXCLog.i("VideoDecAndDemuxPreview", "AudioDecodeHandler, in MSG_AUDIO_DECODE_START, send MSG_AUDIO_DECODE_STOP");
                    x.this.p.sendEmptyMessage(TbsListener.ErrorCode.APK_VERSION_ERROR);
                    return;
                case TbsListener.ErrorCode.APK_VERSION_ERROR /* 203 */:
                    TXCLog.i("VideoDecAndDemuxPreview", "AudioDecodeHandler, audio decode stop!");
                    x.this.p.removeMessages(TbsListener.ErrorCode.APK_PATH_ERROR);
                    f fVar = x.this.c;
                    if (fVar != null) {
                        fVar.b();
                        x.this.c = null;
                        return;
                    }
                    return;
                case TbsListener.ErrorCode.APK_INVALID /* 204 */:
                    x.this.w = null;
                    x.this.O = -1L;
                    x.this.p.removeMessages(TbsListener.ErrorCode.APK_PATH_ERROR);
                    return;
                default:
                    return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void v() {
        if (!this.s.get()) {
            e c = this.c.c();
            if (c != null) {
                e b2 = this.f1049a.b(c);
                if (this.f1049a.d(b2)) {
                    this.s.set(true);
                    TXCLog.d("VideoDecAndDemuxPreview", "audio endOfFile:" + this.s.get());
                    TXCLog.d("VideoDecAndDemuxPreview", "read audio end");
                }
                this.m.put(b2.e(), b2);
                this.c.a(b2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void w() {
        e d = this.c.d();
        if (d != null) {
            if (this.c.e() && this.R.get()) {
                MediaFormat f = f();
                f.setInteger("sample-rate", d.j());
                i.a().a(f);
                this.R.set(false);
            }
            if (d.o() != null) {
                e eVar = this.m.get(d.e());
                e a2 = eVar != null ? this.c.a(eVar, d) : d;
                if (a2 != null) {
                    if (a2.e() >= this.g.get() || a2.p()) {
                        if (a2.e() > this.h.get()) {
                            TXCLog.d("VideoDecAndDemuxPreview", "AudioFrame pts :" + a2.e() + " after  duration (" + this.h + ")");
                            a2 = this.c.b(a2);
                        }
                        if (a2.p()) {
                            this.u.set(true);
                            TXCLog.d("VideoDecAndDemuxPreview", "==================preview decode Audio END==========================");
                            if (!this.t.get()) {
                                TXCLog.d("VideoDecAndDemuxPreview", "-------------- preview VIDEO NOT END ----------------");
                                return;
                            }
                            TXCLog.d("VideoDecAndDemuxPreview", "================== AUDIO SEND END OF FILE ==========================" + a2.toString());
                        }
                        if (this.w == null) {
                            this.w = d;
                            this.O = System.currentTimeMillis();
                            TXCLog.d("VideoDecAndDemuxPreview", "avsync first audio frame ts : " + this.w.e() + ", first systime : " + this.O);
                        }
                        if (this.z == -1) {
                            this.z = System.currentTimeMillis();
                        }
                        if (this.e != null) {
                            this.e.a(a2);
                        }
                        this.w = a2;
                        this.z = System.currentTimeMillis();
                        return;
                    }
                    TXCLog.d("VideoDecAndDemuxPreview", "AudioFrame pts :" + a2.e() + " before  startTime (" + this.g + ")");
                }
            }
        }
    }

    public boolean q() {
        return this.t.get();
    }
}
