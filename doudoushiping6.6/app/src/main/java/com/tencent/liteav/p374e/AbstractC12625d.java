package com.tencent.liteav.p374e;

import android.annotation.TargetApi;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.AbstractC0209ag;
import android.util.Log;
import android.util.LongSparseArray;
import com.one.cucumber.utils.C10723w;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.p372c.C12571g;
import com.tencent.liteav.p373d.C12586e;
import com.tencent.liteav.p375f.C12686g;
import com.tencent.liteav.p376g.C12703e;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

@TargetApi(16)
/* renamed from: com.tencent.liteav.e.d */
/* loaded from: classes5.dex */
public abstract class AbstractC12625d extends C12624c {

    /* renamed from: A */
    protected HandlerC12626a f43585A;

    /* renamed from: B */
    protected HandlerThread f43586B;

    /* renamed from: D */
    protected C12586e f43588D;

    /* renamed from: E */
    protected C12586e f43589E;

    /* renamed from: F */
    protected int f43590F;

    /* renamed from: I */
    protected int f43593I;

    /* renamed from: K */
    protected long f43595K;

    /* renamed from: L */
    protected int f43596L;

    /* renamed from: R */
    protected List<Long> f43602R;

    /* renamed from: S */
    protected int f43603S;

    /* renamed from: T */
    protected int f43604T;

    /* renamed from: U */
    protected AtomicBoolean f43605U;

    /* renamed from: X */
    private C12703e f43608X;

    /* renamed from: Y */
    private long f43609Y;

    /* renamed from: Z */
    private long f43610Z;

    /* renamed from: y */
    protected HandlerC12627b f43625y;

    /* renamed from: z */
    protected HandlerThread f43626z;

    /* renamed from: V */
    private final String f43606V = "BasicVideoDecDemuxGenerater";

    /* renamed from: k */
    protected final int f43611k = 5;

    /* renamed from: l */
    protected final int f43612l = 6;

    /* renamed from: m */
    protected final int f43613m = 7;

    /* renamed from: n */
    protected final int f43614n = 8;

    /* renamed from: o */
    protected final int f43615o = 9;

    /* renamed from: p */
    protected final int f43616p = 10;

    /* renamed from: q */
    protected final int f43617q = 11;

    /* renamed from: C */
    protected volatile boolean f43587C = true;

    /* renamed from: G */
    protected long f43591G = 0;

    /* renamed from: H */
    protected long f43592H = 0;

    /* renamed from: J */
    protected boolean f43594J = false;

    /* renamed from: M */
    protected long f43597M = -1;

    /* renamed from: N */
    protected long f43598N = -1;

    /* renamed from: O */
    protected long f43599O = -1;

    /* renamed from: W */
    private long f43607W = -1;

    /* renamed from: s */
    protected LongSparseArray<C12586e> f43619s = new LongSparseArray<>();

    /* renamed from: r */
    protected LongSparseArray<C12586e> f43618r = new LongSparseArray<>();

    /* renamed from: x */
    protected AtomicInteger f43624x = new AtomicInteger(1);

    /* renamed from: t */
    protected AtomicBoolean f43620t = new AtomicBoolean(false);

    /* renamed from: u */
    protected AtomicBoolean f43621u = new AtomicBoolean(false);

    /* renamed from: v */
    protected AtomicBoolean f43622v = new AtomicBoolean(false);

    /* renamed from: w */
    protected AtomicBoolean f43623w = new AtomicBoolean(false);

    /* renamed from: P */
    protected AtomicBoolean f43600P = new AtomicBoolean(false);

    /* renamed from: Q */
    protected AtomicBoolean f43601Q = new AtomicBoolean(false);

    /* renamed from: a */
    public abstract void mo29047a(boolean z);

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: l */
    public abstract void mo29046l();

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: m */
    public abstract void mo29045m();

    public AbstractC12625d() {
        this.f43579g = new AtomicLong(0L);
        this.f43580h = new AtomicLong(0L);
    }

    /* renamed from: n */
    public int m29138n() {
        return this.f43573a.m28736f();
    }

