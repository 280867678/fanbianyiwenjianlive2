package p448h.p449i0.p456i;

import com.arialyy.aria.core.inf.IOptionConstant;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import p423f.C7118r;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p448h.C7523v;
import p448h.p449i0.C7313b;
import p462i.AbstractC7543b0;
import p462i.AbstractC7561h;
import p462i.AbstractC7583z;
import p462i.C7545c0;
import p462i.C7548d;
import p462i.C7557f;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: h.i0.i.i */
/* loaded from: classes2.dex */
public final class C7427i {

    /* renamed from: a */
    public static final C7428a f27149a = new C7428a(null);

    /* renamed from: b */
    private long f27150b;

    /* renamed from: c */
    private long f27151c;

    /* renamed from: d */
    private long f27152d;

    /* renamed from: e */
    private long f27153e;

    /* renamed from: f */
    private final ArrayDeque<C7523v> f27154f;

    /* renamed from: g */
    private boolean f27155g;

    /* renamed from: h */
    private final C7430c f27156h;

    /* renamed from: i */
    private final C7429b f27157i;

    /* renamed from: j */
    private final C7431d f27158j = new C7431d();

    /* renamed from: k */
    private final C7431d f27159k = new C7431d();

    /* renamed from: l */
    private EnumC7394b f27160l;

    /* renamed from: m */
    private IOException f27161m;

    /* renamed from: n */
    private final int f27162n;

    /* renamed from: o */
    private final C7402f f27163o;

    /* renamed from: h.i0.i.i$a */
    /* loaded from: classes2.dex */
    public static final class C7428a {
        private C7428a() {
        }

        public /* synthetic */ C7428a(C7229g c7229g) {
            this();
        }
    }

    /* renamed from: h.i0.i.i$b */
    /* loaded from: classes2.dex */
    public final class C7429b implements AbstractC7583z {

        /* renamed from: a */
        private final C7557f f27164a = new C7557f();

        /* renamed from: b */
        private C7523v f27165b;

        /* renamed from: c */
        private boolean f27166c;

        /* renamed from: d */
        private boolean f27167d;

        public C7429b(boolean z) {
            this.f27167d = z;
        }

        /* renamed from: b */
        private final void m31583b(boolean z) {
            long min;
            boolean z2;
            synchronized (C7427i.this) {
                C7427i.this.mo25668s().mo25959r();
                while (C7427i.this.mo25667r() >= C7427i.this.mo25666q() && !this.f27167d && !this.f27166c && C7427i.this.mo25657h() == null) {
                    C7427i.this.mo25649D();
                }
                C7427i.this.mo25668s().mo25684y();
                C7427i.this.mo25653c();
                min = Math.min(C7427i.this.mo25666q() - C7427i.this.mo25667r(), this.f27164a.mo25987X());
                C7427i c7427i = C7427i.this;
                c7427i.mo25647B(c7427i.mo25667r() + min);
                z2 = z && min == this.f27164a.mo25987X() && C7427i.this.mo25657h() == null;
                C7118r c7118r = C7118r.f26294a;
            }
            C7427i.this.mo25668s().mo25959r();
            try {
                C7427i.this.mo25656g().mo25601t0(C7427i.this.mo25659j(), z2, this.f27164a, min);
            } finally {
                C7427i.this.mo25668s().mo25684y();
            }
        }

        @Override // p462i.AbstractC7583z, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            C7427i c7427i = C7427i.this;
            if (C7313b.f26711h && Thread.holdsLock(c7427i)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Thread ");
                Thread currentThread = Thread.currentThread();
                C7234l.m30616d(currentThread, "Thread.currentThread()");
                sb.append(currentThread.getName());
                sb.append(" MUST NOT hold lock on ");
                sb.append(c7427i);
                throw new AssertionError(sb.toString());
            }
            synchronized (C7427i.this) {
                if (this.f27166c) {
                    return;
                }
                boolean z = C7427i.this.mo25657h() == null;
                C7118r c7118r = C7118r.f26294a;
                if (!C7427i.this.mo25664o().f27167d) {
                    boolean z2 = this.f27164a.mo25987X() > 0;
                    if (this.f27165b != null) {
                        while (this.f27164a.mo25987X() > 0) {
                            m31583b(false);
                        }
                        C7402f mo25656g = C7427i.this.mo25656g();
                        int mo25659j = C7427i.this.mo25659j();
                        C7523v c7523v = this.f27165b;
                        C7234l.m30615c(c7523v);
                        mo25656g.mo25602u0(mo25659j, z, C7313b.m30987K(c7523v));
                    } else if (z2) {
                        while (this.f27164a.mo25987X() > 0) {
                            m31583b(true);
                        }
                    } else if (z) {
                        C7427i.this.mo25656g().mo25601t0(C7427i.this.mo25659j(), true, null, 0L);
                    }
                }
                synchronized (C7427i.this) {
                    this.f27166c = true;
                    C7118r c7118r2 = C7118r.f26294a;
                }
                C7427i.this.mo25656g().flush();
                C7427i.this.mo25652b();
            }
        }

