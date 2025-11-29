package p462i;

import com.arialyy.aria.util.BufferedRandomAccessFile;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import p423f.C7118r;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* renamed from: i.d */
/* loaded from: classes2.dex */
public class C7548d extends C7545c0 {

    /* renamed from: f */
    private static final long f27386f;

    /* renamed from: g */
    private static final long f27387g;

    /* renamed from: h */
    private static C7548d f27388h;

    /* renamed from: i */
    public static final C7549a f27389i = new C7549a(null);

    /* renamed from: j */
    private boolean f27390j;

    /* renamed from: k */
    private C7548d f27391k;

    /* renamed from: l */
    private long f27392l;

    /* renamed from: i.d$a */
    /* loaded from: classes2.dex */
    public static final class C7549a {
        private C7549a() {
        }

        public /* synthetic */ C7549a(C7229g c7229g) {
            this();
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x000f, code lost:
            r1.f27391k = r4.f27391k;
            r4.f27391k = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x001a, code lost:
            r4 = false;
         */
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean m32030d(C7548d c7548d) {
            boolean z;
            synchronized (C7548d.class) {
                C7548d c7548d2 = C7548d.f27388h;
                while (true) {
                    if (c7548d2 == null) {
                        z = true;
                        break;
                    } else if (c7548d2.f27391k == c7548d) {
                        break;
                    } else {
                        c7548d2 = c7548d2.f27391k;
                    }
                }
            }
            return z;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0050 A[Catch: all -> 0x0082, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0009, B:7:0x0019, B:10:0x0025, B:11:0x002e, B:12:0x003f, B:13:0x0047, B:15:0x0050, B:17:0x0060, B:20:0x0065, B:22:0x0075, B:23:0x0078, B:31:0x0038, B:32:0x007c, B:33:0x0081), top: B:3:0x0003 }] */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0075 A[Catch: all -> 0x0082, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0009, B:7:0x0019, B:10:0x0025, B:11:0x002e, B:12:0x003f, B:13:0x0047, B:15:0x0050, B:17:0x0060, B:20:0x0065, B:22:0x0075, B:23:0x0078, B:31:0x0038, B:32:0x007c, B:33:0x0081), top: B:3:0x0003 }] */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0065 A[EDGE_INSN: B:27:0x0065->B:20:0x0065 ?: BREAK  , SYNTHETIC] */
        /* renamed from: e */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void m32031e(C7548d c7548d, long j, boolean z) {
            C7548d c7548d2;
            synchronized (C7548d.class) {
                if (C7548d.f27388h == null) {
                    C7548d.f27388h = new C7548d();
                    new C7550b().start();
                }
                long nanoTime = System.nanoTime();
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                if (i != 0 && z) {
                    j = Math.min(j, c7548d.mo25952c() - nanoTime);
                } else if (i == 0) {
                    if (!z) {
                        throw new AssertionError();
                    }
                    c7548d.f27392l = c7548d.mo25952c();
                    long m32020u = c7548d.m32020u(nanoTime);
                    c7548d2 = C7548d.f27388h;
                    while (true) {
                        C7234l.m30615c(c7548d2);
                        if (c7548d2.f27391k != null) {
                            break;
                        }
                        C7548d c7548d3 = c7548d2.f27391k;
                        C7234l.m30615c(c7548d3);
                        if (m32020u < c7548d3.m32020u(nanoTime)) {
                            break;
                        }
                        c7548d2 = c7548d2.f27391k;
                    }
                    c7548d.f27391k = c7548d2.f27391k;
                    c7548d2.f27391k = c7548d;
                    if (c7548d2 == C7548d.f27388h) {
                        C7548d.class.notify();
                    }
                    C7118r c7118r = C7118r.f26294a;
                }
                c7548d.f27392l = j + nanoTime;
                long m32020u2 = c7548d.m32020u(nanoTime);
                c7548d2 = C7548d.f27388h;
                while (true) {
                    C7234l.m30615c(c7548d2);
                    if (c7548d2.f27391k != null) {
                    }
                    c7548d2 = c7548d2.f27391k;
                }
                c7548d.f27391k = c7548d2.f27391k;
                c7548d2.f27391k = c7548d;
                if (c7548d2 == C7548d.f27388h) {
                }
                C7118r c7118r2 = C7118r.f26294a;
            }
        }

        /* renamed from: c */
        public final C7548d mo25963c() {
            C7548d c7548d = C7548d.f27388h;
            C7234l.m30615c(c7548d);
            C7548d c7548d2 = c7548d.f27391k;
            long nanoTime = System.nanoTime();
            if (c7548d2 == null) {
                C7548d.class.wait(C7548d.f27386f);
                C7548d c7548d3 = C7548d.f27388h;
                C7234l.m30615c(c7548d3);
                if (c7548d3.f27391k == null && System.nanoTime() - nanoTime >= C7548d.f27387g) {
                    return C7548d.f27388h;
                }
                return null;
            }
            long m32020u = c7548d2.m32020u(nanoTime);
            if (m32020u > 0) {
                long j = m32020u / 1000000;
                C7548d.class.wait(j, (int) (m32020u - (1000000 * j)));
                return null;
            }
            C7548d c7548d4 = C7548d.f27388h;
            C7234l.m30615c(c7548d4);
            c7548d4.f27391k = c7548d2.f27391k;
            c7548d2.f27391k = null;
            return c7548d2;
        }
    }

    /* renamed from: i.d$b */
    /* loaded from: classes2.dex */
    public static final class C7550b extends Thread {
        public C7550b() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            C7548d mo25963c;
            while (true) {
                try {
                    synchronized (C7548d.class) {
                        mo25963c = C7548d.f27389i.mo25963c();
                        if (mo25963c == C7548d.f27388h) {
                            C7548d.f27388h = null;
                            return;
                        }
                        C7118r c7118r = C7118r.f26294a;
                    }
                    if (mo25963c != null) {
                        mo25963c.mo25471x();
                    }
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    /* renamed from: i.d$c */
    /* loaded from: classes2.dex */
    public static final class C7551c implements AbstractC7583z {

        /* renamed from: b */
        final /* synthetic */ AbstractC7583z f27394b;

        C7551c(AbstractC7583z abstractC7583z) {
            C7548d.this = r1;
            this.f27394b = abstractC7583z;
        }

        @Override // p462i.AbstractC7583z
        /* renamed from: b */
        public C7548d mo25551f() {
            return C7548d.this;
        }

        @Override // p462i.AbstractC7583z, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            C7548d c7548d = C7548d.this;
            c7548d.mo25959r();
            try {
                this.f27394b.close();
                C7118r c7118r = C7118r.f26294a;
                if (c7548d.mo25960s()) {
                    throw c7548d.mo25958m(null);
                }
            } catch (IOException e) {
                if (c7548d.mo25960s()) {
                    throw c7548d.mo25958m(e);
                }
            } finally {
                c7548d.mo25960s();
            }
        }

        @Override // p462i.AbstractC7583z, java.io.Flushable
        public void flush() {
            C7548d c7548d = C7548d.this;
            c7548d.mo25959r();
            try {
                this.f27394b.flush();
                C7118r c7118r = C7118r.f26294a;
                if (c7548d.mo25960s()) {
                    throw c7548d.mo25958m(null);
                }
            } catch (IOException e) {
                if (c7548d.mo25960s()) {
                    throw c7548d.mo25958m(e);
                }
            } finally {
                c7548d.mo25960s();
            }
        }

        @Override // p462i.AbstractC7583z
        /* renamed from: o */
        public void mo25384o(C7557f c7557f, long j) {
            C7234l.m30617e(c7557f, "source");
            C7544c.m31996b(c7557f.mo25987X(), 0L, j);
            while (true) {
                long j2 = 0;
                if (j > 0) {
                    C7579w c7579w = c7557f.f27399a;
                    while (true) {
                        C7234l.m30615c(c7579w);
                        if (j2 >= ((long) BufferedRandomAccessFile.BuffSz_)) {
                            break;
                        }
                        j2 += c7579w.f27438d - c7579w.f27437c;
                        if (j2 >= j) {
                            j2 = j;
                            break;
                        }
                        c7579w = c7579w.f27441g;
                    }
                    C7548d c7548d = C7548d.this;
                    c7548d.mo25959r();
                    try {
                        this.f27394b.mo25384o(c7557f, j2);
                        C7118r c7118r = C7118r.f26294a;
                        if (c7548d.mo25960s()) {
                            throw c7548d.mo25958m(null);
                        }
                        j -= j2;
                    } catch (IOException e) {
                        if (!c7548d.mo25960s()) {
                            throw e;
                        }
                        throw c7548d.mo25958m(e);
                    } finally {
                        c7548d.mo25960s();
                    }
                } else {
                    return;
                }
            }
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.f27394b + ')';
        }
    }

    /* renamed from: i.d$d */
    /* loaded from: classes2.dex */
    public static final class C7552d implements AbstractC7543b0 {

        /* renamed from: b */
        final /* synthetic */ AbstractC7543b0 f27396b;

        C7552d(AbstractC7543b0 abstractC7543b0) {
            C7548d.this = r1;
            this.f27396b = abstractC7543b0;
        }

        @Override // p462i.AbstractC7543b0
        /* renamed from: b */
        public C7548d mo25334f() {
            return C7548d.this;
        }

        @Override // p462i.AbstractC7543b0
        /* renamed from: c */
        public long mo25333c(C7557f c7557f, long j) {
            C7234l.m30617e(c7557f, "sink");
            C7548d c7548d = C7548d.this;
            c7548d.mo25959r();
            try {
                long mo25333c = this.f27396b.mo25333c(c7557f, j);
                if (c7548d.mo25960s()) {
                    throw c7548d.mo25958m(null);
                }
                return mo25333c;
            } catch (IOException e) {
                if (!c7548d.mo25960s()) {
                    throw e;
                }
                throw c7548d.mo25958m(e);
            } finally {
                c7548d.mo25960s();
            }
        }

        @Override // p462i.AbstractC7543b0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            C7548d c7548d = C7548d.this;
            c7548d.mo25959r();
            try {
                this.f27396b.close();
                C7118r c7118r = C7118r.f26294a;
                if (c7548d.mo25960s()) {
                    throw c7548d.mo25958m(null);
                }
            } catch (IOException e) {
                if (c7548d.mo25960s()) {
                    throw c7548d.mo25958m(e);
                }
            } finally {
                c7548d.mo25960s();
            }
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.f27396b + ')';
        }
    }

    static {
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f27386f = millis;
        f27387g = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    /* renamed from: u */
    public final long m32020u(long j) {
        return this.f27392l - j;
    }

    /* renamed from: m */
    public final IOException mo25958m(IOException iOException) {
        return mo25683t(iOException);
    }

    /* renamed from: r */
    public final void mo25959r() {
        if (!this.f27390j) {
            long mo25957h = mo25957h();
            boolean mo25954e = mo25954e();
            if (mo25957h == 0 && !mo25954e) {
                return;
            }
            this.f27390j = true;
            f27389i.m32031e(this, mo25957h, mo25954e);
            return;
        }
        throw new IllegalStateException("Unbalanced enter/exit".toString());
    }

    /* renamed from: s */
    public final boolean mo25960s() {
        if (!this.f27390j) {
            return false;
        }
        this.f27390j = false;
        return f27389i.m32030d(this);
    }

    /* renamed from: t */
    protected IOException mo25683t(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    /* renamed from: v */
    public final AbstractC7583z mo25961v(AbstractC7583z abstractC7583z) {
        C7234l.m30617e(abstractC7583z, "sink");
        return new C7551c(abstractC7583z);
    }

    /* renamed from: w */
    public final AbstractC7543b0 mo25962w(AbstractC7543b0 abstractC7543b0) {
        C7234l.m30617e(abstractC7543b0, "source");
        return new C7552d(abstractC7543b0);
    }

    /* renamed from: x */
    protected void mo25471x() {
    }
}
