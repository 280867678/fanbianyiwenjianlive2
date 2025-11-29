package com.tencent.liteav.e;

import android.annotation.TargetApi;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.Nullable;
import android.util.Log;
import android.util.LongSparseArray;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.c.g;
import com.tencent.liteav.d.e;
import com.tencent.liteav.g.f;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: BasicVideoDecDemuxGenerater.java */
@TargetApi(16)
/* loaded from: classes3.dex */
public abstract class d extends c {
    protected a A;
    protected HandlerThread B;
    protected e D;
    protected e E;
    protected int F;
    protected int I;
    protected long K;
    protected int L;
    protected List<Long> R;
    protected int S;
    protected int T;
    protected AtomicBoolean U;
    private com.tencent.liteav.g.e X;
    private long Y;
    private long Z;
    protected b y;
    protected HandlerThread z;
    private final String V = "BasicVideoDecDemuxGenerater";
    protected final int k = 5;
    protected final int l = 6;
    protected final int m = 7;
    protected final int n = 8;
    protected final int o = 9;
    protected final int p = 10;
    protected final int q = 11;
    protected volatile boolean C = true;
    protected long G = 0;
    protected long H = 0;
    protected boolean J = false;
    protected long M = -1;
    protected long N = -1;
    protected long O = -1;
    private long W = -1;
    protected LongSparseArray<e> s = new LongSparseArray<>();
    protected LongSparseArray<e> r = new LongSparseArray<>();
    protected AtomicInteger x = new AtomicInteger(1);
    protected AtomicBoolean t = new AtomicBoolean(false);
    protected AtomicBoolean u = new AtomicBoolean(false);
    protected AtomicBoolean v = new AtomicBoolean(false);
    protected AtomicBoolean w = new AtomicBoolean(false);
    protected AtomicBoolean P = new AtomicBoolean(false);
    protected AtomicBoolean Q = new AtomicBoolean(false);

    public abstract void a(boolean z);

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void l();

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void m();

    public d() {
        this.g = new AtomicLong(0L);
        this.h = new AtomicLong(0L);
    }

    public int n() {
        return this.f1049a.f();
    }

