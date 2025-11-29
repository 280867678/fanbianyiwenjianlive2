package p451h.p452k0.p459i;

import com.arialyy.aria.core.inf.IOptionConstant;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import p426f.C7487r;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p451h.C7914v;
import p451h.p452k0.C7687b;
import p466i.AbstractC7932a0;
import p466i.AbstractC7936c0;
import p466i.AbstractC7954h;
import p466i.C7937d;
import p466i.C7942d0;
import p466i.C7949f;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: h.k0.i.i */
/* loaded from: classes2.dex */
public final class C7802i {

    /* renamed from: a */
    public static final C7803a f30761a = new C7803a(null);

    /* renamed from: b */
    private long f30762b;

    /* renamed from: c */
    private long f30763c;

    /* renamed from: d */
    private long f30764d;

    /* renamed from: e */
    private long f30765e;

    /* renamed from: f */
    private final ArrayDeque<C7914v> f30766f;

    /* renamed from: g */
    private boolean f30767g;

    /* renamed from: h */
    private final C7805c f30768h;

    /* renamed from: i */
    private final C7804b f30769i;

    /* renamed from: j */
    private final C7806d f30770j = new C7806d();

    /* renamed from: k */
    private final C7806d f30771k = new C7806d();

    /* renamed from: l */
    private EnumC7769b f30772l;

    /* renamed from: m */
    private IOException f30773m;

    /* renamed from: n */
    private final int f30774n;

    /* renamed from: o */
    private final C7777f f30775o;

    /* renamed from: h.k0.i.i$a */
    /* loaded from: classes2.dex */
    public static final class C7803a {
        private C7803a() {
        }

        public /* synthetic */ C7803a(C7598g c7598g) {
            this();
        }
    }

    /* renamed from: h.k0.i.i$b */
    /* loaded from: classes2.dex */
    public final class C7804b implements AbstractC7932a0 {

        /* renamed from: a */
        private final C7949f f30776a = new C7949f();

        /* renamed from: b */
        private C7914v f30777b;

        /* renamed from: c */
        private boolean f30778c;

        /* renamed from: d */
        private boolean f30779d;

        public C7804b(boolean z) {
            this.f30779d = z;
        }

        /* renamed from: b */
        private final void m1104b(boolean z) {
            long min;
            boolean z2;
            synchronized (C7802i.this) {
                C7802i.this.m1112s().m715r();
                while (C7802i.this.m1113r() >= C7802i.this.m1114q() && !this.f30779d && !this.f30778c && C7802i.this.m1123h() == null) {
                    C7802i.this.m1132D();
                }
                C7802i.this.m1112s().m1095y();
                C7802i.this.m1128c();
                min = Math.min(C7802i.this.m1114q() - C7802i.this.m1113r(), this.f30776a.m666d0());
                C7802i c7802i = C7802i.this;
                c7802i.m1134B(c7802i.m1113r() + min);
                z2 = z && min == this.f30776a.m666d0() && C7802i.this.m1123h() == null;
                C7487r c7487r = C7487r.f29901a;
            }
            C7802i.this.m1112s().m715r();
            try {
                C7802i.this.m1124g().m1203v0(C7802i.this.m1121j(), z2, this.f30776a, min);
            } finally {
                C7802i.this.m1112s().m1095y();
            }
        }

        @Override // p466i.AbstractC7932a0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            C7802i c7802i = C7802i.this;
            if (C7687b.f30320h && Thread.holdsLock(c7802i)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Thread ");
                Thread currentThread = Thread.currentThread();
                C7603l.m1981d(currentThread, "Thread.currentThread()");
                sb.append(currentThread.getName());
                sb.append(" MUST NOT hold lock on ");
                sb.append(c7802i);
                throw new AssertionError(sb.toString());
            }
            synchronized (C7802i.this) {
                if (this.f30778c) {
                    return;
                }
                boolean z = C7802i.this.m1123h() == null;
                C7487r c7487r = C7487r.f29901a;
                if (!C7802i.this.m1116o().f30779d) {
                    boolean z2 = this.f30776a.m666d0() > 0;
                    if (this.f30777b != null) {
                        while (this.f30776a.m666d0() > 0) {
                            m1104b(false);
                        }
                        C7777f m1124g = C7802i.this.m1124g();
                        int m1121j = C7802i.this.m1121j();
                        C7914v c7914v = this.f30777b;
                        C7603l.m1982c(c7914v);
                        m1124g.m1202w0(m1121j, z, C7687b.m1631K(c7914v));
                    } else if (z2) {
                        while (this.f30776a.m666d0() > 0) {
                            m1104b(true);
                        }
                    } else if (z) {
                        C7802i.this.m1124g().m1203v0(C7802i.this.m1121j(), true, null, 0L);
                    }
                }
                synchronized (C7802i.this) {
                    this.f30778c = true;
                    C7487r c7487r2 = C7487r.f29901a;
                }
                C7802i.this.m1124g().flush();
                C7802i.this.m1129b();
            }
        }

