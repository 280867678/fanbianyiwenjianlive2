package p063c.p118i.p119a.p120a.p141j2;

import android.media.MediaCodec;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import p063c.p118i.p119a.p120a.p124e2.C1742b;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2444k;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.j2.m */
/* loaded from: classes.dex */
class C2063m {

    /* renamed from: a */
    private static final ArrayDeque<C2065b> f9058a = new ArrayDeque<>();

    /* renamed from: b */
    private static final Object f9059b = new Object();

    /* renamed from: c */
    private final MediaCodec f9060c;

    /* renamed from: d */
    private final HandlerThread f9061d;

    /* renamed from: e */
    private Handler f9062e;

    /* renamed from: f */
    private final AtomicReference<RuntimeException> f9063f;

    /* renamed from: g */
    private final C2444k f9064g;

    /* renamed from: h */
    private final boolean f9065h;

    /* renamed from: i */
    private boolean f9066i;

    /* renamed from: c.i.a.a.j2.m$a */
    /* loaded from: classes.dex */
    class HandlerC2064a extends Handler {
        HandlerC2064a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            C2063m.this.m9915f(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.j2.m$b */
    /* loaded from: classes.dex */
    public static class C2065b {

        /* renamed from: a */
        public int f9068a;

        /* renamed from: b */
        public int f9069b;

        /* renamed from: c */
        public int f9070c;

        /* renamed from: d */
        public final MediaCodec.CryptoInfo f9071d = new MediaCodec.CryptoInfo();

        /* renamed from: e */
        public long f9072e;

        /* renamed from: f */
        public int f9073f;

        C2065b() {
        }

        /* renamed from: a */
        public void mo7898a(int i, int i2, int i3, long j, int i4) {
            this.f9068a = i;
            this.f9069b = i2;
            this.f9070c = i3;
            this.f9072e = j;
            this.f9073f = i4;
        }
    }

    public C2063m(MediaCodec mediaCodec, HandlerThread handlerThread, boolean z) {
        this(mediaCodec, handlerThread, z, new C2444k());
    }

    C2063m(MediaCodec mediaCodec, HandlerThread handlerThread, boolean z, C2444k c2444k) {
        this.f9060c = mediaCodec;
        this.f9061d = handlerThread;
        this.f9064g = c2444k;
        this.f9063f = new AtomicReference<>();
        this.f9065h = z || m9921m();
    }

    /* renamed from: b */
    private void m9911b() {
        this.f9064g.mo8932b();
        ((Handler) C2458p0.m11962i(this.f9062e)).obtainMessage(2).sendToTarget();
        this.f9064g.mo8931a();
    }

    /* renamed from: c */
    private static void m9912c(C1742b c1742b, MediaCodec.CryptoInfo cryptoInfo) {
        cryptoInfo.numSubSamples = c1742b.f7704f;
        cryptoInfo.numBytesOfClearData = m9914e(c1742b.f7702d, cryptoInfo.numBytesOfClearData);
        cryptoInfo.numBytesOfEncryptedData = m9914e(c1742b.f7703e, cryptoInfo.numBytesOfEncryptedData);
        cryptoInfo.key = (byte[]) C2427f.m11766e(m9913d(c1742b.f7700b, cryptoInfo.key));
        cryptoInfo.iv = (byte[]) C2427f.m11766e(m9913d(c1742b.f7699a, cryptoInfo.iv));
        cryptoInfo.mode = c1742b.f7701c;
        if (C2458p0.f10466a >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(c1742b.f7705g, c1742b.f7706h));
        }
    }

