package p446h.p447i0.p454i;

import com.arialyy.aria.core.inf.IOptionConstant;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import p421f.C7145r;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p446h.C7550v;
import p446h.p447i0.C7340b;
import p460i.AbstractC7570b0;
import p460i.AbstractC7588h;
import p460i.AbstractC7610z;
import p460i.C7572c0;
import p460i.C7575d;
import p460i.C7584f;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: h.i0.i.i */
/* loaded from: classes2.dex */
public final class C7454i {

    /* renamed from: a */
    public static final C7455a f29998a = new C7455a(null);

    /* renamed from: b */
    private long f29999b;

    /* renamed from: c */
    private long f30000c;

    /* renamed from: d */
    private long f30001d;

    /* renamed from: e */
    private long f30002e;

    /* renamed from: f */
    private final ArrayDeque<C7550v> f30003f;

    /* renamed from: g */
    private boolean f30004g;

    /* renamed from: h */
    private final C7457c f30005h;

    /* renamed from: i */
    private final C7456b f30006i;

    /* renamed from: j */
    private final C7458d f30007j = new C7458d();

    /* renamed from: k */
    private final C7458d f30008k = new C7458d();

    /* renamed from: l */
    private EnumC7421b f30009l;

    /* renamed from: m */
    private IOException f30010m;

    /* renamed from: n */
    private final int f30011n;

    /* renamed from: o */
    private final C7429f f30012o;

    /* renamed from: h.i0.i.i$a */
    /* loaded from: classes2.dex */
    public static final class C7455a {
        private C7455a() {
        }

        public /* synthetic */ C7455a(C7256g c7256g) {
            this();
        }
    }

    /* renamed from: h.i0.i.i$b */
    /* loaded from: classes2.dex */
    public final class C7456b implements AbstractC7610z {

        /* renamed from: a */
        private final C7584f f30013a = new C7584f();

        /* renamed from: b */
        private C7550v f30014b;

        /* renamed from: c */
        private boolean f30015c;

        /* renamed from: d */
        private boolean f30016d;

        public C7456b(boolean z) {
            this.f30016d = z;
        }

        /* renamed from: b */
        private final void m1004b(boolean z) {
            long min;
            boolean z2;
            synchronized (C7454i.this) {
                C7454i.this.m1012s().m669r();
                while (C7454i.this.m1013r() >= C7454i.this.m1014q() && !this.f30016d && !this.f30015c && C7454i.this.m1023h() == null) {
                    C7454i.this.m1032D();
                }
                C7454i.this.m1012s().m995y();
                C7454i.this.m1028c();
                min = Math.min(C7454i.this.m1014q() - C7454i.this.m1013r(), this.f30013a.m626X());
                C7454i c7454i = C7454i.this;
                c7454i.m1034B(c7454i.m1013r() + min);
                z2 = z && min == this.f30013a.m626X() && C7454i.this.m1023h() == null;
                C7145r c7145r = C7145r.f29143a;
            }
            C7454i.this.m1012s().m669r();
            try {
                C7454i.this.m1024g().m1105t0(C7454i.this.m1021j(), z2, this.f30013a, min);
            } finally {
                C7454i.this.m1012s().m995y();
            }
        }

        @Override // p460i.AbstractC7610z, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            C7454i c7454i = C7454i.this;
            if (C7340b.f29560h && Thread.holdsLock(c7454i)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Thread ");
                Thread currentThread = Thread.currentThread();
                C7261l.m1864d(currentThread, "Thread.currentThread()");
                sb.append(currentThread.getName());
                sb.append(" MUST NOT hold lock on ");
                sb.append(c7454i);
                throw new AssertionError(sb.toString());
            }
            synchronized (C7454i.this) {
                if (this.f30015c) {
                    return;
                }
                boolean z = C7454i.this.m1023h() == null;
                C7145r c7145r = C7145r.f29143a;
                if (!C7454i.this.m1016o().f30016d) {
                    boolean z2 = this.f30013a.m626X() > 0;
                    if (this.f30014b != null) {
                        while (this.f30013a.m626X() > 0) {
                            m1004b(false);
                        }
                        C7429f m1024g = C7454i.this.m1024g();
                        int m1021j = C7454i.this.m1021j();
                        C7550v c7550v = this.f30014b;
                        C7261l.m1865c(c7550v);
                        m1024g.m1104u0(m1021j, z, C7340b.m1527K(c7550v));
                    } else if (z2) {
                        while (this.f30013a.m626X() > 0) {
                            m1004b(true);
                        }
                    } else if (z) {
                        C7454i.this.m1024g().m1105t0(C7454i.this.m1021j(), true, null, 0L);
                    }
                }
                synchronized (C7454i.this) {
                    this.f30015c = true;
                    C7145r c7145r2 = C7145r.f29143a;
                }
                C7454i.this.m1024g().flush();
                C7454i.this.m1029b();
            }
        }