    /* renamed from: com.tencent.liteav.e.d$b */
    /* loaded from: classes5.dex */
    protected class HandlerC12627b extends Handler {
        public HandlerC12627b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            C12586e c;
            int i = message.what;
            switch (i) {
                case 5:
                    if (AbstractC12625d.this.f43602R != null && AbstractC12625d.this.f43602R.size() != 0) {
                        AbstractC12625d.this.m29179a();
                        AbstractC12625d dVar = AbstractC12625d.this;
                        dVar.f43603S = 0;
                        dVar.f43604T = 0;
                        dVar.f43625y.sendEmptyMessage(6);
                        return;
                    }
                    return;
                case 6:
                    if (AbstractC12625d.this.f43604T < AbstractC12625d.this.f43602R.size()) {
                        if (AbstractC12625d.this.f43607W < 0) {
                            if (AbstractC12625d.this.f43603S < AbstractC12625d.this.f43602R.size()) {
                                AbstractC12625d dVar2 = AbstractC12625d.this;
                                dVar2.f43607W = dVar2.f43602R.get(AbstractC12625d.this.f43603S).longValue();
                                AbstractC12625d.this.f43573a.m28748a(AbstractC12625d.this.f43607W);
                                TXCLog.m29915i("BasicVideoDecDemuxGenerater", "VideoDecodeHandler, get pts = " + AbstractC12625d.this.f43607W + ", mVideoGivenPtsInputIndex = " + AbstractC12625d.this.f43603S);
                            } else {
                                AbstractC12625d.this.f43607W = 0L;
                            }
                        }
                        if (AbstractC12625d.this.f43607W >= 0 && (c = AbstractC12625d.this.f43574b.mo27463c()) != null) {
                            if (AbstractC12625d.this.f43603S < AbstractC12625d.this.f43602R.size()) {
                                AbstractC12625d.this.f43603S++;
                                AbstractC12625d.this.f43574b.mo27468a(AbstractC12625d.this.f43573a.m28747a(c));
                                TXCLog.m29915i("BasicVideoDecDemuxGenerater", "VideoDecodeHandler, freeFrame exist");
                            } else {
                                TXCLog.m29915i("BasicVideoDecDemuxGenerater", "VideoDecodeHandler, isReadGivenTimeEnd, set end flag");
                                c.m29345a(0L);
                                c.m29336c(4);
                                AbstractC12625d.this.f43574b.mo27468a(c);
                            }
                            AbstractC12625d.this.f43607W = -1L;
                        }
                        if (!AbstractC12625d.this.f43605U.get()) {
                            AbstractC12625d.this.f43625y.sendEmptyMessageDelayed(6, 5L);
                            return;
                        }
                        C12586e d = AbstractC12625d.this.f43574b.mo27462d();
                        if (d == null) {
                            AbstractC12625d.this.f43625y.sendEmptyMessageDelayed(6, 5L);
                            return;
                        }
                        d.m29330e(AbstractC12625d.this.m29138n());
                        d.m29320j(AbstractC12625d.this.m29170d());
                        d.m29318k(AbstractC12625d.this.m29169e());
                        AbstractC12625d.this.m29151c(d);
                        AbstractC12625d.this.f43604T++;
                        AbstractC12625d.this.f43605U.set(false);
                        if (AbstractC12625d.this.f43604T >= AbstractC12625d.this.f43602R.size()) {
                            TXCLog.m29915i("BasicVideoDecDemuxGenerater", "VideoDecodeHandler, decode end");
                            AbstractC12625d.this.f43625y.sendEmptyMessage(7);
                            return;
                        }
                        AbstractC12625d.this.f43625y.sendEmptyMessageDelayed(6, 5L);
                        return;
                    }
                    return;
                case 7:
                    AbstractC12625d.this.f43625y.removeMessages(6);
                    if (AbstractC12625d.this.f43574b != null) {
                        AbstractC12625d.this.f43574b.mo27465b();
                        AbstractC12625d.this.f43574b = null;
                    }
                    AbstractC12625d.this.f43624x.set(1);
                    return;
                case 8:
                    if (AbstractC12625d.this.f43602R != null && AbstractC12625d.this.f43602R.size() != 0) {
                        AbstractC12625d.this.m29136q();
                        AbstractC12625d.this.m29179a();
                        AbstractC12625d dVar3 = AbstractC12625d.this;
                        dVar3.f43603S = 0;
                        dVar3.f43604T = 0;
                        dVar3.f43609Y = 0L;
                        AbstractC12625d.this.f43610Z = 0L;
                        sendEmptyMessage(9);
                        return;
                    }
                    return;
                case 9:
                    if (AbstractC12625d.this.f43604T < AbstractC12625d.this.f43602R.size()) {
                        if (AbstractC12625d.this.f43603S < AbstractC12625d.this.f43602R.size()) {
                            AbstractC12625d dVar4 = AbstractC12625d.this;
                            dVar4.f43607W = dVar4.f43602R.get(AbstractC12625d.this.f43603S).longValue();
                            if (AbstractC12625d.this.f43609Y >= AbstractC12625d.this.f43607W) {
                                TXCLog.m29915i("BasicVideoDecDemuxGenerater", "seek lastSyncTime:" + AbstractC12625d.this.f43610Z + ",index:" + AbstractC12625d.this.f43603S);
                                AbstractC12625d.this.f43573a.m28744b(AbstractC12625d.this.f43610Z);
                                sendEmptyMessage(10);
                                AbstractC12625d dVar5 = AbstractC12625d.this;
                                dVar5.f43609Y = dVar5.f43610Z;
                                return;
                            }
                            AbstractC12625d dVar6 = AbstractC12625d.this;
                            dVar6.f43610Z = dVar6.f43609Y;
                            AbstractC12625d.this.f43608X.m28744b(AbstractC12625d.this.f43610Z + 1);
                            AbstractC12625d dVar7 = AbstractC12625d.this;
                            dVar7.f43609Y = dVar7.f43608X.m28726p();
                            TXCLog.m29915i("BasicVideoDecDemuxGenerater", "nextSyncTime:" + AbstractC12625d.this.f43609Y + ",lastSyncTime" + AbstractC12625d.this.f43610Z + ",mGivenPts:" + AbstractC12625d.this.f43607W);
                            if (AbstractC12625d.this.f43609Y == -1 || AbstractC12625d.this.f43609Y == AbstractC12625d.this.f43610Z) {
                                AbstractC12625d dVar8 = AbstractC12625d.this;
                                dVar8.f43609Y = dVar8.f43610Z;
                                TXCLog.m29915i("BasicVideoDecDemuxGenerater", "seek lastSyncTime:" + AbstractC12625d.this.f43610Z + ",index:" + AbstractC12625d.this.f43603S);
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
                        if (AbstractC12625d.this.f43574b != null) {
                            AbstractC12625d.this.m29134s();
                            C12586e r = AbstractC12625d.this.m29135r();
                            if (r == null) {
                                sendEmptyMessageDelayed(10, 5L);
                                return;
                            }
                            r.m29320j(AbstractC12625d.this.m29170d());
                            r.m29318k(AbstractC12625d.this.m29169e());
                            if (r.m29311p()) {
                                AbstractC12625d.this.m29151c(r);
                                sendEmptyMessage(11);
                                return;
                            } else if (r.m29331e() >= AbstractC12625d.this.f43607W) {
                                AbstractC12625d.this.m29151c(r);
                                AbstractC12625d.this.f43603S++;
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
                    AbstractC12625d.this.f43625y.removeMessages(10);
                    if (AbstractC12625d.this.f43574b != null) {
                        AbstractC12625d.this.f43574b.mo27465b();
                        AbstractC12625d.this.f43574b = null;
                    }
                    AbstractC12625d.this.f43624x.set(1);
                    return;
                default:
                    switch (i) {
                        case 101:
                            AbstractC12625d.this.m29179a();
                            if (C12571g.m29480a().m29478b()) {
                                AbstractC12625d.this.f43573a.m28748a(AbstractC12625d.this.f43580h.get());
                                TXCLog.m29915i("BasicVideoDecDemuxGenerater", "VideoDecodeHandler, reverse, seekVideo time = " + AbstractC12625d.this.f43580h);
                            }
                            AbstractC12625d.this.f43625y.sendEmptyMessage(102);
                            return;
                        case 102:
                            try {
                                if (AbstractC12625d.this.f43574b != null) {
                                    AbstractC12625d.this.m29134s();
                                    C12586e r2 = AbstractC12625d.this.m29135r();
                                    if (r2 == null) {
                                        AbstractC12625d.this.f43625y.sendEmptyMessage(102);
                                        return;
                                    }
                                    C12586e e2 = AbstractC12625d.this.m29144e(r2);
                                    if (e2.m29311p()) {
                                        TXCLog.m29915i("BasicVideoDecDemuxGenerater", "is end video frame, to stop decode, mAudioDecodeEOF = " + AbstractC12625d.this.f43623w);
                                        if (!AbstractC12625d.this.m29166h()) {
                                            AbstractC12625d.this.m29151c(e2);
                                        } else if (AbstractC12625d.this.f43623w.get()) {
                                            AbstractC12625d.this.m29151c(e2);
                                        }
                                        AbstractC12625d.this.f43625y.sendEmptyMessage(103);
                                        return;
                                    }
                                    AbstractC12625d.this.m29151c(e2);
                                    return;
                                }
                                return;
                            } catch (Exception e3) {
                                e3.printStackTrace();
                                return;
                            }
                        case 103:
                            TXCLog.m29915i("BasicVideoDecDemuxGenerater", "VideoDecodeHandler, video decode stop!");
                            AbstractC12625d.this.f43625y.removeMessages(102);
                            AbstractC12625d dVar9 = AbstractC12625d.this;
                            dVar9.f43589E = null;
                            dVar9.f43598N = -1L;
                            dVar9.f43600P.set(false);
                            if (AbstractC12625d.this.f43574b != null) {
                                AbstractC12625d.this.f43574b.mo27465b();
                                AbstractC12625d.this.f43574b = null;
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
    /* renamed from: q */
    public void m29136q() {
        this.f43608X = new C12703e();
        try {
            this.f43608X.m28746a(this.f43582j);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: com.tencent.liteav.e.d$a */
    /* loaded from: classes5.dex */
    class HandlerC12626a extends Handler {
        public HandlerC12626a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 201:
                    AbstractC12625d.this.m29172b();
                    AbstractC12625d.this.f43585A.sendEmptyMessage(202);
                    return;
                case 202:
                    break;
                case 203:
                    TXCLog.m29915i("BasicVideoDecDemuxGenerater", "AudioDecodeHandler, audio decode stop!");
                    AbstractC12625d.this.f43585A.removeMessages(202);
                    if (AbstractC12625d.this.f43575c != null) {
                        AbstractC12625d.this.f43575c.mo27465b();
                        AbstractC12625d.this.f43575c = null;
                        return;
                    }
                    return;
                default:
                    return;
            }
            while (AbstractC12625d.this.f43624x.get() != 1 && !AbstractC12625d.this.f43623w.get()) {
                if (AbstractC12625d.this.f43587C) {
                    AbstractC12625d.this.m29133t();
                    C12586e u = AbstractC12625d.this.m29132u();
                    if (u == null) {
                        continue;
                    } else {
                        C12586e b = AbstractC12625d.this.m29156b(u);
                        if (b.m29311p()) {
                            TXCLog.m29915i("BasicVideoDecDemuxGenerater", "is end audio frame, to stop decode, mVideoDecodeEOF = " + AbstractC12625d.this.f43622v);
                            if (AbstractC12625d.this.f43622v.get()) {
                                AbstractC12625d.this.m29147d(b);
                            }
                            AbstractC12625d.this.f43585A.sendEmptyMessage(203);
                            return;
                        }
                        AbstractC12625d.this.m29147d(b);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public C12586e m29156b(C12586e eVar) {
        if (!C12571g.m29480a().m29478b()) {
            return eVar;
        }
        if (this.f43599O < 0) {
            this.f43599O = eVar.m29331e();
        }
        this.f43597M = eVar.m29331e();
        long j = this.f43597M - this.f43599O;
        TXCLog.m29915i("BasicVideoDecDemuxGenerater", "processReverseAudioFrame newVPts = " + j + ", mFirstAudioFramePTS = " + this.f43599O + ", curAudioFrame pts = " + this.f43597M);
        eVar.m29345a(j);
        return eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m29151c(C12586e eVar) {
        if (this.f43578f != null) {
            this.f43578f.mo28941a(eVar);
        }
        this.f43589E = eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m29147d(C12586e eVar) {
        if (this.f43577e != null) {
            this.f43577e.mo28940a(eVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public C12586e m29144e(C12586e eVar) {
        if (this.f43589E == null) {
            TXCLog.m29915i("BasicVideoDecDemuxGenerater", "processSpeedFrame, mLastVideoFrame is null");
            return eVar;
        } else if (eVar.m29311p() || !C12686g.m28851a().m28845c()) {
            return eVar;
        } else {
            eVar.m29338b(this.f43589E.m29307t() + (((float) (eVar.m29331e() - this.f43589E.m29331e())) / C12686g.m28851a().m28849a(eVar.m29331e())));
            return eVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m29163a(long j) {
        if (this.f43601Q.get()) {
            TXCLog.m29916e("BasicVideoDecDemuxGenerater", "seekPosition, had seeked");
            return;
        }
        TXCLog.m29917d("BasicVideoDecDemuxGenerater", "======================准备开始定位video和audio起点=====================开始时间mStartTime = " + this.f43579g);
        this.f43573a.m28748a(j);
        long p = this.f43573a.m28726p();
        this.f43573a.m28741c(p);
        long q = this.f43573a.m28725q();
        TXCLog.m29917d("BasicVideoDecDemuxGenerater", "==============startVdts==========" + p);
        TXCLog.m29917d("BasicVideoDecDemuxGenerater", "==============startAdts==========" + q);
        this.f43601Q.getAndSet(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @AbstractC0209ag
    /* renamed from: r */
    public C12586e m29135r() {
        C12586e d = this.f43574b.mo27462d();
        if (d == null || d.m29312o() == null) {
            return null;
        }
        if (d.m29311p()) {
            TXCLog.m29915i("BasicVideoDecDemuxGenerater", "getDecodeVideoFrame, is end frame");
            d.m29320j(m29170d());
            d.m29318k(m29169e());
            this.f43622v.getAndSet(true);
            return d;
        }
        long j = 0;
        C12586e eVar = this.f43618r.get(d.m29331e());
        if (eVar != null) {
            d = this.f43574b.m29212a(eVar, d);
            if (C12571g.m29480a().m29478b()) {
                d.m29345a(eVar.m29305v());
                d.m29335c(eVar.m29306u());
                j = eVar.m29305v();
            } else {
                j = d.m29331e();
            }
        }
        if (j < this.f43579g.get()) {
            TXCLog.m29917d("BasicVideoDecDemuxGenerater", "VideoFrame pts :" + j + " before  startTime (" + this.f43579g + ")");
            return null;
        }
        if (j > this.f43580h.get()) {
            TXCLog.m29917d("BasicVideoDecDemuxGenerater", "VideoFrame pts :" + j + " after  duration (" + this.f43580h + ")");
            if (C12571g.m29480a().m29478b()) {
                return null;
            }
            d = this.f43574b.m29211b(d);
        }
        if (d.m29311p()) {
            this.f43622v.getAndSet(true);
            TXCLog.m29917d("BasicVideoDecDemuxGenerater", "==================generate decode Video END==========================");
            if (!this.f43623w.get()) {
                TXCLog.m29917d("BasicVideoDecDemuxGenerater", "-------------- generate Audio NOT END ----------------");
                return d;
            }
            TXCLog.m29917d("BasicVideoDecDemuxGenerater", "================== VIDEO SEND END OF FILE ==========================" + d.toString());
        }
        return d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public void m29134s() {
        boolean z;
        if (this.f43620t.get()) {
            TXCLog.m29916e("BasicVideoDecDemuxGenerater", "readVideoFrame, read video end of file, ignore");
            return;
        }
        C12586e c = this.f43574b.mo27463c();
        if (c != null) {
            int i = this.f43593I;
            if ((i == 3 || i == 2) && this.f43573a.m28724r() >= this.f43592H) {
                this.f43573a.m28748a(this.f43591G);
                this.f43593I--;
                this.f43594J = true;
            }
            C12586e a = this.f43573a.m28747a(c);
            if (this.f43590F <= 0) {
                this.f43590F = m29164j();
                int i2 = this.f43590F;
                if (i2 != 0) {
                    this.f43596L = (1000 / i2) * 1000;
                }
            }
            if (this.f43594J) {
                a.m29345a(this.f43595K + this.f43596L);
            }
            this.f43595K = a.m29331e();
            if (this.f43598N < 0) {
                this.f43598N = this.f43595K;
            }
            if (C12571g.m29480a().m29478b()) {
                if (a.m29311p()) {
                    this.f43595K = m29176a(a);
                    this.f43598N = this.f43595K;
                }
                z = m29178a(this.f43595K, this.f43596L, a);
                if (!z) {
                    long abs = Math.abs(this.f43598N - this.f43595K);
                    TXCLog.m29915i("BasicVideoDecDemuxGenerater", "reverse newVPts = " + abs + ", mFirstVideoFramePTS = " + this.f43598N + ", curFixFrame.getSampleTime() = " + this.f43595K);
                    a.m29345a(abs);
                    a.m29335c(abs);
                    a.m29332d(this.f43595K);
                }
            } else {
                z = this.f43573a.m28740c(a);
            }
            if (z) {
                this.f43620t.set(true);
                TXCLog.m29917d("BasicVideoDecDemuxGenerater", "read video end");
            }
            this.f43618r.put(a.m29331e(), a);
            this.f43574b.mo27468a(a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public void m29133t() {
        C12586e c;
        if (!this.f43621u.get() && (c = this.f43575c.mo27463c()) != null) {
            C12586e b = this.f43573a.m28743b(c);
            if (this.f43573a.m28738d(b)) {
                this.f43621u.set(true);
                TXCLog.m29917d("BasicVideoDecDemuxGenerater", "audio endOfFile:" + this.f43621u.get());
                TXCLog.m29917d("BasicVideoDecDemuxGenerater", "read audio end");
            }
            this.f43619s.put(b.m29331e(), b);
            this.f43575c.mo27468a(b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public C12586e m29132u() {
        C12586e d = this.f43575c.mo27462d();
        if (d == null || d.m29312o() == null) {
            return null;
        }
        C12586e eVar = this.f43619s.get(d.m29331e());
        C12586e a = eVar != null ? this.f43575c.m28722a(eVar, d) : d;
        if (a == null) {
            return null;
        }
        if (a.m29331e() >= this.f43579g.get() || a.m29311p()) {
            if (a.m29331e() > this.f43580h.get()) {
                TXCLog.m29917d("BasicVideoDecDemuxGenerater", "AudioFrame pts :" + a.m29331e() + " after  duration (" + this.f43580h + ")");
                a = this.f43575c.m28720b(a);
            }
            if (a.m29311p()) {
                this.f43623w.set(true);
                TXCLog.m29917d("BasicVideoDecDemuxGenerater", "==================generate decode Audio END==========================");
                if (!this.f43622v.get()) {
                    TXCLog.m29917d("BasicVideoDecDemuxGenerater", "-------------- generate VIDEO NOT END ----------------");
                    return a;
                }
                TXCLog.m29917d("BasicVideoDecDemuxGenerater", "================== AUDIO SEND END OF FILE ==========================" + a.toString());
            }
            if (this.f43588D == null) {
                this.f43588D = d;
                TXCLog.m29917d("BasicVideoDecDemuxGenerater", "first AUDIO pts:" + this.f43588D.m29331e());
            }
            this.f43588D = a;
            return a;
        }
        TXCLog.m29917d("BasicVideoDecDemuxGenerater", "AudioFrame pts :" + a.m29331e() + " before  startTime (" + this.f43579g + ")");
        return null;
    }

    /* renamed from: a */
    public void m29162a(long j, long j2) {
        this.f43579g.getAndSet(j);
        this.f43580h.getAndSet(j2);
    }

    /* renamed from: b */
    public void m29157b(long j, long j2) {
        if (j == 0 && j2 == 0) {
            this.f43593I = 0;
            this.f43594J = false;
        } else {
            this.f43593I = 3;
        }
        this.f43591G = j;
        this.f43592H = j2;
        this.f43595K = 0L;
    }

    /* renamed from: a */
    public void m29158a(List<Long> list) {
        Log.e(C10723w.f36406e, "setVideoGivenPtsList :" + list.size());
        this.f43602R.clear();
        this.f43602R.addAll(list);
    }

    /* renamed from: o */
    public boolean m29137o() {
        return this.f43622v.get();
    }

    /* renamed from: p */
    public void mo29044p() {
        if (this.f43624x.get() == 1) {
            TXCLog.m29916e("BasicVideoDecDemuxGenerater", "getNextVideoFrame, current state is init, ignore");
        } else {
            this.f43625y.sendEmptyMessage(102);
        }
    }

    /* renamed from: b */
    public void m29152b(boolean z) {
        this.f43587C = z;
    }
}
