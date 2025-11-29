package com.tencent.liteav.p375f;

import android.media.MediaFormat;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.p372c.C12566b;
import com.tencent.liteav.p373d.C12583b;
import com.tencent.liteav.p373d.C12586e;
import com.tencent.liteav.p374e.AbstractC12644i;
import com.tencent.liteav.videoediter.audio.C12999b;
import com.tencent.liteav.videoediter.audio.C13000c;
import com.tencent.liteav.videoediter.audio.C13003d;
import com.tencent.liteav.videoediter.audio.C13004e;
import com.tencent.liteav.videoediter.audio.TXJNIAudioResampler;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.tencent.liteav.f.b */
/* loaded from: classes5.dex */
public class C12680b {

    /* renamed from: a */
    public C12586e f43803a;

    /* renamed from: c */
    private C13003d f43805c;

    /* renamed from: d */
    private C13004e f43806d;

    /* renamed from: e */
    private TXJNIAudioResampler f43807e;

    /* renamed from: f */
    private C13000c f43808f;

    /* renamed from: g */
    private AbstractC12644i f43809g;

    /* renamed from: h */
    private int f43810h;

    /* renamed from: i */
    private int f43811i;

    /* renamed from: o */
    private C12583b f43817o;

    /* renamed from: p */
    private float f43818p;

    /* renamed from: s */
    private HandlerThread f43821s;

    /* renamed from: t */
    private HandlerC12681a f43822t;

    /* renamed from: x */
    private long f43826x;

    /* renamed from: y */
    private double f43827y;

    /* renamed from: z */
    private double f43828z;

    /* renamed from: b */
    private final String f43804b = "AudioPreprocessChain";

    /* renamed from: k */
    private long f43813k = -1;

    /* renamed from: l */
    private long f43814l = -1;

    /* renamed from: m */
    private int f43815m = 0;

    /* renamed from: w */
    private Object f43825w = new Object();

    /* renamed from: j */
    private LinkedList<Long> f43812j = new LinkedList<>();

    /* renamed from: n */
    private C12566b f43816n = C12566b.m29507a();

    /* renamed from: q */
    private C12686g f43819q = C12686g.m28851a();

    /* renamed from: u */
    private AtomicBoolean f43823u = new AtomicBoolean(false);

    /* renamed from: v */
    private final AtomicBoolean f43824v = new AtomicBoolean(false);

    /* renamed from: r */
    private boolean f43820r = true;

    /* renamed from: a */
    public void m28929a() {
        TXCLog.m29917d("AudioPreprocessChain", "initFilter");
        this.f43807e = new TXJNIAudioResampler();
        this.f43806d = new C13004e();
        synchronized (this.f43825w) {
            this.f43808f = new C13000c();
        }
        this.f43805c = new C13003d();
        this.f43818p = 1.0f;
        this.f43807e.setSpeed(this.f43818p);
    }

    /* renamed from: b */
    public void m28913b() {
        TXCLog.m29917d("AudioPreprocessChain", "destroyFilter");
        this.f43813k = -1L;
        this.f43814l = -1L;
        this.f43815m = 0;
        TXJNIAudioResampler tXJNIAudioResampler = this.f43807e;
        if (tXJNIAudioResampler != null) {
            tXJNIAudioResampler.destroy();
            this.f43807e = null;
        }
        synchronized (this.f43825w) {
            if (this.f43808f != null) {
                this.f43808f.m27532d();
                this.f43808f = null;
            }
        }
        if (this.f43806d != null) {
            this.f43806d = null;
        }
        LinkedList<Long> linkedList = this.f43812j;
        if (linkedList != null) {
            linkedList.clear();
        }
    }

    /* renamed from: a */
    public void m28924a(MediaFormat mediaFormat) {
        if (mediaFormat == null) {
            TXCLog.m29916e("AudioPreprocessChain", "setAudioFormat audioFormat is null");
            return;
        }
        this.f43817o = new C12583b();
        if (Build.VERSION.SDK_INT >= 16) {
            this.f43817o.f43443b = mediaFormat.getInteger("sample-rate");
            this.f43817o.f43442a = mediaFormat.getInteger("channel-count");
            TXCLog.m29915i("AudioPreprocessChain", "setAudioFormat sampleRate:" + this.f43817o.f43443b);
            TXCLog.m29915i("AudioPreprocessChain", "setAudioFormat channelCount:" + this.f43817o.f43442a);
        }
        if (!(this.f43810h == 0 || this.f43811i == 0)) {
            this.f43807e.setChannelCount(this.f43817o.f43442a);
            this.f43806d.m27509a(this.f43810h, this.f43817o.f43442a);
            this.f43807e.setSampleRate(this.f43811i, this.f43817o.f43443b);
        }
        C13000c cVar = this.f43808f;
        if (cVar != null) {
            cVar.m27546a(mediaFormat);
        }
    }