        /* renamed from: d */
        public final boolean m1003d() {
            return this.f30015c;
        }

        @Override // p460i.AbstractC7610z
        /* renamed from: f */
        public C7572c0 mo485f() {
            return C7454i.this.m1012s();
        }

        @Override // p460i.AbstractC7610z, java.io.Flushable
        public void flush() {
            C7454i c7454i = C7454i.this;
            if (!C7340b.f29560h || !Thread.holdsLock(c7454i)) {
                synchronized (C7454i.this) {
                    C7454i.this.m1028c();
                    C7145r c7145r = C7145r.f29143a;
                }
                while (this.f30013a.m626X() > 0) {
                    m1004b(false);
                    C7454i.this.m1024g().flush();
                }
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7261l.m1864d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(c7454i);
            throw new AssertionError(sb.toString());
        }

        /* renamed from: l */
        public final boolean m1002l() {
            return this.f30016d;
        }

        @Override // p460i.AbstractC7610z
        /* renamed from: o */
        public void mo484o(C7584f c7584f, long j) {
            C7261l.m1863e(c7584f, "source");
            C7454i c7454i = C7454i.this;
            if (!C7340b.f29560h || !Thread.holdsLock(c7454i)) {
                this.f30013a.mo484o(c7584f, j);
                while (this.f30013a.m626X() >= IjkMediaMeta.AV_CH_TOP_FRONT_RIGHT) {
                    m1004b(false);
                }
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7261l.m1864d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(c7454i);
            throw new AssertionError(sb.toString());
        }
    }

    /* renamed from: h.i0.i.i$c */
    /* loaded from: classes2.dex */
    public final class C7457c implements AbstractC7570b0 {

        /* renamed from: a */
        private final C7584f f30018a = new C7584f();

        /* renamed from: b */
        private final C7584f f30019b = new C7584f();

        /* renamed from: c */
        private C7550v f30020c;

        /* renamed from: d */
        private boolean f30021d;

        /* renamed from: e */
        private final long f30022e;

        /* renamed from: f */
        private boolean f30023f;

        public C7457c(long j, boolean z) {
            this.f30022e = j;
            this.f30023f = z;
        }

        /* renamed from: D */
        private final void m999D(long j) {
            C7454i c7454i = C7454i.this;
            if (!C7340b.f29560h || !Thread.holdsLock(c7454i)) {
                C7454i.this.m1024g().m1106s0(j);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7261l.m1864d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(c7454i);
            throw new AssertionError(sb.toString());
        }

        /* renamed from: B */
        public final void m1001B(boolean z) {
            this.f30023f = z;
        }

        /* renamed from: C */
        public final void m1000C(C7550v c7550v) {
            this.f30020c = c7550v;
        }

        /* renamed from: b */
        public final boolean m998b() {
            return this.f30021d;
        }

        @Override // p460i.AbstractC7570b0
        /* renamed from: c */
        public long mo320c(C7584f c7584f, long j) {
            IOException iOException;
            long j2;
            boolean z;
            C7261l.m1863e(c7584f, "sink");
            if (!(j >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
            }
            do {
                iOException = null;
                synchronized (C7454i.this) {
                    C7454i.this.m1018m().m669r();
                    if (C7454i.this.m1023h() != null && (iOException = C7454i.this.m1022i()) == null) {
                        EnumC7421b m1023h = C7454i.this.m1023h();
                        C7261l.m1865c(m1023h);
                        iOException = new C7468n(m1023h);
                    }
                    if (this.f30021d) {
                        throw new IOException("stream closed");
                    }
                    if (this.f30019b.m626X() > 0) {
                        C7584f c7584f2 = this.f30019b;
                        j2 = c7584f2.mo320c(c7584f, Math.min(j, c7584f2.m626X()));
                        C7454i c7454i = C7454i.this;
                        c7454i.m1035A(c7454i.m1019l() + j2);
                        long m1019l = C7454i.this.m1019l() - C7454i.this.m1020k();
                        if (iOException == null && m1019l >= C7454i.this.m1024g().m1130X().m967c() / 2) {
                            C7454i.this.m1024g().m1100y0(C7454i.this.m1021j(), m1019l);
                            C7454i c7454i2 = C7454i.this;
                            c7454i2.m1005z(c7454i2.m1019l());
                        }
                    } else if (this.f30023f || iOException != null) {
                        j2 = -1;
                    } else {
                        C7454i.this.m1032D();
                        j2 = -1;
                        z = true;
                        C7454i.this.m1018m().m995y();
                        C7145r c7145r = C7145r.f29143a;
                    }
                    z = false;
                    C7454i.this.m1018m().m995y();
                    C7145r c7145r2 = C7145r.f29143a;
                }
            } while (z);
            if (j2 != -1) {
                m999D(j2);
                return j2;
            } else if (iOException == null) {
                return -1L;
            } else {
                C7261l.m1865c(iOException);
                throw iOException;
            }
        }

        @Override // p460i.AbstractC7570b0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            long m626X;
            synchronized (C7454i.this) {
                this.f30021d = true;
                m626X = this.f30019b.m626X();
                this.f30019b.m622b();
                C7454i c7454i = C7454i.this;
                if (c7454i == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                }
                c7454i.notifyAll();
                C7145r c7145r = C7145r.f29143a;
            }
            if (m626X > 0) {
                m999D(m626X);
            }
            C7454i.this.m1029b();
        }

        /* renamed from: d */
        public final boolean m997d() {
            return this.f30023f;
        }

        @Override // p460i.AbstractC7570b0
        /* renamed from: f */
        public C7572c0 mo522f() {
            return C7454i.this.m1018m();
        }

        /* renamed from: l */
        public final void m996l(AbstractC7588h abstractC7588h, long j) {
            boolean z;
            boolean z2;
            boolean z3;
            long j2;
            C7261l.m1863e(abstractC7588h, "source");
            C7454i c7454i = C7454i.this;
            if (C7340b.f29560h && Thread.holdsLock(c7454i)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Thread ");
                Thread currentThread = Thread.currentThread();
                C7261l.m1864d(currentThread, "Thread.currentThread()");
                sb.append(currentThread.getName());
                sb.append(" MUST NOT hold lock on ");
                sb.append(c7454i);
                throw new AssertionError(sb.toString());
            }
            while (j > 0) {
                synchronized (C7454i.this) {
                    z = this.f30023f;
                    z2 = true;
                    z3 = this.f30019b.m626X() + j > this.f30022e;
                    C7145r c7145r = C7145r.f29143a;
                }
                if (z3) {
                    abstractC7588h.skip(j);
                    C7454i.this.m1025f(EnumC7421b.FLOW_CONTROL_ERROR);
                    return;
                } else if (z) {
                    abstractC7588h.skip(j);
                    return;
                } else {
                    long mo320c = abstractC7588h.mo320c(this.f30018a, j);
                    if (mo320c == -1) {
                        throw new EOFException();
                    }
                    j -= mo320c;
                    synchronized (C7454i.this) {
                        if (this.f30021d) {
                            j2 = this.f30018a.m626X();
                            this.f30018a.m622b();
                        } else {
                            if (this.f30019b.m626X() != 0) {
                                z2 = false;
                            }
                            this.f30019b.mo533p(this.f30018a);
                            if (z2) {
                                C7454i c7454i2 = C7454i.this;
                                if (c7454i2 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                                }
                                c7454i2.notifyAll();
                            }
                            j2 = 0;
                        }
                    }
                    if (j2 > 0) {
                        m999D(j2);
                    }
                }
            }
        }
    }

    /* renamed from: h.i0.i.i$d */
    /* loaded from: classes2.dex */
    public final class C7458d extends C7575d {
        public C7458d() {
        }

        @Override // p460i.C7575d
        /* renamed from: t */
        protected IOException mo667t(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // p460i.C7575d
        /* renamed from: x */
        protected void mo663x() {
            C7454i.this.m1025f(EnumC7421b.CANCEL);
            C7454i.this.m1024g().m1112m0();
        }

        /* renamed from: y */
        public final void m995y() {
            if (!m668s()) {
                return;
            }
            throw mo667t(null);
        }
    }

    public C7454i(int i, C7429f c7429f, boolean z, boolean z2, C7550v c7550v) {
        C7261l.m1863e(c7429f, "connection");
        this.f30011n = i;
        this.f30012o = c7429f;
        this.f30002e = c7429f.m1129Y().m967c();
        ArrayDeque<C7550v> arrayDeque = new ArrayDeque<>();
        this.f30003f = arrayDeque;
        this.f30005h = new C7457c(c7429f.m1130X().m967c(), z2);
        this.f30006i = new C7456b(z);
        if (c7550v == null) {
            if (!m1011t()) {
                throw new IllegalStateException("remotely-initiated streams should have headers".toString());
            }
        } else if (!(!m1011t())) {
            throw new IllegalStateException("locally-initiated streams shouldn't have headers yet".toString());
        } else {
            arrayDeque.add(c7550v);
        }
    }

    /* renamed from: e */
    private final boolean m1026e(EnumC7421b enumC7421b, IOException iOException) {
        if (C7340b.f29560h && Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7261l.m1864d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        synchronized (this) {
            if (this.f30009l != null) {
                return false;
            }
            if (this.f30005h.m997d() && this.f30006i.m1002l()) {
                return false;
            }
            this.f30009l = enumC7421b;
            this.f30010m = iOException;
            notifyAll();
            C7145r c7145r = C7145r.f29143a;
            this.f30012o.m1113l0(this.f30011n);
            return true;
        }
    }

    /* renamed from: A */
    public final void m1035A(long j) {
        this.f29999b = j;
    }

    /* renamed from: B */
    public final void m1034B(long j) {
        this.f30001d = j;
    }

    /* renamed from: C */
    public final synchronized C7550v m1033C() {
        C7550v removeFirst;
        this.f30007j.m669r();
        while (this.f30003f.isEmpty() && this.f30009l == null) {
            m1032D();
        }
        this.f30007j.m995y();
        if (!(!this.f30003f.isEmpty())) {
            IOException iOException = this.f30010m;
            if (iOException != null) {
                throw iOException;
            }
            EnumC7421b enumC7421b = this.f30009l;
            C7261l.m1865c(enumC7421b);
            throw new C7468n(enumC7421b);
        }
        removeFirst = this.f30003f.removeFirst();
        C7261l.m1864d(removeFirst, "headersQueue.removeFirst()");
        return removeFirst;
    }

    /* renamed from: D */
    public final void m1032D() {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    /* renamed from: E */
    public final C7572c0 m1031E() {
        return this.f30008k;
    }

    /* renamed from: a */
    public final void m1030a(long j) {
        this.f30002e += j;
        if (j > 0) {
            notifyAll();
        }
    }

    /* renamed from: b */
    public final void m1029b() {
        boolean z;
        boolean m1010u;
        if (C7340b.f29560h && Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7261l.m1864d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        synchronized (this) {
            z = !this.f30005h.m997d() && this.f30005h.m998b() && (this.f30006i.m1002l() || this.f30006i.m1003d());
            m1010u = m1010u();
            C7145r c7145r = C7145r.f29143a;
        }
        if (z) {
            m1027d(EnumC7421b.CANCEL, null);
        } else if (m1010u) {
        } else {
            this.f30012o.m1113l0(this.f30011n);
        }
    }

    /* renamed from: c */
    public final void m1028c() {
        if (!this.f30006i.m1003d()) {
            if (this.f30006i.m1002l()) {
                throw new IOException("stream finished");
            }
            if (this.f30009l == null) {
                return;
            }
            IOException iOException = this.f30010m;
            if (iOException != null) {
                throw iOException;
            }
            EnumC7421b enumC7421b = this.f30009l;
            C7261l.m1865c(enumC7421b);
            throw new C7468n(enumC7421b);
        }
        throw new IOException("stream closed");
    }

    /* renamed from: d */
    public final void m1027d(EnumC7421b enumC7421b, IOException iOException) {
        C7261l.m1863e(enumC7421b, "rstStatusCode");
        if (!m1026e(enumC7421b, iOException)) {
            return;
        }
        this.f30012o.m1102w0(this.f30011n, enumC7421b);
    }

    /* renamed from: f */
    public final void m1025f(EnumC7421b enumC7421b) {
        C7261l.m1863e(enumC7421b, "errorCode");
        if (!m1026e(enumC7421b, null)) {
            return;
        }
        this.f30012o.m1101x0(this.f30011n, enumC7421b);
    }

    /* renamed from: g */
    public final C7429f m1024g() {
        return this.f30012o;
    }

    /* renamed from: h */
    public final synchronized EnumC7421b m1023h() {
        return this.f30009l;
    }

    /* renamed from: i */
    public final IOException m1022i() {
        return this.f30010m;
    }

    /* renamed from: j */
    public final int m1021j() {
        return this.f30011n;
    }

    /* renamed from: k */
    public final long m1020k() {
        return this.f30000c;
    }

    /* renamed from: l */
    public final long m1019l() {
        return this.f29999b;
    }

    /* renamed from: m */
    public final C7458d m1018m() {
        return this.f30007j;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0011 A[Catch: all -> 0x0023, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0005, B:10:0x0011, B:15:0x0017, B:16:0x0022), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0017 A[Catch: all -> 0x0023, TRY_ENTER, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0005, B:10:0x0011, B:15:0x0017, B:16:0x0022), top: B:2:0x0001 }] */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AbstractC7610z m1017n() {
        boolean z;
        synchronized (this) {
            if (!this.f30004g && !m1011t()) {
                z = false;
                if (z) {
                    throw new IllegalStateException("reply before requesting the sink".toString());
                }
                C7145r c7145r = C7145r.f29143a;
            }
            z = true;
            if (z) {
            }
        }
        return this.f30006i;
    }

    /* renamed from: o */
    public final C7456b m1016o() {
        return this.f30006i;
    }

    /* renamed from: p */
    public final C7457c m1015p() {
        return this.f30005h;
    }

    /* renamed from: q */
    public final long m1014q() {
        return this.f30002e;
    }

    /* renamed from: r */
    public final long m1013r() {
        return this.f30001d;
    }

    /* renamed from: s */
    public final C7458d m1012s() {
        return this.f30008k;
    }

    /* renamed from: t */
    public final boolean m1011t() {
        return this.f30012o.m1135S() == ((this.f30011n & 1) == 1);
    }

    /* renamed from: u */
    public final synchronized boolean m1010u() {
        if (this.f30009l != null) {
            return false;
        }
        if ((this.f30005h.m997d() || this.f30005h.m998b()) && (this.f30006i.m1002l() || this.f30006i.m1003d())) {
            if (this.f30004g) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: v */
    public final C7572c0 m1009v() {
        return this.f30007j;
    }

    /* renamed from: w */
    public final void m1008w(AbstractC7588h abstractC7588h, int i) {
        C7261l.m1863e(abstractC7588h, "source");
        if (!C7340b.f29560h || !Thread.holdsLock(this)) {
            this.f30005h.m996l(abstractC7588h, i);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread currentThread = Thread.currentThread();
        C7261l.m1864d(currentThread, "Thread.currentThread()");
        sb.append(currentThread.getName());
        sb.append(" MUST NOT hold lock on ");
        sb.append(this);
        throw new AssertionError(sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0054 A[Catch: all -> 0x006d, TryCatch #0 {, blocks: (B:10:0x003d, B:14:0x0045, B:16:0x0054, B:17:0x0059, B:24:0x004b), top: B:9:0x003d }] */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m1007x(C7550v c7550v, boolean z) {
        boolean m1010u;
        C7261l.m1863e(c7550v, IOptionConstant.headers);
        if (C7340b.f29560h && Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7261l.m1864d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        synchronized (this) {
            if (this.f30004g && z) {
                this.f30005h.m1000C(c7550v);
                if (z) {
                    this.f30005h.m1001B(true);
                }
                m1010u = m1010u();
                notifyAll();
                C7145r c7145r = C7145r.f29143a;
            }
            this.f30004g = true;
            this.f30003f.add(c7550v);
            if (z) {
            }
            m1010u = m1010u();
            notifyAll();
            C7145r c7145r2 = C7145r.f29143a;
        }
        if (m1010u) {
            return;
        }
        this.f30012o.m1113l0(this.f30011n);
    }

    /* renamed from: y */
    public final synchronized void m1006y(EnumC7421b enumC7421b) {
        C7261l.m1863e(enumC7421b, "errorCode");
        if (this.f30009l == null) {
            this.f30009l = enumC7421b;
            notifyAll();
        }
    }

    /* renamed from: z */
    public final void m1005z(long j) {
        this.f30000c = j;
    }
}