    /* renamed from: d */
    private static byte[] m9913d(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return bArr2;
        }
        if (bArr2 == null || bArr2.length < bArr.length) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    /* renamed from: e */
    private static int[] m9914e(int[] iArr, int[] iArr2) {
        if (iArr == null) {
            return iArr2;
        }
        if (iArr2 == null || iArr2.length < iArr.length) {
            return Arrays.copyOf(iArr, iArr.length);
        }
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m9915f(Message message) {
        C2065b c2065b;
        int i = message.what;
        if (i == 0) {
            c2065b = (C2065b) message.obj;
            m9916g(c2065b.f9068a, c2065b.f9069b, c2065b.f9070c, c2065b.f9072e, c2065b.f9073f);
        } else if (i != 1) {
            if (i != 2) {
                mo7893q(new IllegalStateException(String.valueOf(message.what)));
            } else {
                this.f9064g.mo8934d();
            }
            c2065b = null;
        } else {
            c2065b = (C2065b) message.obj;
            m9917h(c2065b.f9068a, c2065b.f9069b, c2065b.f9071d, c2065b.f9072e, c2065b.f9073f);
        }
        if (c2065b != null) {
            m9922p(c2065b);
        }
    }

    /* renamed from: g */
    private void m9916g(int i, int i2, int i3, long j, int i4) {
        try {
            this.f9060c.queueInputBuffer(i, i2, i3, j, i4);
        } catch (RuntimeException e) {
            mo7893q(e);
        }
    }

    /* renamed from: h */
    private void m9917h(int i, int i2, MediaCodec.CryptoInfo cryptoInfo, long j, int i3) {
        try {
            if (this.f9065h) {
                synchronized (f9059b) {
                    this.f9060c.queueSecureInputBuffer(i, i2, cryptoInfo, j, i3);
                }
            } else {
                this.f9060c.queueSecureInputBuffer(i, i2, cryptoInfo, j, i3);
            }
        } catch (RuntimeException e) {
            mo7893q(e);
        }
    }

    /* renamed from: j */
    private void m9918j() {
        ((Handler) C2458p0.m11962i(this.f9062e)).removeCallbacksAndMessages(null);
        m9911b();
        m9920l();
    }

    /* renamed from: k */
    private static C2065b m9919k() {
        ArrayDeque<C2065b> arrayDeque = f9058a;
        synchronized (arrayDeque) {
            if (arrayDeque.isEmpty()) {
                return new C2065b();
            }
            return arrayDeque.removeFirst();
        }
    }

    /* renamed from: l */
    private void m9920l() {
        RuntimeException andSet = this.f9063f.getAndSet(null);
        if (andSet == null) {
            return;
        }
        throw andSet;
    }

    /* renamed from: m */
    private static boolean m9921m() {
        String m11935U0 = C2458p0.m11935U0(C2458p0.f10468c);
        return m11935U0.contains("samsung") || m11935U0.contains("motorola");
    }

    /* renamed from: p */
    private static void m9922p(C2065b c2065b) {
        ArrayDeque<C2065b> arrayDeque = f9058a;
        synchronized (arrayDeque) {
            arrayDeque.add(c2065b);
        }
    }

    /* renamed from: i */
    public void mo7890i() {
        if (this.f9066i) {
            try {
                m9918j();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e);
            }
        }
    }

    /* renamed from: n */
    public void mo7891n(int i, int i2, int i3, long j, int i4) {
        m9920l();
        C2065b m9919k = m9919k();
        m9919k.mo7898a(i, i2, i3, j, i4);
        ((Handler) C2458p0.m11962i(this.f9062e)).obtainMessage(0, m9919k).sendToTarget();
    }

    /* renamed from: o */
    public void mo7892o(int i, int i2, C1742b c1742b, long j, int i3) {
        m9920l();
        C2065b m9919k = m9919k();
        m9919k.mo7898a(i, i2, 0, j, i3);
        m9912c(c1742b, m9919k.f9071d);
        ((Handler) C2458p0.m11962i(this.f9062e)).obtainMessage(1, m9919k).sendToTarget();
    }

    /* renamed from: q */
    void mo7893q(RuntimeException runtimeException) {
        this.f9063f.set(runtimeException);
    }

    /* renamed from: r */
    public void mo7894r() {
        if (this.f9066i) {
            mo7890i();
            this.f9061d.quit();
        }
        this.f9066i = false;
    }

    /* renamed from: s */
    public void mo7895s() {
        if (!this.f9066i) {
            this.f9061d.start();
            this.f9062e = new HandlerC2064a(this.f9061d.getLooper());
            this.f9066i = true;
        }
    }

    /* renamed from: t */
    public void mo7896t() {
        m9911b();
    }
}