    /* renamed from: c */
    public void m28905c() {
        TXCLog.m29915i("AudioPreprocessChain", C6639b.f21503L);
        if (TextUtils.isEmpty(this.f43816n.f43315a)) {
            this.f43816n.f43322h = false;
            return;
        }
        this.f43816n.f43322h = true;
        this.f43823u.set(true);
        m28917a(this.f43816n.f43315a);
        if (!(this.f43816n.f43316b == -1 || this.f43816n.f43317c == -1)) {
            m28925a(this.f43816n.f43316b, this.f43816n.f43317c);
        }
        m28914a(this.f43816n.f43319e);
        m28928a(this.f43816n.f43320f);
        m28912b(this.f43816n.f43321g);
        m28926a(this.f43816n.f43318d);
        this.f43827y = 0.0d;
        if (this.f43816n.f43324j) {
            m28890k();
        }
    }

    /* renamed from: k */
    private void m28890k() {
        if (this.f43816n.f43326l > 0) {
            if (this.f43816n.f43319e) {
                double d = this.f43826x;
                Double.isNaN(d);
                this.f43828z = d / 1000000.0d;
                TXCLog.m29915i("AudioPreprocessChain", "getBgmEndTimePts, is loop, mBgmEndTimeSec = " + this.f43828z);
                return;
            }
            long j = (this.f43816n.f43317c * 1000) - (this.f43816n.f43316b * 1000);
            long j2 = this.f43826x;
            if (j2 > j) {
                j2 = j;
            }
            double d2 = j2;
            Double.isNaN(d2);
            this.f43828z = d2 / 1000000.0d;
            TXCLog.m29915i("AudioPreprocessChain", "getBgmEndTimePts, not loop, mVideoDurationUs = " + this.f43826x + ", bgmDurationUs = " + j + ", so mBgmEndTimeSec = " + this.f43828z);
        }
    }

    /* renamed from: d */
    public void m28901d() {
        TXCLog.m29915i("AudioPreprocessChain", "stop");
        if (!this.f43820r) {
            HandlerC12681a aVar = this.f43822t;
            if (aVar != null) {
                aVar.removeCallbacksAndMessages(null);
                this.f43821s.quit();
            }
            this.f43824v.set(true);
            this.f43821s = null;
            this.f43822t = null;
        }
    }

    /* renamed from: e */
    public int m28899e() {
        if (!this.f43820r) {
            if (this.f43821s == null) {
                this.f43821s = new HandlerThread("bgm_handler_thread");
                this.f43821s.start();
                this.f43822t = new HandlerC12681a(this.f43821s.getLooper());
            }
            this.f43824v.set(false);
            this.f43822t.sendEmptyMessage(10000);
            return 0;
        }
        TXCLog.m29913w("AudioPreprocessChain", "tryStartAddBgmForNoAudioTrack, this has audio track, ignore!");
        return -1;
    }

    /* renamed from: f */
    public void m28897f() {
        TXCLog.m29915i("AudioPreprocessChain", "pause");
        this.f43823u.set(false);
    }

    /* renamed from: g */
    public void m28895g() {
        TXCLog.m29915i("AudioPreprocessChain", "resume");
        this.f43823u.set(true);
    }

    /* renamed from: a */
    public int m28917a(String str) {
        int i;
        try {
            i = this.f43808f.m27543a(str);
        } catch (IOException e) {
            e.printStackTrace();
            i = -1;
        }
        this.f43808f.m27550a();
        if (!TextUtils.isEmpty(str)) {
            this.f43816n.f43322h = true;
        } else {
            this.f43816n.f43322h = false;
        }
        return i;
    }

    /* renamed from: a */
    public void m28925a(long j, long j2) {
        C13000c cVar = this.f43808f;
        if (cVar != null) {
            cVar.m27547a(j, j2);
        }
    }

    /* renamed from: a */
    public void m28914a(boolean z) {
        C13000c cVar = this.f43808f;
        if (cVar != null) {
            cVar.m27542a(z);
        }
    }

    /* renamed from: a */
    public void m28926a(long j) {
        this.f43816n.f43318d = j;
    }