        /* renamed from: d */
        public final boolean m1103d() {
            return this.f30778c;
        }

        @Override // p466i.AbstractC7932a0
        /* renamed from: f */
        public C7942d0 mo570f() {
            return C7802i.this.m1112s();
        }

        @Override // p466i.AbstractC7932a0, java.io.Flushable
        public void flush() {
            C7802i c7802i = C7802i.this;
            if (!C7687b.f30320h || !Thread.holdsLock(c7802i)) {
                synchronized (C7802i.this) {
                    C7802i.this.m1128c();
                    C7487r c7487r = C7487r.f29901a;
                }
                while (this.f30776a.m666d0() > 0) {
                    m1104b(false);
                    C7802i.this.m1124g().flush();
                }
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7603l.m1981d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(c7802i);
            throw new AssertionError(sb.toString());
        }

        /* renamed from: n */
        public final boolean m1102n() {
            return this.f30779d;
        }

        @Override // p466i.AbstractC7932a0
        /* renamed from: q */
        public void mo566q(C7949f c7949f, long j) {
            C7603l.m1980e(c7949f, "source");
            C7802i c7802i = C7802i.this;
            if (!C7687b.f30320h || !Thread.holdsLock(c7802i)) {
                this.f30776a.mo566q(c7949f, j);
                while (this.f30776a.m666d0() >= IjkMediaMeta.AV_CH_TOP_FRONT_RIGHT) {
                    m1104b(false);
                }
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7603l.m1981d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(c7802i);
            throw new AssertionError(sb.toString());
        }
    }

    /* renamed from: h.k0.i.i$c */
    /* loaded from: classes2.dex */
    public final class C7805c implements AbstractC7936c0 {

        /* renamed from: a */
        private final C7949f f30781a = new C7949f();

        /* renamed from: b */
        private final C7949f f30782b = new C7949f();

        /* renamed from: c */
        private C7914v f30783c;

        /* renamed from: d */
        private boolean f30784d;

        /* renamed from: e */
        private final long f30785e;

        /* renamed from: f */
        private boolean f30786f;

        public C7805c(long j, boolean z) {
            this.f30785e = j;
            this.f30786f = z;
        }

        /* renamed from: F */
        private final void m1099F(long j) {
            C7802i c7802i = C7802i.this;
            if (!C7687b.f30320h || !Thread.holdsLock(c7802i)) {
                C7802i.this.m1124g().m1204u0(j);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7603l.m1981d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(c7802i);
            throw new AssertionError(sb.toString());
        }

        /* renamed from: D */
        public final void m1101D(boolean z) {
            this.f30786f = z;
        }

        /* renamed from: E */
        public final void m1100E(C7914v c7914v) {
            this.f30783c = c7914v;
        }

        /* renamed from: b */
        public final boolean m1098b() {
            return this.f30784d;
        }

        @Override // p466i.AbstractC7936c0
        /* renamed from: c */
        public long mo352c(C7949f c7949f, long j) {
            IOException iOException;
            long j2;
            boolean z;
            C7603l.m1980e(c7949f, "sink");
            if (!(j >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
            }
            do {
                iOException = null;
                synchronized (C7802i.this) {
                    C7802i.this.m1118m().m715r();
                    if (C7802i.this.m1123h() != null && (iOException = C7802i.this.m1122i()) == null) {
                        EnumC7769b m1123h = C7802i.this.m1123h();
                        C7603l.m1982c(m1123h);
                        iOException = new C7816n(m1123h);
                    }
                    if (this.f30784d) {
                        throw new IOException("stream closed");
                    }
                    if (this.f30782b.m666d0() > 0) {
                        C7949f c7949f2 = this.f30782b;
                        j2 = c7949f2.mo352c(c7949f, Math.min(j, c7949f2.m666d0()));
                        C7802i c7802i = C7802i.this;
                        c7802i.m1135A(c7802i.m1119l() + j2);
                        long m1119l = C7802i.this.m1119l() - C7802i.this.m1120k();
                        if (iOException == null && m1119l >= C7802i.this.m1124g().m1228Z().m1067c() / 2) {
                            C7802i.this.m1124g().m1251A0(C7802i.this.m1121j(), m1119l);
                            C7802i c7802i2 = C7802i.this;
                            c7802i2.m1105z(c7802i2.m1119l());
                        }
                    } else if (this.f30786f || iOException != null) {
                        j2 = -1;
                    } else {
                        C7802i.this.m1132D();
                        j2 = -1;
                        z = true;
                        C7802i.this.m1118m().m1095y();
                        C7487r c7487r = C7487r.f29901a;
                    }
                    z = false;
                    C7802i.this.m1118m().m1095y();
                    C7487r c7487r2 = C7487r.f29901a;
                }
            } while (z);
            if (j2 != -1) {
                m1099F(j2);
                return j2;
            } else if (iOException == null) {
                return -1L;
            } else {
                C7603l.m1982c(iOException);
                throw iOException;
            }
        }

        @Override // p466i.AbstractC7936c0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            long m666d0;
            synchronized (C7802i.this) {
                this.f30784d = true;
                m666d0 = this.f30782b.m666d0();
                this.f30782b.m670b();
                C7802i c7802i = C7802i.this;
                if (c7802i == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                }
                c7802i.notifyAll();
                C7487r c7487r = C7487r.f29901a;
            }
            if (m666d0 > 0) {
                m1099F(m666d0);
            }
            C7802i.this.m1129b();
        }

        /* renamed from: d */
        public final boolean m1097d() {
            return this.f30786f;
        }

        @Override // p466i.AbstractC7936c0
        /* renamed from: f */
        public C7942d0 mo552f() {
            return C7802i.this.m1118m();
        }

        /* renamed from: n */
        public final void m1096n(AbstractC7954h abstractC7954h, long j) {
            boolean z;
            boolean z2;
            boolean z3;
            long j2;
            C7603l.m1980e(abstractC7954h, "source");
            C7802i c7802i = C7802i.this;
            if (C7687b.f30320h && Thread.holdsLock(c7802i)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Thread ");
                Thread currentThread = Thread.currentThread();
                C7603l.m1981d(currentThread, "Thread.currentThread()");
                sb.append(currentThread.getName());
                sb.append(" MUST NOT hold lock on ");
                sb.append(c7802i);
                throw new AssertionError(sb.toString());
            }
            while (j > 0) {
                synchronized (C7802i.this) {
                    z = this.f30786f;
                    z2 = true;
                    z3 = this.f30782b.m666d0() + j > this.f30785e;
                    C7487r c7487r = C7487r.f29901a;
                }
                if (z3) {
                    abstractC7954h.skip(j);
                    C7802i.this.m1125f(EnumC7769b.FLOW_CONTROL_ERROR);
                    return;
                } else if (z) {
                    abstractC7954h.skip(j);
                    return;
                } else {
                    long mo352c = abstractC7954h.mo352c(this.f30781a, j);
                    if (mo352c == -1) {
                        throw new EOFException();
                    }
                    j -= mo352c;
                    synchronized (C7802i.this) {
                        if (this.f30784d) {
                            j2 = this.f30781a.m666d0();
                            this.f30781a.m670b();
                        } else {
                            if (this.f30782b.m666d0() != 0) {
                                z2 = false;
                            }
                            this.f30782b.mo565r(this.f30781a);
                            if (z2) {
                                C7802i c7802i2 = C7802i.this;
                                if (c7802i2 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                                }
                                c7802i2.notifyAll();
                            }
                            j2 = 0;
                        }
                    }
                    if (j2 > 0) {
                        m1099F(j2);
                    }
                }
            }
        }
    }

    /* renamed from: h.k0.i.i$d */
    /* loaded from: classes2.dex */
    public final class C7806d extends C7937d {
        public C7806d() {
        }

        @Override // p466i.C7937d
        /* renamed from: t */
        protected IOException mo713t(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // p466i.C7937d
        /* renamed from: x */
        protected void mo709x() {
            C7802i.this.m1125f(EnumC7769b.CANCEL);
            C7802i.this.m1124g().m1210o0();
        }

        /* renamed from: y */
        public final void m1095y() {
            if (!m714s()) {
                return;
            }
            throw mo713t(null);
        }
    }

    public C7802i(int i, C7777f c7777f, boolean z, boolean z2, C7914v c7914v) {
        C7603l.m1980e(c7777f, "connection");
        this.f30774n = i;
        this.f30775o = c7777f;
        this.f30765e = c7777f.m1227a0().m1067c();
        ArrayDeque<C7914v> arrayDeque = new ArrayDeque<>();
        this.f30766f = arrayDeque;
        this.f30768h = new C7805c(c7777f.m1228Z().m1067c(), z2);
        this.f30769i = new C7804b(z);
        if (c7914v == null) {
            if (!m1111t()) {
                throw new IllegalStateException("remotely-initiated streams should have headers".toString());
            }
        } else if (!(!m1111t())) {
            throw new IllegalStateException("locally-initiated streams shouldn't have headers yet".toString());
        } else {
            arrayDeque.add(c7914v);
        }
    }

    /* renamed from: e */
    private final boolean m1126e(EnumC7769b enumC7769b, IOException iOException) {
        if (C7687b.f30320h && Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7603l.m1981d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        synchronized (this) {
            if (this.f30772l != null) {
                return false;
            }
            if (this.f30768h.m1097d() && this.f30769i.m1102n()) {
                return false;
            }
            this.f30772l = enumC7769b;
            this.f30773m = iOException;
            notifyAll();
            C7487r c7487r = C7487r.f29901a;
            this.f30775o.m1211n0(this.f30774n);
            return true;
        }
    }

    /* renamed from: A */
    public final void m1135A(long j) {
        this.f30762b = j;
    }

    /* renamed from: B */
    public final void m1134B(long j) {
        this.f30764d = j;
    }

    /* renamed from: C */
    public final synchronized C7914v m1133C() {
        C7914v removeFirst;
        this.f30770j.m715r();
        while (this.f30766f.isEmpty() && this.f30772l == null) {
            m1132D();
        }
        this.f30770j.m1095y();
        if (!(!this.f30766f.isEmpty())) {
            IOException iOException = this.f30773m;
            if (iOException != null) {
                throw iOException;
            }
            EnumC7769b enumC7769b = this.f30772l;
            C7603l.m1982c(enumC7769b);
            throw new C7816n(enumC7769b);
        }
        removeFirst = this.f30766f.removeFirst();
        C7603l.m1981d(removeFirst, "headersQueue.removeFirst()");
        return removeFirst;
    }

    /* renamed from: D */
    public final void m1132D() {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    /* renamed from: E */
    public final C7942d0 m1131E() {
        return this.f30771k;
    }

    /* renamed from: a */
    public final void m1130a(long j) {
        this.f30765e += j;
        if (j > 0) {
            notifyAll();
        }
    }

    /* renamed from: b */
    public final void m1129b() {
        boolean z;
        boolean m1110u;
        if (C7687b.f30320h && Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7603l.m1981d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        synchronized (this) {
            z = !this.f30768h.m1097d() && this.f30768h.m1098b() && (this.f30769i.m1102n() || this.f30769i.m1103d());
            m1110u = m1110u();
            C7487r c7487r = C7487r.f29901a;
        }
        if (z) {
            m1127d(EnumC7769b.CANCEL, null);
        } else if (m1110u) {
        } else {
            this.f30775o.m1211n0(this.f30774n);
        }
    }

    /* renamed from: c */
    public final void m1128c() {
        if (!this.f30769i.m1103d()) {
            if (this.f30769i.m1102n()) {
                throw new IOException("stream finished");
            }
            if (this.f30772l == null) {
                return;
            }
            IOException iOException = this.f30773m;
            if (iOException != null) {
                throw iOException;
            }
            EnumC7769b enumC7769b = this.f30772l;
            C7603l.m1982c(enumC7769b);
            throw new C7816n(enumC7769b);
        }
        throw new IOException("stream closed");
    }

    /* renamed from: d */
    public final void m1127d(EnumC7769b enumC7769b, IOException iOException) {
        C7603l.m1980e(enumC7769b, "rstStatusCode");
        if (!m1126e(enumC7769b, iOException)) {
            return;
        }
        this.f30775o.m1200y0(this.f30774n, enumC7769b);
    }

    /* renamed from: f */
    public final void m1125f(EnumC7769b enumC7769b) {
        C7603l.m1980e(enumC7769b, "errorCode");
        if (!m1126e(enumC7769b, null)) {
            return;
        }
        this.f30775o.m1199z0(this.f30774n, enumC7769b);
    }

    /* renamed from: g */
    public final C7777f m1124g() {
        return this.f30775o;
    }

    /* renamed from: h */
    public final synchronized EnumC7769b m1123h() {
        return this.f30772l;
    }

    /* renamed from: i */
    public final IOException m1122i() {
        return this.f30773m;
    }

    /* renamed from: j */
    public final int m1121j() {
        return this.f30774n;
    }

    /* renamed from: k */
    public final long m1120k() {
        return this.f30763c;
    }

    /* renamed from: l */
    public final long m1119l() {
        return this.f30762b;
    }

    /* renamed from: m */
    public final C7806d m1118m() {
        return this.f30770j;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0011 A[Catch: all -> 0x0023, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0005, B:10:0x0011, B:15:0x0017, B:16:0x0022), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0017 A[Catch: all -> 0x0023, TRY_ENTER, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0005, B:10:0x0011, B:15:0x0017, B:16:0x0022), top: B:2:0x0001 }] */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AbstractC7932a0 m1117n() {
        boolean z;
        synchronized (this) {
            if (!this.f30767g && !m1111t()) {
                z = false;
                if (z) {
                    throw new IllegalStateException("reply before requesting the sink".toString());
                }
                C7487r c7487r = C7487r.f29901a;
            }
            z = true;
            if (z) {
            }
        }
        return this.f30769i;
    }

    /* renamed from: o */
    public final C7804b m1116o() {
        return this.f30769i;
    }

    /* renamed from: p */
    public final C7805c m1115p() {
        return this.f30768h;
    }

    /* renamed from: q */
    public final long m1114q() {
        return this.f30765e;
    }

    /* renamed from: r */
    public final long m1113r() {
        return this.f30764d;
    }

    /* renamed from: s */
    public final C7806d m1112s() {
        return this.f30771k;
    }

    /* renamed from: t */
    public final boolean m1111t() {
        return this.f30775o.m1233U() == ((this.f30774n & 1) == 1);
    }

    /* renamed from: u */
    public final synchronized boolean m1110u() {
        if (this.f30772l != null) {
            return false;
        }
        if ((this.f30768h.m1097d() || this.f30768h.m1098b()) && (this.f30769i.m1102n() || this.f30769i.m1103d())) {
            if (this.f30767g) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: v */
    public final C7942d0 m1109v() {
        return this.f30770j;
    }

    /* renamed from: w */
    public final void m1108w(AbstractC7954h abstractC7954h, int i) {
        C7603l.m1980e(abstractC7954h, "source");
        if (!C7687b.f30320h || !Thread.holdsLock(this)) {
            this.f30768h.m1096n(abstractC7954h, i);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread currentThread = Thread.currentThread();
        C7603l.m1981d(currentThread, "Thread.currentThread()");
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
    public final void m1107x(C7914v c7914v, boolean z) {
        boolean m1110u;
        C7603l.m1980e(c7914v, IOptionConstant.headers);
        if (C7687b.f30320h && Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7603l.m1981d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        synchronized (this) {
            if (this.f30767g && z) {
                this.f30768h.m1100E(c7914v);
                if (z) {
                    this.f30768h.m1101D(true);
                }
                m1110u = m1110u();
                notifyAll();
                C7487r c7487r = C7487r.f29901a;
            }
            this.f30767g = true;
            this.f30766f.add(c7914v);
            if (z) {
            }
            m1110u = m1110u();
            notifyAll();
            C7487r c7487r2 = C7487r.f29901a;
        }
        if (m1110u) {
            return;
        }
        this.f30775o.m1211n0(this.f30774n);
    }

    /* renamed from: y */
    public final synchronized void m1106y(EnumC7769b enumC7769b) {
        C7603l.m1980e(enumC7769b, "errorCode");
        if (this.f30772l == null) {
            this.f30772l = enumC7769b;
            notifyAll();
        }
    }

    /* renamed from: z */
    public final void m1105z(long j) {
        this.f30763c = j;
    }
}