        /* renamed from: d */
        public final boolean mo25676d() {
            return this.f27166c;
        }

        @Override // p462i.AbstractC7583z
        /* renamed from: f */
        public C7545c0 mo25551f() {
            return C7427i.this.mo25668s();
        }

        @Override // p462i.AbstractC7583z, java.io.Flushable
        public void flush() {
            C7427i c7427i = C7427i.this;
            if (!C7313b.f26711h || !Thread.holdsLock(c7427i)) {
                synchronized (C7427i.this) {
                    C7427i.this.mo25653c();
                    C7118r c7118r = C7118r.f26294a;
                }
                while (this.f27164a.mo25987X() > 0) {
                    m31583b(false);
                    C7427i.this.mo25656g().flush();
                }
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7234l.m30616d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(c7427i);
            throw new AssertionError(sb.toString());
        }

        /* renamed from: l */
        public final boolean mo25677l() {
            return this.f27167d;
        }

        @Override // p462i.AbstractC7583z
        /* renamed from: o */
        public void mo25384o(C7557f c7557f, long j) {
            C7234l.m30617e(c7557f, "source");
            C7427i c7427i = C7427i.this;
            if (!C7313b.f26711h || !Thread.holdsLock(c7427i)) {
                this.f27164a.mo25384o(c7557f, j);
                while (this.f27164a.mo25987X() >= IjkMediaMeta.AV_CH_TOP_FRONT_RIGHT) {
                    m31583b(false);
                }
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7234l.m30616d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(c7427i);
            throw new AssertionError(sb.toString());
        }
    }

    /* renamed from: h.i0.i.i$c */
    /* loaded from: classes2.dex */
    public final class C7430c implements AbstractC7543b0 {

        /* renamed from: a */
        private final C7557f f27169a = new C7557f();

        /* renamed from: b */
        private final C7557f f27170b = new C7557f();

        /* renamed from: c */
        private C7523v f27171c;

        /* renamed from: d */
        private boolean f27172d;

        /* renamed from: e */
        private final long f27173e;

        /* renamed from: f */
        private boolean f27174f;

        public C7430c(long j, boolean z) {
            this.f27173e = j;
            this.f27174f = z;
        }

        /* renamed from: D */
        private final void m31588D(long j) {
            C7427i c7427i = C7427i.this;
            if (!C7313b.f26711h || !Thread.holdsLock(c7427i)) {
                C7427i.this.mo25656g().mo25600s0(j);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7234l.m30616d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(c7427i);
            throw new AssertionError(sb.toString());
        }

        /* renamed from: B */
        public final void mo25678B(boolean z) {
            this.f27174f = z;
        }

        /* renamed from: C */
        public final void mo25679C(C7523v c7523v) {
            this.f27171c = c7523v;
        }

        /* renamed from: b */
        public final boolean mo25680b() {
            return this.f27172d;
        }

        @Override // p462i.AbstractC7543b0
        /* renamed from: c */
        public long mo25333c(C7557f c7557f, long j) {
            IOException iOException;
            long j2;
            boolean z;
            C7234l.m30617e(c7557f, "sink");
            if (!(j >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
            }
            do {
                iOException = null;
                synchronized (C7427i.this) {
                    C7427i.this.mo25662m().mo25959r();
                    if (C7427i.this.mo25657h() != null && (iOException = C7427i.this.mo25658i()) == null) {
                        EnumC7394b mo25657h = C7427i.this.mo25657h();
                        C7234l.m30615c(mo25657h);
                        iOException = new C7441n(mo25657h);
                    }
                    if (this.f27172d) {
                        throw new IOException("stream closed");
                    }
                    if (this.f27170b.mo25987X() > 0) {
                        C7557f c7557f2 = this.f27170b;
                        j2 = c7557f2.mo25333c(c7557f, Math.min(j, c7557f2.mo25987X()));
                        C7427i c7427i = C7427i.this;
                        c7427i.mo25646A(c7427i.mo25661l() + j2);
                        long mo25661l = C7427i.this.mo25661l() - C7427i.this.mo25660k();
                        if (iOException == null && mo25661l >= C7427i.this.mo25656g().mo25579X().mo25712c() / 2) {
                            C7427i.this.mo25656g().mo25606y0(C7427i.this.mo25659j(), mo25661l);
                            C7427i c7427i2 = C7427i.this;
                            c7427i2.mo25675z(c7427i2.mo25661l());
                        }
                    } else if (this.f27174f || iOException != null) {
                        j2 = -1;
                    } else {
                        C7427i.this.mo25649D();
                        j2 = -1;
                        z = true;
                        C7427i.this.mo25662m().mo25684y();
                        C7118r c7118r = C7118r.f26294a;
                    }
                    z = false;
                    C7427i.this.mo25662m().mo25684y();
                    C7118r c7118r2 = C7118r.f26294a;
                }
            } while (z);
            if (j2 != -1) {
                m31588D(j2);
                return j2;
            } else if (iOException == null) {
                return -1L;
            } else {
                C7234l.m30615c(iOException);
                throw iOException;
            }
        }

        @Override // p462i.AbstractC7543b0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            long mo25987X;
            synchronized (C7427i.this) {
                this.f27172d = true;
                mo25987X = this.f27170b.mo25987X();
                this.f27170b.mo25992b();
                C7427i c7427i = C7427i.this;
                if (c7427i == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                }
                c7427i.notifyAll();
                C7118r c7118r = C7118r.f26294a;
            }
            if (mo25987X > 0) {
                m31588D(mo25987X);
            }
            C7427i.this.mo25652b();
        }

        /* renamed from: d */
        public final boolean mo25681d() {
            return this.f27174f;
        }

        @Override // p462i.AbstractC7543b0
        /* renamed from: f */
        public C7545c0 mo25334f() {
            return C7427i.this.mo25662m();
        }

        /* renamed from: l */
        public final void mo25682l(AbstractC7561h abstractC7561h, long j) {
            boolean z;
            boolean z2;
            boolean z3;
            long j2;
            C7234l.m30617e(abstractC7561h, "source");
            C7427i c7427i = C7427i.this;
            if (C7313b.f26711h && Thread.holdsLock(c7427i)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Thread ");
                Thread currentThread = Thread.currentThread();
                C7234l.m30616d(currentThread, "Thread.currentThread()");
                sb.append(currentThread.getName());
                sb.append(" MUST NOT hold lock on ");
                sb.append(c7427i);
                throw new AssertionError(sb.toString());
            }
            while (j > 0) {
                synchronized (C7427i.this) {
                    z = this.f27174f;
                    z2 = true;
                    z3 = this.f27170b.mo25987X() + j > this.f27173e;
                    C7118r c7118r = C7118r.f26294a;
                }
                if (z3) {
                    abstractC7561h.skip(j);
                    C7427i.this.mo25655f(EnumC7394b.FLOW_CONTROL_ERROR);
                    return;
                } else if (z) {
                    abstractC7561h.skip(j);
                    return;
                } else {
                    long mo25333c = abstractC7561h.mo25333c(this.f27169a, j);
                    if (mo25333c == -1) {
                        throw new EOFException();
                    }
                    j -= mo25333c;
                    synchronized (C7427i.this) {
                        if (this.f27172d) {
                            j2 = this.f27169a.mo25987X();
                            this.f27169a.mo25992b();
                        } else {
                            if (this.f27170b.mo25987X() != 0) {
                                z2 = false;
                            }
                            this.f27170b.mo26019p(this.f27169a);
                            if (z2) {
                                C7427i c7427i2 = C7427i.this;
                                if (c7427i2 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                                }
                                c7427i2.notifyAll();
                            }
                            j2 = 0;
                        }
                    }
                    if (j2 > 0) {
                        m31588D(j2);
                    }
                }
            }
        }
    }

    /* renamed from: h.i0.i.i$d */
    /* loaded from: classes2.dex */
    public final class C7431d extends C7548d {
        public C7431d() {
        }

        @Override // p462i.C7548d
        /* renamed from: t */
        protected IOException mo25683t(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // p462i.C7548d
        /* renamed from: x */
        protected void mo25471x() {
            C7427i.this.mo25655f(EnumC7394b.CANCEL);
            C7427i.this.mo25656g().mo25595m0();
        }

        /* renamed from: y */
        public final void mo25684y() {
            if (!mo25960s()) {
                return;
            }
            throw mo25683t(null);
        }
    }

    public C7427i(int i, C7402f c7402f, boolean z, boolean z2, C7523v c7523v) {
        C7234l.m30617e(c7402f, "connection");
        this.f27162n = i;
        this.f27163o = c7402f;
        this.f27153e = c7402f.mo25580Y().mo25712c();
        ArrayDeque<C7523v> arrayDeque = new ArrayDeque<>();
        this.f27154f = arrayDeque;
        this.f27156h = new C7430c(c7402f.mo25579X().mo25712c(), z2);
        this.f27157i = new C7429b(z);
        if (c7523v == null) {
            if (!mo25669t()) {
                throw new IllegalStateException("remotely-initiated streams should have headers".toString());
            }
        } else if (!(!mo25669t())) {
            throw new IllegalStateException("locally-initiated streams shouldn't have headers yet".toString());
        } else {
            arrayDeque.add(c7523v);
        }
    }

    /* renamed from: e */
    private final boolean m31552e(EnumC7394b enumC7394b, IOException iOException) {
        if (C7313b.f26711h && Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7234l.m30616d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        synchronized (this) {
            if (this.f27160l != null) {
                return false;
            }
            if (this.f27156h.mo25681d() && this.f27157i.mo25677l()) {
                return false;
            }
            this.f27160l = enumC7394b;
            this.f27161m = iOException;
            notifyAll();
            C7118r c7118r = C7118r.f26294a;
            this.f27163o.mo25594l0(this.f27162n);
            return true;
        }
    }

    /* renamed from: A */
    public final void mo25646A(long j) {
        this.f27150b = j;
    }

    /* renamed from: B */
    public final void mo25647B(long j) {
        this.f27152d = j;
    }

    /* renamed from: C */
    public final synchronized C7523v mo25648C() {
        C7523v removeFirst;
        this.f27158j.mo25959r();
        while (this.f27154f.isEmpty() && this.f27160l == null) {
            mo25649D();
        }
        this.f27158j.mo25684y();
        if (!(!this.f27154f.isEmpty())) {
            IOException iOException = this.f27161m;
            if (iOException != null) {
                throw iOException;
            }
            EnumC7394b enumC7394b = this.f27160l;
            C7234l.m30615c(enumC7394b);
            throw new C7441n(enumC7394b);
        }
        removeFirst = this.f27154f.removeFirst();
        C7234l.m30616d(removeFirst, "headersQueue.removeFirst()");
        return removeFirst;
    }

    /* renamed from: D */
    public final void mo25649D() {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    /* renamed from: E */
    public final C7545c0 mo25650E() {
        return this.f27159k;
    }

    /* renamed from: a */
    public final void mo25651a(long j) {
        this.f27153e += j;
        if (j > 0) {
            notifyAll();
        }
    }

    /* renamed from: b */
    public final void mo25652b() {
        boolean z;
        boolean mo25670u;
        if (C7313b.f26711h && Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7234l.m30616d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        synchronized (this) {
            z = !this.f27156h.mo25681d() && this.f27156h.mo25680b() && (this.f27157i.mo25677l() || this.f27157i.mo25676d());
            mo25670u = mo25670u();
            C7118r c7118r = C7118r.f26294a;
        }
        if (z) {
            mo25654d(EnumC7394b.CANCEL, null);
        } else if (mo25670u) {
        } else {
            this.f27163o.mo25594l0(this.f27162n);
        }
    }

    /* renamed from: c */
    public final void mo25653c() {
        if (!this.f27157i.mo25676d()) {
            if (this.f27157i.mo25677l()) {
                throw new IOException("stream finished");
            }
            if (this.f27160l == null) {
                return;
            }
            IOException iOException = this.f27161m;
            if (iOException != null) {
                throw iOException;
            }
            EnumC7394b enumC7394b = this.f27160l;
            C7234l.m30615c(enumC7394b);
            throw new C7441n(enumC7394b);
        }
        throw new IOException("stream closed");
    }

    /* renamed from: d */
    public final void mo25654d(EnumC7394b enumC7394b, IOException iOException) {
        C7234l.m30617e(enumC7394b, "rstStatusCode");
        if (!m31552e(enumC7394b, iOException)) {
            return;
        }
        this.f27163o.mo25604w0(this.f27162n, enumC7394b);
    }

    /* renamed from: f */
    public final void mo25655f(EnumC7394b enumC7394b) {
        C7234l.m30617e(enumC7394b, "errorCode");
        if (!m31552e(enumC7394b, null)) {
            return;
        }
        this.f27163o.mo25605x0(this.f27162n, enumC7394b);
    }

    /* renamed from: g */
    public final C7402f mo25656g() {
        return this.f27163o;
    }

    /* renamed from: h */
    public final synchronized EnumC7394b mo25657h() {
        return this.f27160l;
    }

    /* renamed from: i */
    public final IOException mo25658i() {
        return this.f27161m;
    }

    /* renamed from: j */
    public final int mo25659j() {
        return this.f27162n;
    }

    /* renamed from: k */
    public final long mo25660k() {
        return this.f27151c;
    }

    /* renamed from: l */
    public final long mo25661l() {
        return this.f27150b;
    }

    /* renamed from: m */
    public final C7431d mo25662m() {
        return this.f27158j;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0011 A[Catch: all -> 0x0023, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0005, B:10:0x0011, B:15:0x0017, B:16:0x0022), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0017 A[Catch: all -> 0x0023, TRY_ENTER, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0005, B:10:0x0011, B:15:0x0017, B:16:0x0022), top: B:2:0x0001 }] */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AbstractC7583z mo25663n() {
        boolean z;
        synchronized (this) {
            if (!this.f27155g && !mo25669t()) {
                z = false;
                if (z) {
                    throw new IllegalStateException("reply before requesting the sink".toString());
                }
                C7118r c7118r = C7118r.f26294a;
            }
            z = true;
            if (z) {
            }
        }
        return this.f27157i;
    }

    /* renamed from: o */
    public final C7429b mo25664o() {
        return this.f27157i;
    }

    /* renamed from: p */
    public final C7430c mo25665p() {
        return this.f27156h;
    }

    /* renamed from: q */
    public final long mo25666q() {
        return this.f27153e;
    }

    /* renamed from: r */
    public final long mo25667r() {
        return this.f27152d;
    }

    /* renamed from: s */
    public final C7431d mo25668s() {
        return this.f27159k;
    }

    /* renamed from: t */
    public final boolean mo25669t() {
        return this.f27163o.mo25574S() == ((this.f27162n & 1) == 1);
    }

    /* renamed from: u */
    public final synchronized boolean mo25670u() {
        if (this.f27160l != null) {
            return false;
        }
        if ((this.f27156h.mo25681d() || this.f27156h.mo25680b()) && (this.f27157i.mo25677l() || this.f27157i.mo25676d())) {
            if (this.f27155g) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: v */
    public final C7545c0 mo25671v() {
        return this.f27158j;
    }

    /* renamed from: w */
    public final void mo25672w(AbstractC7561h abstractC7561h, int i) {
        C7234l.m30617e(abstractC7561h, "source");
        if (!C7313b.f26711h || !Thread.holdsLock(this)) {
            this.f27156h.mo25682l(abstractC7561h, i);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread currentThread = Thread.currentThread();
        C7234l.m30616d(currentThread, "Thread.currentThread()");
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
    public final void mo25673x(C7523v c7523v, boolean z) {
        boolean mo25670u;
        C7234l.m30617e(c7523v, IOptionConstant.headers);
        if (C7313b.f26711h && Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7234l.m30616d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        synchronized (this) {
            if (this.f27155g && z) {
                this.f27156h.mo25679C(c7523v);
                if (z) {
                    this.f27156h.mo25678B(true);
                }
                mo25670u = mo25670u();
                notifyAll();
                C7118r c7118r = C7118r.f26294a;
            }
            this.f27155g = true;
            this.f27154f.add(c7523v);
            if (z) {
            }
            mo25670u = mo25670u();
            notifyAll();
            C7118r c7118r2 = C7118r.f26294a;
        }
        if (mo25670u) {
            return;
        }
        this.f27163o.mo25594l0(this.f27162n);
    }

    /* renamed from: y */
    public final synchronized void mo25674y(EnumC7394b enumC7394b) {
        C7234l.m30617e(enumC7394b, "errorCode");
        if (this.f27160l == null) {
            this.f27160l = enumC7394b;
            notifyAll();
        }
    }

    /* renamed from: z */
    public final void mo25675z(long j) {
        this.f27151c = j;
    }
}