    /* renamed from: a */
    public void m28928a(float f) {
        C13000c cVar = this.f43808f;
        if (cVar != null) {
            cVar.m27538b(f);
        }
    }

    /* renamed from: b */
    public void m28912b(float f) {
        C13000c cVar = this.f43808f;
        if (cVar != null) {
            cVar.m27549a(f);
        }
    }

    /* renamed from: b */
    public void m28910b(long j) {
        this.f43826x = j;
    }

    /* renamed from: h */
    public MediaFormat m28893h() {
        return this.f43808f.m27530e();
    }

    /* renamed from: a */
    public void m28922a(AbstractC12644i iVar) {
        this.f43809g = iVar;
    }

    /* renamed from: a */
    public void m28923a(C12586e eVar) {
        if (eVar == null) {
            TXCLog.m29916e("AudioPreprocessChain", "processFrame, frame is null");
        } else if (eVar.m29310q() || eVar.m29309r()) {
            TXCLog.m29915i("AudioPreprocessChain", "processFrame, frame is isUnNormallFrame");
            AbstractC12644i iVar = this.f43809g;
            if (iVar != null) {
                iVar.mo28488a(eVar);
            }
        } else if (eVar.m29311p()) {
            TXCLog.m29916e("AudioPreprocessChain", "processFrame, frame is end");
            AbstractC12644i iVar2 = this.f43809g;
            if (iVar2 != null) {
                iVar2.mo28488a(eVar);
            }
        } else {
            if (this.f43819q.m28845c() || this.f43811i != this.f43817o.f43443b) {
                this.f43818p = this.f43819q.m28849a(eVar.m29331e());
                this.f43807e.setSpeed(this.f43818p);
                if (this.f43813k == -1) {
                    this.f43813k = eVar.m29331e();
                }
                this.f43812j.add(m28889l());
            } else {
                this.f43812j.add(Long.valueOf(eVar.m29331e()));
            }
            C12586e a = m28916a(eVar.m29340b(), m28909b(eVar));
            AbstractC12644i iVar3 = this.f43809g;
            if (iVar3 != null) {
                iVar3.mo28488a(a);
            }
        }
    }

    /* renamed from: i */
    public void m28892i() {
        AbstractC12644i iVar;
        TXJNIAudioResampler tXJNIAudioResampler = this.f43807e;
        if (tXJNIAudioResampler != null) {
            short[] flushBuffer = tXJNIAudioResampler.flushBuffer();
            if (!(this.f43811i == this.f43817o.f43443b || this.f43817o.f43442a != 2 || flushBuffer == null)) {
                this.f43806d.m27509a(1, 2);
                flushBuffer = this.f43806d.m27508a(flushBuffer);
            }
            C12586e eVar = null;
            if (flushBuffer != null && flushBuffer.length > 0) {
                this.f43812j.add(Long.valueOf(m28889l().longValue()));
                eVar = m28916a((ByteBuffer) null, flushBuffer);
            }
            if (eVar != null && (iVar = this.f43809g) != null) {
                iVar.mo28488a(eVar);
            }
        }
    }

