package p063c.p118i.p119a.p120a.p141j2;

import android.media.MediaCodec;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import p063c.p118i.p119a.p120a.p124e2.C1760b;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2462k;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.j2.m */
/* loaded from: classes.dex */
class C2081m {

    /* renamed from: a */
    private static final ArrayDeque<C2083b> f9064a = new ArrayDeque<>();

    /* renamed from: b */
    private static final Object f9065b = new Object();

    /* renamed from: c */
    private final MediaCodec f9066c;

    /* renamed from: d */
    private final HandlerThread f9067d;

    /* renamed from: e */
    private Handler f9068e;

    /* renamed from: f */
    private final AtomicReference<RuntimeException> f9069f;

    /* renamed from: g */
    private final C2462k f9070g;

    /* renamed from: h */
    private final boolean f9071h;

    /* renamed from: i */
    private boolean f9072i;

    /* renamed from: c.i.a.a.j2.m$a */
    /* loaded from: classes.dex */
    class HandlerC2082a extends Handler {
        HandlerC2082a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            C2081m.this.m18862f(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.j2.m$b */
    /* loaded from: classes.dex */
    public static class C2083b {

        /* renamed from: a */
        public int f9074a;

        /* renamed from: b */
        public int f9075b;

        /* renamed from: c */
        public int f9076c;

        /* renamed from: d */
        public final MediaCodec.CryptoInfo f9077d = new MediaCodec.CryptoInfo();

        /* renamed from: e */
        public long f9078e;

        /* renamed from: f */
        public int f9079f;

        C2083b() {
        }

        /* renamed from: a */
        public void m18847a(int i, int i2, int i3, long j, int i4) {
            this.f9074a = i;
            this.f9075b = i2;
            this.f9076c = i3;
            this.f9078e = j;
            this.f9079f = i4;
        }
    }

    public C2081m(MediaCodec mediaCodec, HandlerThread handlerThread, boolean z) {
        this(mediaCodec, handlerThread, z, new C2462k());
    }

    C2081m(MediaCodec mediaCodec, HandlerThread handlerThread, boolean z, C2462k c2462k) {
        this.f9066c = mediaCodec;
        this.f9067d = handlerThread;
        this.f9070g = c2462k;
        this.f9069f = new AtomicReference<>();
        this.f9071h = z || m18855m();
    }

    /* renamed from: b */
    private void m18866b() {
        this.f9070g.m17507b();
        ((Handler) C2476p0.m17387i(this.f9068e)).obtainMessage(2).sendToTarget();
        this.f9070g.m17508a();
    }

    /* renamed from: c */
    private static void m18865c(C1760b c1760b, MediaCodec.CryptoInfo cryptoInfo) {
        cryptoInfo.numSubSamples = c1760b.f7710f;
        cryptoInfo.numBytesOfClearData = m18863e(c1760b.f7708d, cryptoInfo.numBytesOfClearData);
        cryptoInfo.numBytesOfEncryptedData = m18863e(c1760b.f7709e, cryptoInfo.numBytesOfEncryptedData);
        cryptoInfo.key = (byte[]) C2445f.m17560e(m18864d(c1760b.f7706b, cryptoInfo.key));
        cryptoInfo.iv = (byte[]) C2445f.m17560e(m18864d(c1760b.f7705a, cryptoInfo.iv));
        cryptoInfo.mode = c1760b.f7707c;
        if (C2476p0.f10472a >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(c1760b.f7711g, c1760b.f7712h));
        }
    }

