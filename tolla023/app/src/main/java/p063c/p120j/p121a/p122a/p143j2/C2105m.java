package p063c.p120j.p121a.p122a.p143j2;

import android.media.MediaCodec;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import p063c.p120j.p121a.p122a.p126e2.C1784b;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2486k;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.j2.m */
/* loaded from: classes.dex */
class C2105m {

    /* renamed from: a */
    private static final ArrayDeque<C2107b> f9092a = new ArrayDeque<>();

    /* renamed from: b */
    private static final Object f9093b = new Object();

    /* renamed from: c */
    private final MediaCodec f9094c;

    /* renamed from: d */
    private final HandlerThread f9095d;

    /* renamed from: e */
    private Handler f9096e;

    /* renamed from: f */
    private final AtomicReference<RuntimeException> f9097f;

    /* renamed from: g */
    private final C2486k f9098g;

    /* renamed from: h */
    private final boolean f9099h;

    /* renamed from: i */
    private boolean f9100i;

    /* renamed from: c.j.a.a.j2.m$a */
    /* loaded from: classes.dex */
    class HandlerC2106a extends Handler {
        HandlerC2106a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            C2105m.this.m19869f(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.j2.m$b */
    /* loaded from: classes.dex */
    public static class C2107b {

        /* renamed from: a */
        public int f9102a;

        /* renamed from: b */
        public int f9103b;

        /* renamed from: c */
        public int f9104c;

        /* renamed from: d */
        public final MediaCodec.CryptoInfo f9105d = new MediaCodec.CryptoInfo();

        /* renamed from: e */
        public long f9106e;

        /* renamed from: f */
        public int f9107f;

        C2107b() {
        }

        /* renamed from: a */
        public void m19854a(int i, int i2, int i3, long j, int i4) {
            this.f9102a = i;
            this.f9103b = i2;
            this.f9104c = i3;
            this.f9106e = j;
            this.f9107f = i4;
        }
    }

    public C2105m(MediaCodec mediaCodec, HandlerThread handlerThread, boolean z) {
        this(mediaCodec, handlerThread, z, new C2486k());
    }

    C2105m(MediaCodec mediaCodec, HandlerThread handlerThread, boolean z, C2486k c2486k) {
        this.f9094c = mediaCodec;
        this.f9095d = handlerThread;
        this.f9098g = c2486k;
        this.f9097f = new AtomicReference<>();
        this.f9099h = z || m19862m();
    }

    /* renamed from: b */
    private void m19873b() {
        this.f9098g.m18514b();
        ((Handler) C2500p0.m18394i(this.f9096e)).obtainMessage(2).sendToTarget();
        this.f9098g.m18515a();
    }

    /* renamed from: c */
    private static void m19872c(C1784b c1784b, MediaCodec.CryptoInfo cryptoInfo) {
        cryptoInfo.numSubSamples = c1784b.f7738f;
        cryptoInfo.numBytesOfClearData = m19870e(c1784b.f7736d, cryptoInfo.numBytesOfClearData);
        cryptoInfo.numBytesOfEncryptedData = m19870e(c1784b.f7737e, cryptoInfo.numBytesOfEncryptedData);
        cryptoInfo.key = (byte[]) C2469f.m18567e(m19871d(c1784b.f7734b, cryptoInfo.key));
        cryptoInfo.iv = (byte[]) C2469f.m18567e(m19871d(c1784b.f7733a, cryptoInfo.iv));
        cryptoInfo.mode = c1784b.f7735c;
        if (C2500p0.f10500a >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(c1784b.f7739g, c1784b.f7740h));
        }
    }