    /* compiled from: BasicVideoDecDemuxGenerater.java */
    /* loaded from: classes3.dex */
    protected class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            e c;
            int i = message.what;
            switch (i) {
                case 5:
                    List<Long> list = d.this.R;
                    if (list != null && list.size() != 0) {
                        d.this.a();
                        d dVar = d.this;
                        dVar.S = 0;
                        dVar.T = 0;
                        dVar.y.sendEmptyMessage(6);
                        return;
                    }
                    return;
                case 6:
                    d dVar2 = d.this;
                    if (dVar2.T < dVar2.R.size()) {
                        if (d.this.W < 0) {
                            d dVar3 = d.this;
                            if (dVar3.S < dVar3.R.size()) {
                                d dVar4 = d.this;
                                dVar4.W = dVar4.R.get(dVar4.S).longValue();
                                d dVar5 = d.this;
                                dVar5.f1049a.a(dVar5.W);
                                TXCLog.i("BasicVideoDecDemuxGenerater", "VideoDecodeHandler, get pts = " + d.this.W + ", mVideoGivenPtsInputIndex = " + d.this.S);
                            } else {
                                d.this.W = 0L;
                            }
                        }
                        if (d.this.W >= 0 && (c = d.this.f1050b.c()) != null) {
                            d dVar6 = d.this;
                            if (dVar6.S < dVar6.R.size()) {
                                d dVar7 = d.this;
                                dVar7.S++;
                                d.this.f1050b.a(dVar7.f1049a.a(c));
                                TXCLog.i("BasicVideoDecDemuxGenerater", "VideoDecodeHandler, freeFrame exist");
                            } else {
                                TXCLog.i("BasicVideoDecDemuxGenerater", "VideoDecodeHandler, isReadGivenTimeEnd, set end flag");
                                c.a(0L);
                                c.c(4);
                                d.this.f1050b.a(c);
                            }
                            d.this.W = -1L;
                        }
                        if (!d.this.U.get()) {
                            d.this.y.sendEmptyMessageDelayed(6, 5L);
                            return;
                        }
                        e d = d.this.f1050b.d();
                        if (d == null) {
                            d.this.y.sendEmptyMessageDelayed(6, 5L);
                            return;
                        }
                        d.e(d.this.n());
                        d.j(d.this.d());
                        d.k(d.this.e());
                        d.this.c(d);
                        d dVar8 = d.this;
                        dVar8.T++;
                        dVar8.U.set(false);
                        d dVar9 = d.this;
                        if (dVar9.T >= dVar9.R.size()) {
                            TXCLog.i("BasicVideoDecDemuxGenerater", "VideoDecodeHandler, decode end");
                            d.this.y.sendEmptyMessage(7);
                            return;
                        }
                        d.this.y.sendEmptyMessageDelayed(6, 5L);
                        return;
                    }
                    return;
                case 7:
                    d.this.y.removeMessages(6);
                    ac acVar = d.this.f1050b;
                    if (acVar != null) {
                        acVar.b();
                        d.this.f1050b = null;
                    }
                    d.this.x.set(1);
                    return;
                case 8:
                    List<Long> list2 = d.this.R;
                    if (list2 != null && list2.size() != 0) {
                        d.this.q();
                        d.this.a();
                        d dVar10 = d.this;
                        dVar10.S = 0;
                        dVar10.T = 0;
                        dVar10.Y = 0L;
                        d.this.Z = 0L;
                        sendEmptyMessage(9);
                        return;
                    }
                    return;
                case 9:
                    d dVar11 = d.this;
                    if (dVar11.T < dVar11.R.size()) {
                        d dVar12 = d.this;
                        if (dVar12.S < dVar12.R.size()) {
                            d dVar13 = d.this;
                            dVar13.W = dVar13.R.get(dVar13.S).longValue();
                            if (d.this.Y >= d.this.W) {
                                TXCLog.i("BasicVideoDecDemuxGenerater", "seek lastSyncTime:" + d.this.Z + ",index:" + d.this.S);
                                d dVar14 = d.this;
                                dVar14.f1049a.b(dVar14.Z);
                                sendEmptyMessage(10);
                                d dVar15 = d.this;
                                dVar15.Y = dVar15.Z;
                                return;
                            }
                            d dVar16 = d.this;
                            dVar16.Z = dVar16.Y;
                            d.this.X.b(d.this.Z + 1);
                            d dVar17 = d.this;
                            dVar17.Y = dVar17.X.p();
                            TXCLog.i("BasicVideoDecDemuxGenerater", "nextSyncTime:" + d.this.Y + ",lastSyncTime" + d.this.Z + ",mGivenPts:" + d.this.W);
                            if (d.this.Y == -1 || d.this.Y == d.this.Z) {
                                d dVar18 = d.this;
                                dVar18.Y = dVar18.Z;
                                TXCLog.i("BasicVideoDecDemuxGenerater", "seek lastSyncTime:" + d.this.Z + ",index:" + d.this.S);
                                sendEmptyMessage(10);
                                return;
                            }
                            sendEmptyMessage(9);
                            return;
                        }
                        sendEmptyMessage(11);
                        return;
                    }
                    return;
                case 10:
                    try {
                        if (d.this.f1050b != null) {
                            d.this.s();
                            e r = d.this.r();
                            if (r == null) {
                                sendEmptyMessageDelayed(10, 5L);
                                return;
                            }
                            r.j(d.this.d());
                            r.k(d.this.e());
                            if (r.p()) {
                                d.this.c(r);
                                sendEmptyMessage(11);
                                return;
                            } else if (r.e() >= d.this.W) {
                                d.this.c(r);
                                d.this.S++;
                                sendEmptyMessage(9);
                                return;
                            } else {
                                sendEmptyMessage(10);
                                return;
                            }
                        } else {
                            return;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        return;
                    }
                case 11:
                    d.this.y.removeMessages(10);
                    ac acVar2 = d.this.f1050b;
                    if (acVar2 != null) {
                        acVar2.b();
                        d.this.f1050b = null;
                    }
                    d.this.x.set(1);
                    return;
                default:
                    switch (i) {
                        case 101:
                            d.this.a();
                            if (g.a().b()) {
                                d dVar19 = d.this;
                                dVar19.f1049a.a(dVar19.h.get());
                                TXCLog.i("BasicVideoDecDemuxGenerater", "VideoDecodeHandler, reverse, seekVideo time = " + d.this.h);
                            }
                            d.this.y.sendEmptyMessage(102);
                            return;
                        case 102:
                            try {
                                if (d.this.f1050b != null) {
                                    d.this.s();
                                    e r2 = d.this.r();
                                    if (r2 == null) {
                                        d.this.y.sendEmptyMessage(102);
                                        return;
                                    }
                                    e e2 = d.this.e(r2);
                                    if (e2.p()) {
                                        TXCLog.i("BasicVideoDecDemuxGenerater", "is end video frame, to stop decode, mAudioDecodeEOF = " + d.this.w);
                                        if (!d.this.h()) {
                                            d.this.c(e2);
                                        } else if (d.this.w.get()) {
                                            d.this.c(e2);
                                        }
                                        d.this.y.sendEmptyMessage(103);
                                        return;
                                    }
                                    d.this.c(e2);
                                    return;
                                }
                                return;
                            } catch (Exception e3) {
                                e3.printStackTrace();
                                return;
                            }
                        case 103:
                            TXCLog.i("BasicVideoDecDemuxGenerater", "VideoDecodeHandler, video decode stop!");
                            d.this.y.removeMessages(102);
                            d dVar20 = d.this;
                            dVar20.E = null;
                            dVar20.N = -1L;
                            dVar20.P.set(false);
                            ac acVar3 = d.this.f1050b;
                            if (acVar3 != null) {
                                acVar3.b();
                                d.this.f1050b = null;
                                return;
                            }
                            return;
                        default:
                            return;
                    }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        this.X = new com.tencent.liteav.g.e();
        try {
            this.X.a(this.j);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* compiled from: BasicVideoDecDemuxGenerater.java */
    /* loaded from: classes3.dex */
    class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case TbsListener.ErrorCode.EXCEED_UNZIP_RETRY_NUM /* 201 */:
                    d.this.b();
                    d.this.A.sendEmptyMessage(TbsListener.ErrorCode.APK_PATH_ERROR);
                    return;
                case TbsListener.ErrorCode.APK_PATH_ERROR /* 202 */:
                    break;
                case TbsListener.ErrorCode.APK_VERSION_ERROR /* 203 */:
                    TXCLog.i("BasicVideoDecDemuxGenerater", "AudioDecodeHandler, audio decode stop!");
                    d.this.A.removeMessages(TbsListener.ErrorCode.APK_PATH_ERROR);
                    f fVar = d.this.c;
                    if (fVar != null) {
                        fVar.b();
                        d.this.c = null;
                        return;
                    }
                    return;
                default:
                    return;
            }
            while (d.this.x.get() != 1 && !d.this.w.get()) {
                if (d.this.C) {
                    d.this.t();
                    e u = d.this.u();
                    if (u == null) {
                        continue;
                    } else {
                        e b2 = d.this.b(u);
                        if (b2.p()) {
                            TXCLog.i("BasicVideoDecDemuxGenerater", "is end audio frame, to stop decode, mVideoDecodeEOF = " + d.this.v);
                            if (d.this.v.get()) {
                                d.this.d(b2);
                            }
                            d.this.A.sendEmptyMessage(TbsListener.ErrorCode.APK_VERSION_ERROR);
                            return;
                        }
                        d.this.d(b2);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public e b(e eVar) {
        if (!g.a().b()) {
            return eVar;
        }
        if (this.O < 0) {
            this.O = eVar.e();
        }
        this.M = eVar.e();
        long j = this.M - this.O;
        TXCLog.i("BasicVideoDecDemuxGenerater", "processReverseAudioFrame newVPts = " + j + ", mFirstAudioFramePTS = " + this.O + ", curAudioFrame pts = " + this.M);
        eVar.a(j);
        return eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(e eVar) {
        k kVar = this.f;
        if (kVar != null) {
            kVar.a(eVar);
        }
        this.E = eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(e eVar) {
        h hVar = this.e;
        if (hVar != null) {
            hVar.a(eVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public e e(e eVar) {
        if (this.E == null) {
            TXCLog.i("BasicVideoDecDemuxGenerater", "processSpeedFrame, mLastVideoFrame is null");
            return eVar;
        } else if (eVar.p() || !com.tencent.liteav.f.g.a().c()) {
            return eVar;
        } else {
            eVar.b(this.E.t() + (((float) (eVar.e() - this.E.e())) / com.tencent.liteav.f.g.a().a(eVar.e())));
            return eVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(long j) {
        if (this.Q.get()) {
            TXCLog.e("BasicVideoDecDemuxGenerater", "seekPosition, had seeked");
            return;
        }
        TXCLog.d("BasicVideoDecDemuxGenerater", "======================准备开始定位video和audio起点=====================开始时间mStartTime = " + this.g);
        this.f1049a.a(j);
        long p = this.f1049a.p();
        this.f1049a.c(p);
        long q = this.f1049a.q();
        TXCLog.d("BasicVideoDecDemuxGenerater", "==============startVdts==========" + p);
        TXCLog.d("BasicVideoDecDemuxGenerater", "==============startAdts==========" + q);
        this.Q.getAndSet(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public e r() {
        e d = this.f1050b.d();
        if (d == null || d.o() == null) {
            return null;
        }
        if (d.p()) {
            TXCLog.i("BasicVideoDecDemuxGenerater", "getDecodeVideoFrame, is end frame");
            d.j(d());
            d.k(e());
            this.v.getAndSet(true);
            return d;
        }
        long j = 0;
        e eVar = this.r.get(d.e());
        if (eVar != null) {
            d = this.f1050b.a(eVar, d);
            if (g.a().b()) {
                d.a(eVar.v());
                d.c(eVar.u());
                j = eVar.v();
            } else {
                j = d.e();
            }
        }
        if (j < this.g.get()) {
            TXCLog.d("BasicVideoDecDemuxGenerater", "VideoFrame pts :" + j + " before  startTime (" + this.g + ")");
            return null;
        }
        if (j > this.h.get()) {
            TXCLog.d("BasicVideoDecDemuxGenerater", "VideoFrame pts :" + j + " after  duration (" + this.h + ")");
            if (g.a().b()) {
                return null;
            }
            d = this.f1050b.b(d);
        }
        if (d.p()) {
            this.v.getAndSet(true);
            TXCLog.d("BasicVideoDecDemuxGenerater", "==================generate decode Video END==========================");
            if (!this.w.get()) {
                TXCLog.d("BasicVideoDecDemuxGenerater", "-------------- generate Audio NOT END ----------------");
                return d;
            }
            TXCLog.d("BasicVideoDecDemuxGenerater", "================== VIDEO SEND END OF FILE ==========================" + d.toString());
        }
        return d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s() {
        boolean z;
        if (this.t.get()) {
            TXCLog.e("BasicVideoDecDemuxGenerater", "readVideoFrame, read video end of file, ignore");
            return;
        }
        e c = this.f1050b.c();
        if (c != null) {
            int i = this.I;
            if ((i == 3 || i == 2) && this.f1049a.r() >= this.H) {
                this.f1049a.a(this.G);
                this.I--;
                this.J = true;
            }
            e a2 = this.f1049a.a(c);
            if (this.F <= 0) {
                this.F = j();
                int i2 = this.F;
                if (i2 != 0) {
                    this.L = (1000 / i2) * 1000;
                }
            }
            if (this.J) {
                a2.a(this.K + this.L);
            }
            this.K = a2.e();
            if (this.N < 0) {
                this.N = this.K;
            }
            if (g.a().b()) {
                if (a2.p()) {
                    this.K = a(a2);
                    this.N = this.K;
                }
                z = a(this.K, this.L, a2);
                if (!z) {
                    long abs = Math.abs(this.N - this.K);
                    TXCLog.i("BasicVideoDecDemuxGenerater", "reverse newVPts = " + abs + ", mFirstVideoFramePTS = " + this.N + ", curFixFrame.getSampleTime() = " + this.K);
                    a2.a(abs);
                    a2.c(abs);
                    a2.d(this.K);
                }
            } else {
                z = this.f1049a.c(a2);
            }
            if (z) {
                this.t.set(true);
                TXCLog.d("BasicVideoDecDemuxGenerater", "read video end");
            }
            this.r.put(a2.e(), a2);
            this.f1050b.a(a2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        e c;
        if (!this.u.get() && (c = this.c.c()) != null) {
            e b2 = this.f1049a.b(c);
            if (this.f1049a.d(b2)) {
                this.u.set(true);
                TXCLog.d("BasicVideoDecDemuxGenerater", "audio endOfFile:" + this.u.get());
                TXCLog.d("BasicVideoDecDemuxGenerater", "read audio end");
            }
            this.s.put(b2.e(), b2);
            this.c.a(b2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public e u() {
        e d = this.c.d();
        if (d == null || d.o() == null) {
            return null;
        }
        e eVar = this.s.get(d.e());
        e a2 = eVar != null ? this.c.a(eVar, d) : d;
        if (a2 == null) {
            return null;
        }
        if (a2.e() >= this.g.get() || a2.p()) {
            if (a2.e() > this.h.get()) {
                TXCLog.d("BasicVideoDecDemuxGenerater", "AudioFrame pts :" + a2.e() + " after  duration (" + this.h + ")");
                a2 = this.c.b(a2);
            }
            if (a2.p()) {
                this.w.set(true);
                TXCLog.d("BasicVideoDecDemuxGenerater", "==================generate decode Audio END==========================");
                if (!this.v.get()) {
                    TXCLog.d("BasicVideoDecDemuxGenerater", "-------------- generate VIDEO NOT END ----------------");
                    return a2;
                }
                TXCLog.d("BasicVideoDecDemuxGenerater", "================== AUDIO SEND END OF FILE ==========================" + a2.toString());
            }
            if (this.D == null) {
                this.D = d;
                TXCLog.d("BasicVideoDecDemuxGenerater", "first AUDIO pts:" + this.D.e());
            }
            this.D = a2;
            return a2;
        }
        TXCLog.d("BasicVideoDecDemuxGenerater", "AudioFrame pts :" + a2.e() + " before  startTime (" + this.g + ")");
        return null;
    }

    public void a(long j, long j2) {
        this.g.getAndSet(j);
        this.h.getAndSet(j2);
    }

    public void b(long j, long j2) {
        if (j == 0 && j2 == 0) {
            this.I = 0;
            this.J = false;
        } else {
            this.I = 3;
        }
        this.G = j;
        this.H = j2;
        this.K = 0L;
    }

    public void a(List<Long> list) {
        Log.e("thumbnail", "setVideoGivenPtsList :" + list.size());
        this.R.clear();
        this.R.addAll(list);
    }

    public boolean o() {
        return this.v.get();
    }

    public void p() {
        if (this.x.get() == 1) {
            TXCLog.e("BasicVideoDecDemuxGenerater", "getNextVideoFrame, current state is init, ignore");
        } else {
            this.y.sendEmptyMessage(102);
        }
    }

    public void b(boolean z) {
        this.C = z;
    }
}