    /* renamed from: d */
    private static byte[] m18864d(byte[] bArr, byte[] bArr2) {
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
    private static int[] m18863e(int[] iArr, int[] iArr2) {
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
    public void m18862f(Message message) {
        C2083b c2083b;
        int i = message.what;
        if (i == 0) {
            c2083b = (C2083b) message.obj;
            m18861g(c2083b.f9074a, c2083b.f9075b, c2083b.f9076c, c2083b.f9078e, c2083b.f9079f);
        } else if (i != 1) {
            if (i != 2) {
                m18851q(new IllegalStateException(String.valueOf(message.what)));
            } else {
                this.f9070g.m17505d();
            }
            c2083b = null;
        } else {
            c2083b = (C2083b) message.obj;
            m18860h(c2083b.f9074a, c2083b.f9075b, c2083b.f9077d, c2083b.f9078e, c2083b.f9079f);
        }
        if (c2083b != null) {
            m18852p(c2083b);
        }
    }

    /* renamed from: g */
    private void m18861g(int i, int i2, int i3, long j, int i4) {
        try {
            this.f9066c.queueInputBuffer(i, i2, i3, j, i4);
        } catch (RuntimeException e) {
            m18851q(e);
        }
    }

    /* renamed from: h */
    private void m18860h(int i, int i2, MediaCodec.CryptoInfo cryptoInfo, long j, int i3) {
        try {
            if (this.f9071h) {
                synchronized (f9065b) {
                    this.f9066c.queueSecureInputBuffer(i, i2, cryptoInfo, j, i3);
                }
            } else {
                this.f9066c.queueSecureInputBuffer(i, i2, cryptoInfo, j, i3);
            }
        } catch (RuntimeException e) {
            m18851q(e);
        }
    }

    /* renamed from: j */
    private void m18858j() {
        ((Handler) C2476p0.m17387i(this.f9068e)).removeCallbacksAndMessages(null);
        m18866b();
        m18856l();
    }

    /* renamed from: k */
    private static C2083b m18857k() {
        ArrayDeque<C2083b> arrayDeque = f9064a;
        synchronized (arrayDeque) {
            if (arrayDeque.isEmpty()) {
                return new C2083b();
            }
            return arrayDeque.removeFirst();
        }
    }

    /* renamed from: l */
    private void m18856l() {
        RuntimeException andSet = this.f9069f.getAndSet(null);
        if (andSet == null) {
            return;
        }
        throw andSet;
    }

    /* renamed from: m */
    private static boolean m18855m() {
        String m17414U0 = C2476p0.m17414U0(C2476p0.f10474c);
        return m17414U0.contains("samsung") || m17414U0.contains("motorola");
    }

    /* renamed from: p */
    private static void m18852p(C2083b c2083b) {
        ArrayDeque<C2083b> arrayDeque = f9064a;
        synchronized (arrayDeque) {
            arrayDeque.add(c2083b);
        }
    }

    /* renamed from: i */
    public void m18859i() {
        if (this.f9072i) {
            try {
                m18858j();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e);
            }
        }
    }

    /* renamed from: n */
    public void m18854n(int i, int i2, int i3, long j, int i4) {
        m18856l();
        C2083b m18857k = m18857k();
        m18857k.m18847a(i, i2, i3, j, i4);
        ((Handler) C2476p0.m17387i(this.f9068e)).obtainMessage(0, m18857k).sendToTarget();
    }

    /* renamed from: o */
    public void m18853o(int i, int i2, C1760b c1760b, long j, int i3) {
        m18856l();
        C2083b m18857k = m18857k();
        m18857k.m18847a(i, i2, 0, j, i3);
        m18865c(c1760b, m18857k.f9077d);
        ((Handler) C2476p0.m17387i(this.f9068e)).obtainMessage(1, m18857k).sendToTarget();
    }

    /* renamed from: q */
    void m18851q(RuntimeException runtimeException) {
        this.f9069f.set(runtimeException);
    }

    /* renamed from: r */
    public void m18850r() {
        if (this.f9072i) {
            m18859i();
            this.f9067d.quit();
        }
        this.f9072i = false;
    }

    /* renamed from: s */
    public void m18849s() {
        if (!this.f9072i) {
            this.f9067d.start();
            this.f9068e = new HandlerC2082a(this.f9067d.getLooper());
            this.f9072i = true;
        }
    }

    /* renamed from: t */
    public void m18848t() {
        m18866b();
    }
}