    /* renamed from: l */
    private Long m28889l() {
        long j;
        int i = this.f43815m;
        if (i == 0) {
            j = this.f43813k;
        } else {
            j = this.f43813k + ((i * 1024000000) / this.f43817o.f43443b);
        }
        this.f43815m++;
        return Long.valueOf(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public long m28927a(int i) {
        long j = this.f43814l;
        if (j == -1) {
            j = this.f43813k;
        }
        this.f43814l = ((i * 1000000) / ((this.f43817o.f43443b * this.f43817o.f43442a) * 2)) + j;
        return j;
    }

    /* renamed from: a */
    private C12586e m28916a(ByteBuffer byteBuffer, short[] sArr) {
        short[] sArr2;
        if (!(sArr == null || sArr.length == 0)) {
            LinkedList<Long> linkedList = this.f43812j;
            if (linkedList == null || linkedList.size() == 0) {
                TXCLog.m29916e("AudioPreprocessChain", "doMixer mTimeQueue:" + this.f43812j);
            } else {
                long longValue = this.f43812j.pollFirst().longValue();
                if (this.f43816n.f43322h) {
                    if (longValue >= this.f43816n.f43318d) {
                        this.f43808f.m27549a(m28911b(sArr.length * 2));
                        sArr2 = this.f43808f.m27541a(sArr);
                    } else {
                        this.f43805c.m27512a(this.f43816n.f43320f);
                        sArr2 = this.f43805c.m27511a(sArr);
                    }
                    return m28915a(byteBuffer, sArr2, longValue);
                }
                this.f43805c.m27512a(this.f43816n.f43320f);
                return m28915a(byteBuffer, this.f43805c.m27511a(sArr), longValue);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:20:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009d  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public float m28911b(int r14) {
        /*
            r13 = this;
            com.tencent.liteav.c.b r0 = r13.f43816n
            boolean r0 = r0.f43324j
            if (r0 != 0) goto Lb
            com.tencent.liteav.c.b r14 = r13.f43816n
            float r14 = r14.f43321g
            return r14
        Lb:
            double r0 = r13.f43827y
            double r2 = (double) r14
            com.tencent.liteav.d.b r14 = r13.f43817o
            int r14 = r14.f43443b
            com.tencent.liteav.d.b r4 = r13.f43817o
            int r4 = r4.f43442a
            int r14 = r14 * r4
            double r4 = (double) r14
            r6 = 4611686018427387904(0x4000000000000000, double:2.0)
            java.lang.Double.isNaN(r4)
            double r4 = r4 * r6
            java.lang.Double.isNaN(r2)
            double r2 = r2 / r4
            double r0 = r0 + r2
            r13.f43827y = r0
            com.tencent.liteav.c.b r14 = r13.f43816n
            long r0 = r14.f43325k
            float r14 = (float) r0
            r0 = 1148846080(0x447a0000, float:1000.0)
            float r14 = r14 / r0
            com.tencent.liteav.c.b r1 = r13.f43816n
            long r1 = r1.f43326l
            float r1 = (float) r1
            float r1 = r1 / r0
            com.tencent.liteav.c.b r0 = r13.f43816n
            long r2 = r0.f43325k
            r0 = 1065353216(0x3f800000, float:1.0)
            r4 = 4621819117588971520(0x4024000000000000, double:10.0)
            r6 = 0
            r8 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r10 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r10 <= 0) goto L65
            double r2 = r13.f43827y
            double r10 = (double) r14
            int r12 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r12 > 0) goto L65
            float r14 = r14 + r0
            double r0 = (double) r14
            double r0 = java.lang.Math.log10(r0)
            double r0 = r0 / r8
            double r0 = java.lang.Math.pow(r4, r0)
            double r2 = r13.f43827y
            double r2 = r2 + r8
            double r2 = java.lang.Math.log10(r2)
            double r0 = java.lang.Math.log10(r0)
        L62:
            double r0 = r2 / r0
            goto L95
        L65:
            com.tencent.liteav.c.b r14 = r13.f43816n
            long r2 = r14.f43326l
            int r14 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r14 <= 0) goto L94
            double r2 = r13.f43827y
            double r6 = r13.f43828z
            double r10 = (double) r1
            java.lang.Double.isNaN(r10)
            double r6 = r6 - r10
            int r14 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r14 < 0) goto L94
            float r1 = r1 + r0
            double r0 = (double) r1
            double r0 = java.lang.Math.log10(r0)
            double r0 = r0 / r8
            double r0 = java.lang.Math.pow(r4, r0)
            double r2 = r13.f43828z
            double r2 = r2 + r8
            double r4 = r13.f43827y
            double r2 = r2 - r4
            double r2 = java.lang.Math.log10(r2)
            double r0 = java.lang.Math.log10(r0)
            goto L62
        L94:
            r0 = r8
        L95:
            r2 = 0
            int r14 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r14 >= 0) goto L9d
            r0 = r2
            goto La2
        L9d:
            int r14 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r14 <= 0) goto La2
            r0 = r8
        La2:
            com.tencent.liteav.c.b r14 = r13.f43816n
            float r14 = r14.f43321g
            double r2 = (double) r14
            java.lang.Double.isNaN(r2)
            double r2 = r2 * r0
            float r14 = (float) r2
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteav.p375f.C12680b.m28911b(int):float");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public C12586e m28915a(ByteBuffer byteBuffer, short[] sArr, long j) {
        ByteBuffer a = C12999b.m27552a(byteBuffer, sArr);
        C12586e eVar = new C12586e();
        eVar.m29333d(sArr.length * 2);
        eVar.m29343a(a);
        eVar.m29324h(this.f43817o.f43442a);
        eVar.m29326g(this.f43817o.f43443b);
        eVar.m29338b(j);
        eVar.m29345a(j);
        return eVar;
    }

    /* renamed from: b */
    private short[] m28909b(C12586e eVar) {
        m28904c(eVar);
        short[] a = C12999b.m27553a(eVar.m29340b(), eVar.m29327g());
        if (this.f43811i == this.f43817o.f43443b || this.f43817o.f43442a != 2) {
            if (this.f43810h != this.f43817o.f43442a) {
                a = this.f43806d.m27508a(a);
            }
            return (this.f43818p == 1.0f && this.f43811i == this.f43817o.f43443b) ? a : this.f43807e.resample(a);
        }
        if (this.f43810h == 2) {
            this.f43806d.m27509a(2, 1);
            if (a != null) {
                a = this.f43806d.m27508a(a);
            }
        }
        if (!(this.f43818p == 1.0f && this.f43811i == this.f43817o.f43443b)) {
            a = this.f43807e.resample(a);
        }
        if (a == null) {
            return a;
        }
        this.f43806d.m27509a(1, 2);
        return this.f43806d.m27508a(a);
    }

    /* renamed from: c */
    private void m28904c(C12586e eVar) {
        if (this.f43810h != eVar.m29319k()) {
            this.f43810h = eVar.m29319k();
            TXCLog.m29915i("AudioPreprocessChain", "setAudioFormat initResampler setChannelCount");
            this.f43807e.setChannelCount(this.f43817o.f43442a);
            this.f43806d.m27509a(this.f43810h, this.f43817o.f43442a);
        }
        if (this.f43811i != eVar.m29321j()) {
            this.f43811i = eVar.m29321j();
            TXCLog.m29915i("AudioPreprocessChain", "setAudioFormat initResampler setSampleRate");
            this.f43807e.setSampleRate(this.f43811i, this.f43817o.f43443b);
        }
    }

    /* renamed from: b */
    public void m28906b(boolean z) {
        this.f43820r = z;
    }

    /* renamed from: c */
    public void m28902c(boolean z) {
        this.f43823u.set(z);
    }

    /* renamed from: j */
    public boolean m28891j() {
        return this.f43824v.get();
    }

    /* renamed from: com.tencent.liteav.f.b$a */
    /* loaded from: classes5.dex */
    class HandlerC12681a extends Handler {
        public HandlerC12681a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 10000) {
                m28888a();
            }
        }

        /* renamed from: a */
        private void m28888a() {
            C12586e c;
            boolean b;
            if (!C12680b.this.f43824v.get()) {
                if (!C12680b.this.f43823u.get()) {
                    sendEmptyMessageDelayed(10000, 10L);
                    return;
                }
                synchronized (C12680b.this.f43825w) {
                    c = C12680b.this.f43808f.m27534c();
                    b = C12680b.this.f43808f.m27539b();
                }
                if (c == null && b) {
                    C12680b.this.f43824v.set(true);
                    C12586e b2 = m28887b();
                    if (C12680b.this.f43809g != null) {
                        C12680b.this.f43809g.mo28488a(b2);
                        return;
                    }
                }
                if (!(c == null || c.m29340b() == null)) {
                    float b3 = C12680b.this.m28911b(c.m29327g());
                    TXCLog.m29915i("AudioPreprocessChain", "BgmHandler, bgmVolume = " + b3);
                    if (b3 != 1.0f) {
                        C12680b.this.f43805c.m27512a(b3);
                        c = C12680b.this.m28915a(c.m29340b(), C12680b.this.f43805c.m27511a(C12999b.m27553a(c.m29340b(), c.m29327g())), c.m29331e());
                    }
                    long a = C12680b.this.m28927a(c.m29327g());
                    if (a == -1) {
                        a = 0;
                    }
                    c.m29345a(a);
                    TXCLog.m29915i("AudioPreprocessChain", "BgmHandler pts:" + a + ", duration:" + C12680b.this.f43826x);
                    if (C12680b.this.f43826x == 0 && C12680b.this.f43803a != null) {
                        C12680b bVar = C12680b.this;
                        bVar.f43826x = bVar.f43803a.m29331e();
                    }
                    if (a >= C12680b.this.f43826x) {
                        C12680b.this.f43824v.set(true);
                        C12586e b4 = m28887b();
                        if (C12680b.this.f43809g != null) {
                            C12680b.this.f43809g.mo28488a(b4);
                            return;
                        }
                    }
                    c.m29345a(a);
                    if (C12680b.this.f43809g != null) {
                        C12680b.this.f43809g.mo28488a(c);
                    }
                }
                sendEmptyMessageDelayed(10000, 10L);
            }
        }

        /* renamed from: b */
        private C12586e m28887b() {
            C12586e eVar = new C12586e();
            eVar.m29333d(0);
            eVar.m29345a(0L);
            eVar.m29336c(4);
            return eVar;
        }
    }
}