    /* renamed from: d */
    private static byte[] m19871d(byte[] bArr, byte[] bArr2) {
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
    private static int[] m19870e(int[] iArr, int[] iArr2) {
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
    public void m19869f(Message message) {
        C2107b c2107b;
        int i = message.what;
        if (i == 0) {
            c2107b = (C2107b) message.obj;
            m19868g(c2107b.f9102a, c2107b.f9103b, c2107b.f9104c, c2107b.f9106e, c2107b.f9107f);
        } else if (i != 1) {
            if (i != 2) {
                m19858q(new IllegalStateException(String.valueOf(message.what)));
            } else {
                this.f9098g.m18512d();
            }
            c2107b = null;
        } else {
            c2107b = (C2107b) message.obj;
            m19867h(c2107b.f9102a, c2107b.f9103b, c2107b.f9105d, c2107b.f9106e, c2107b.f9107f);
        }
        if (c2107b != null) {
            m19859p(c2107b);
        }
    }

    /* renamed from: g */
    private void m19868g(int i, int i2, int i3, long j, int i4) {
        try {
            this.f9094c.queueInputBuffer(i, i2, i3, j, i4);
        } catch (RuntimeException e) {
            m19858q(e);
        }
    }

    /* renamed from: h */
    private void m19867h(int i, int i2, MediaCodec.CryptoInfo cryptoInfo, long j, int i3) {
        try {
            if (this.f9099h) {
                synchronized (f9093b) {
                    this.f9094c.queueSecureInputBuffer(i, i2, cryptoInfo, j, i3);
                }
            } else {
                this.f9094c.queueSecureInputBuffer(i, i2, cryptoInfo, j, i3);
            }
        } catch (RuntimeException e) {
            m19858q(e);
        }
    }

    /* renamed from: j */
    private void m19865j() {
        ((Handler) C2500p0.m18394i(this.f9096e)).removeCallbacksAndMessages(null);
        m19873b();
        m19863l();
    }

    /* renamed from: k */
    private static C2107b m19864k() {
        ArrayDeque<C2107b> arrayDeque = f9092a;
        synchronized (arrayDeque) {
            if (arrayDeque.isEmpty()) {
                return new C2107b();
            }
            return arrayDeque.removeFirst();
        }
    }

    /* renamed from: l */
    private void m19863l() {
        RuntimeException andSet = this.f9097f.getAndSet(null);
        if (andSet == null) {
            return;
        }
        throw andSet;
    }

    /* renamed from: m */
    private static boolean m19862m() {
        String m18421U0 = C2500p0.m18421U0(C2500p0.f10502c);
        return m18421U0.contains("samsung") || m18421U0.contains("motorola");
    }

    /* renamed from: p */
    private static void m19859p(C2107b c2107b) {
        ArrayDeque<C2107b> arrayDeque = f9092a;
        synchronized (arrayDeque) {
            arrayDeque.add(c2107b);
        }
    }

    /* renamed from: i */
    public void m19866i() {
        if (this.f9100i) {
            try {
                m19865j();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e);
            }
        }
    }

    /* renamed from: n */
    public void m19861n(int i, int i2, int i3, long j, int i4) {
        m19863l();
        C2107b m19864k = m19864k();
        m19864k.m19854a(i, i2, i3, j, i4);
        ((Handler) C2500p0.m18394i(this.f9096e)).obtainMessage(0, m19864k).sendToTarget();
    }

    /* renamed from: o */
    public void m19860o(int i, int i2, C1784b c1784b, long j, int i3) {
        m19863l();
        C2107b m19864k = m19864k();
        m19864k.m19854a(i, i2, 0, j, i3);
        m19872c(c1784b, m19864k.f9105d);
        ((Handler) C2500p0.m18394i(this.f9096e)).obtainMessage(1, m19864k).sendToTarget();
    }

    /* renamed from: q */
    void m19858q(RuntimeException runtimeException) {
        this.f9097f.set(runtimeException);
    }

    /* renamed from: r */
    public void m19857r() {
        if (this.f9100i) {
            m19866i();
            this.f9095d.quit();
        }
        this.f9100i = false;
    }

    /* renamed from: s */
    public void m19856s() {
        if (!this.f9100i) {
            this.f9095d.start();
            this.f9096e = new HandlerC2106a(this.f9095d.getLooper());
            this.f9100i = true;
        }
    }

    /* renamed from: t */
    public void m19855t() {
        m19873b();
    }
}
