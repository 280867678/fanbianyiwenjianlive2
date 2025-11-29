package p460i;

import com.arialyy.aria.util.BufferedRandomAccessFile;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import p421f.C7145r;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* renamed from: i.d */
/* loaded from: classes2.dex */
public class C7575d extends C7572c0 {

    /* renamed from: f */
    private static final long f30235f;

    /* renamed from: g */
    private static final long f30236g;

    /* renamed from: h */
    private static C7575d f30237h;

    /* renamed from: i */
    public static final C7576a f30238i = new C7576a(null);

    /* renamed from: j */
    private boolean f30239j;

    /* renamed from: k */
    private C7575d f30240k;

    /* renamed from: l */
    private long f30241l;

    /* renamed from: i.d$a */
    /* loaded from: classes2.dex */
    public static final class C7576a {
        private C7576a() {
        }

        public /* synthetic */ C7576a(C7256g c7256g) {
            this();
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x000f, code lost:
            r1.f30240k = r4.f30240k;
            r4.f30240k = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x001a, code lost:
            r4 = false;
         */
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean m659d(C7575d c7575d) {
            boolean z;
            synchronized (C7575d.class) {
                C7575d c7575d2 = C7575d.f30237h;
                while (true) {
                    if (c7575d2 == null) {
                        z = true;
                        break;
                    } else if (c7575d2.f30240k == c7575d) {
                        break;
                    } else {
                        c7575d2 = c7575d2.f30240k;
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
        public final void m658e(C7575d c7575d, long j, boolean z) {
            C7575d c7575d2;
            synchronized (C7575d.class) {
                if (C7575d.f30237h == null) {
                    C7575d.f30237h = new C7575d();
                    new C7577b().start();
                }
                long nanoTime = System.nanoTime();
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                if (i != 0 && z) {
                    j = Math.min(j, c7575d.mo585c() - nanoTime);
                } else if (i == 0) {
                    if (!z) {
                        throw new AssertionError();
                    }
                    c7575d.f30241l = c7575d.mo585c();
                    long m666u = c7575d.m666u(nanoTime);
                    c7575d2 = C7575d.f30237h;
                    while (true) {
                        C7261l.m1865c(c7575d2);
                        if (c7575d2.f30240k != null) {
                            break;
                        }
                        C7575d c7575d3 = c7575d2.f30240k;
                        C7261l.m1865c(c7575d3);
                        if (m666u < c7575d3.m666u(nanoTime)) {
                            break;
                        }
                        c7575d2 = c7575d2.f30240k;
                    }
                    c7575d.f30240k = c7575d2.f30240k;
                    c7575d2.f30240k = c7575d;
                    if (c7575d2 == C7575d.f30237h) {
                        C7575d.class.notify();
                    }
                    C7145r c7145r = C7145r.f29143a;
                }
                c7575d.f30241l = j + nanoTime;
                long m666u2 = c7575d.m666u(nanoTime);
                c7575d2 = C7575d.f30237h;
                while (true) {
                    C7261l.m1865c(c7575d2);
                    if (c7575d2.f30240k != null) {
                    }
                    c7575d2 = c7575d2.f30240k;
                }
                c7575d.f30240k = c7575d2.f30240k;
                c7575d2.f30240k = c7575d;
                if (c7575d2 == C7575d.f30237h) {
                }
                C7145r c7145r2 = C7145r.f29143a;
            }
        }

        /* renamed from: c */
        public final C7575d m660c() {
            C7575d c7575d = C7575d.f30237h;
            C7261l.m1865c(c7575d);
            C7575d c7575d2 = c7575d.f30240k;
            long nanoTime = System.nanoTime();
            if (c7575d2 == null) {
                C7575d.class.wait(C7575d.f30235f);
                C7575d c7575d3 = C7575d.f30237h;
                C7261l.m1865c(c7575d3);
                if (c7575d3.f30240k == null && System.nanoTime() - nanoTime >= C7575d.f30236g) {
                    return C7575d.f30237h;
                }
                return null;
            }
            long m666u = c7575d2.m666u(nanoTime);
            if (m666u > 0) {
                long j = m666u / 1000000;
                C7575d.class.wait(j, (int) (m666u - (1000000 * j)));
                return null;
            }
            C7575d c7575d4 = C7575d.f30237h;
            C7261l.m1865c(c7575d4);
            c7575d4.f30240k = c7575d2.f30240k;
            c7575d2.f30240k = null;
            return c7575d2;
        }
    }

    /* renamed from: i.d$b */
    /* loaded from: classes2.dex */
    public static final class C7577b extends Thread {
        public C7577b() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            C7575d m660c;
            while (true) {
                try {
                    synchronized (C7575d.class) {
                        m660c = C7575d.f30238i.m660c();
                        if (m660c == C7575d.f30237h) {
                            C7575d.f30237h = null;
                            return;
                        }
                        C7145r c7145r = C7145r.f29143a;
                    }
                    if (m660c != null) {
                        m660c.mo663x();
                    }
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    /* renamed from: i.d$c */
    /* loaded from: classes2.dex */
    public static final class C7578c implements AbstractC7610z {

        /* renamed from: b */
        final /* synthetic */ AbstractC7610z f30243b;

        C7578c(AbstractC7610z abstractC7610z) {
            C7575d.this = r1;
            this.f30243b = abstractC7610z;
        }

        @Override // p460i.AbstractC7610z
        /* renamed from: b */
        public C7575d mo485f() {
            return C7575d.this;
        }

        @Override // p460i.AbstractC7610z, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            C7575d c7575d = C7575d.this;
            c7575d.m669r();
            try {
                this.f30243b.close();
                C7145r c7145r = C7145r.f29143a;
                if (c7575d.m668s()) {
                    throw c7575d.m674m(null);
                }
            } catch (IOException e) {
                if (c7575d.m668s()) {
                    throw c7575d.m674m(e);
                }
            } finally {
                c7575d.m668s();
            }
        }

        @Override // p460i.AbstractC7610z, java.io.Flushable
        public void flush() {
            C7575d c7575d = C7575d.this;
            c7575d.m669r();
            try {
                this.f30243b.flush();
                C7145r c7145r = C7145r.f29143a;
                if (c7575d.m668s()) {
                    throw c7575d.m674m(null);
                }
            } catch (IOException e) {
                if (c7575d.m668s()) {
                    throw c7575d.m674m(e);
                }
            } finally {
                c7575d.m668s();
            }
        }

        @Override // p460i.AbstractC7610z
        /* renamed from: o */
        public void mo484o(C7584f c7584f, long j) {
            C7261l.m1863e(c7584f, "source");
            C7571c.m684b(c7584f.m626X(), 0L, j);
            while (true) {
                long j2 = 0;
                if (j > 0) {
                    C7606w c7606w = c7584f.f30248a;
                    while (true) {
                        C7261l.m1865c(c7606w);
                        if (j2 >= ((long) BufferedRandomAccessFile.BuffSz_)) {
                            break;
                        }
                        j2 += c7606w.f30287d - c7606w.f30286c;
                        if (j2 >= j) {
                            j2 = j;
                            break;
                        }
                        c7606w = c7606w.f30290g;
                    }
                    C7575d c7575d = C7575d.this;
                    c7575d.m669r();
                    try {
                        this.f30243b.mo484o(c7584f, j2);
                        C7145r c7145r = C7145r.f29143a;
                        if (c7575d.m668s()) {
                            throw c7575d.m674m(null);
                        }
                        j -= j2;
                    } catch (IOException e) {
                        if (!c7575d.m668s()) {
                            throw e;
                        }
                        throw c7575d.m674m(e);
                    } finally {
                        c7575d.m668s();
                    }
                } else {
                    return;
                }
            }
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.f30243b + ')';
        }
    }

    /* renamed from: i.d$d */
    /* loaded from: classes2.dex */
    public static final class C7579d implements AbstractC7570b0 {

        /* renamed from: b */
        final /* synthetic */ AbstractC7570b0 f30245b;

        C7579d(AbstractC7570b0 abstractC7570b0) {
            C7575d.this = r1;
            this.f30245b = abstractC7570b0;
        }

        @Override // p460i.AbstractC7570b0
        /* renamed from: b */
        public C7575d mo522f() {
            return C7575d.this;
        }

        @Override // p460i.AbstractC7570b0
        /* renamed from: c */
        public long mo320c(C7584f c7584f, long j) {
            C7261l.m1863e(c7584f, "sink");
            C7575d c7575d = C7575d.this;
            c7575d.m669r();
            try {
                long mo320c = this.f30245b.mo320c(c7584f, j);
                if (c7575d.m668s()) {
                    throw c7575d.m674m(null);
                }
                return mo320c;
            } catch (IOException e) {
                if (!c7575d.m668s()) {
                    throw e;
                }
                throw c7575d.m674m(e);
            } finally {
                c7575d.m668s();
            }
        }

        @Override // p460i.AbstractC7570b0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            C7575d c7575d = C7575d.this;
            c7575d.m669r();
            try {
                this.f30245b.close();
                C7145r c7145r = C7145r.f29143a;
                if (c7575d.m668s()) {
                    throw c7575d.m674m(null);
                }
            } catch (IOException e) {
                if (c7575d.m668s()) {
                    throw c7575d.m674m(e);
                }
            } finally {
                c7575d.m668s();
            }
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.f30245b + ')';
        }
    }

    static {
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f30235f = millis;
        f30236g = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    /* renamed from: u */
    public final long m666u(long j) {
        return this.f30241l - j;
    }

    /* renamed from: m */
    public final IOException m674m(IOException iOException) {
        return mo667t(iOException);
    }

    /* renamed from: r */
    public final void m669r() {
        if (!this.f30239j) {
            long m679h = m679h();
            boolean mo583e = mo583e();
            if (m679h == 0 && !mo583e) {
                return;
            }
            this.f30239j = true;
            f30238i.m658e(this, m679h, mo583e);
            return;
        }
        throw new IllegalStateException("Unbalanced enter/exit".toString());
    }

    /* renamed from: s */
    public final boolean m668s() {
        if (!this.f30239j) {
            return false;
        }
        this.f30239j = false;
        return f30238i.m659d(this);
    }

    /* renamed from: t */
    protected IOException mo667t(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    /* renamed from: v */
    public final AbstractC7610z m665v(AbstractC7610z abstractC7610z) {
        C7261l.m1863e(abstractC7610z, "sink");
        return new C7578c(abstractC7610z);
    }

    /* renamed from: w */
    public final AbstractC7570b0 m664w(AbstractC7570b0 abstractC7570b0) {
        C7261l.m1863e(abstractC7570b0, "source");
        return new C7579d(abstractC7570b0);
    }

    /* renamed from: x */
    protected void mo663x() {
    }
}
