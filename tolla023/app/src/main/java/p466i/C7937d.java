package p466i;

import com.arialyy.aria.util.BufferedRandomAccessFile;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import p426f.C7487r;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: i.d */
/* loaded from: classes2.dex */
public class C7937d extends C7942d0 {

    /* renamed from: f */
    private static final long f31092f;

    /* renamed from: g */
    private static final long f31093g;

    /* renamed from: h */
    private static C7937d f31094h;

    /* renamed from: i */
    public static final C7938a f31095i = new C7938a(null);

    /* renamed from: j */
    private boolean f31096j;

    /* renamed from: k */
    private C7937d f31097k;

    /* renamed from: l */
    private long f31098l;

    /* renamed from: i.d$a */
    /* loaded from: classes2.dex */
    public static final class C7938a {
        private C7938a() {
        }

        public /* synthetic */ C7938a(C7598g c7598g) {
            this();
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x000f, code lost:
            r1.f31097k = r4.f31097k;
            r4.f31097k = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x001a, code lost:
            r4 = false;
         */
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean m705d(C7937d c7937d) {
            boolean z;
            synchronized (C7937d.class) {
                C7937d c7937d2 = C7937d.f31094h;
                while (true) {
                    if (c7937d2 == null) {
                        z = true;
                        break;
                    } else if (c7937d2.f31097k == c7937d) {
                        break;
                    } else {
                        c7937d2 = c7937d2.f31097k;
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
        public final void m704e(C7937d c7937d, long j, boolean z) {
            C7937d c7937d2;
            synchronized (C7937d.class) {
                if (C7937d.f31094h == null) {
                    C7937d.f31094h = new C7937d();
                    new C7939b().start();
                }
                long nanoTime = System.nanoTime();
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                if (i != 0 && z) {
                    j = Math.min(j, c7937d.mo621c() - nanoTime);
                } else if (i == 0) {
                    if (!z) {
                        throw new AssertionError();
                    }
                    c7937d.f31098l = c7937d.mo621c();
                    long m712u = c7937d.m712u(nanoTime);
                    c7937d2 = C7937d.f31094h;
                    while (true) {
                        C7603l.m1982c(c7937d2);
                        if (c7937d2.f31097k != null) {
                            break;
                        }
                        C7937d c7937d3 = c7937d2.f31097k;
                        C7603l.m1982c(c7937d3);
                        if (m712u < c7937d3.m712u(nanoTime)) {
                            break;
                        }
                        c7937d2 = c7937d2.f31097k;
                    }
                    c7937d.f31097k = c7937d2.f31097k;
                    c7937d2.f31097k = c7937d;
                    if (c7937d2 == C7937d.f31094h) {
                        C7937d.class.notify();
                    }
                    C7487r c7487r = C7487r.f29901a;
                }
                c7937d.f31098l = j + nanoTime;
                long m712u2 = c7937d.m712u(nanoTime);
                c7937d2 = C7937d.f31094h;
                while (true) {
                    C7603l.m1982c(c7937d2);
                    if (c7937d2.f31097k != null) {
                    }
                    c7937d2 = c7937d2.f31097k;
                }
                c7937d.f31097k = c7937d2.f31097k;
                c7937d2.f31097k = c7937d;
                if (c7937d2 == C7937d.f31094h) {
                }
                C7487r c7487r2 = C7487r.f29901a;
            }
        }

        /* renamed from: c */
        public final C7937d m706c() {
            C7937d c7937d = C7937d.f31094h;
            C7603l.m1982c(c7937d);
            C7937d c7937d2 = c7937d.f31097k;
            long nanoTime = System.nanoTime();
            if (c7937d2 == null) {
                C7937d.class.wait(C7937d.f31092f);
                C7937d c7937d3 = C7937d.f31094h;
                C7603l.m1982c(c7937d3);
                if (c7937d3.f31097k == null && System.nanoTime() - nanoTime >= C7937d.f31093g) {
                    return C7937d.f31094h;
                }
                return null;
            }
            long m712u = c7937d2.m712u(nanoTime);
            if (m712u > 0) {
                long j = m712u / 1000000;
                C7937d.class.wait(j, (int) (m712u - (1000000 * j)));
                return null;
            }
            C7937d c7937d4 = C7937d.f31094h;
            C7603l.m1982c(c7937d4);
            c7937d4.f31097k = c7937d2.f31097k;
            c7937d2.f31097k = null;
            return c7937d2;
        }
    }

    /* renamed from: i.d$b */
    /* loaded from: classes2.dex */
    public static final class C7939b extends Thread {
        public C7939b() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            C7937d m706c;
            while (true) {
                try {
                    synchronized (C7937d.class) {
                        m706c = C7937d.f31095i.m706c();
                        if (m706c == C7937d.f31094h) {
                            C7937d.f31094h = null;
                            return;
                        }
                        C7487r c7487r = C7487r.f29901a;
                    }
                    if (m706c != null) {
                        m706c.mo709x();
                    }
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    /* renamed from: i.d$c */
    /* loaded from: classes2.dex */
    public static final class C7940c implements AbstractC7932a0 {

        /* renamed from: b */
        final /* synthetic */ AbstractC7932a0 f31100b;

        C7940c(AbstractC7932a0 abstractC7932a0) {
            C7937d.this = r1;
            this.f31100b = abstractC7932a0;
        }

        @Override // p466i.AbstractC7932a0
        /* renamed from: b */
        public C7937d mo570f() {
            return C7937d.this;
        }

        @Override // p466i.AbstractC7932a0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            C7937d c7937d = C7937d.this;
            c7937d.m715r();
            try {
                this.f31100b.close();
                C7487r c7487r = C7487r.f29901a;
                if (c7937d.m714s()) {
                    throw c7937d.m720m(null);
                }
            } catch (IOException e) {
                if (c7937d.m714s()) {
                    throw c7937d.m720m(e);
                }
            } finally {
                c7937d.m714s();
            }
        }

        @Override // p466i.AbstractC7932a0, java.io.Flushable
        public void flush() {
            C7937d c7937d = C7937d.this;
            c7937d.m715r();
            try {
                this.f31100b.flush();
                C7487r c7487r = C7487r.f29901a;
                if (c7937d.m714s()) {
                    throw c7937d.m720m(null);
                }
            } catch (IOException e) {
                if (c7937d.m714s()) {
                    throw c7937d.m720m(e);
                }
            } finally {
                c7937d.m714s();
            }
        }

        @Override // p466i.AbstractC7932a0
        /* renamed from: q */
        public void mo566q(C7949f c7949f, long j) {
            C7603l.m1980e(c7949f, "source");
            C7935c.m729b(c7949f.m666d0(), 0L, j);
            while (true) {
                long j2 = 0;
                if (j > 0) {
                    C7973x c7973x = c7949f.f31110a;
                    while (true) {
                        C7603l.m1982c(c7973x);
                        if (j2 >= ((long) BufferedRandomAccessFile.BuffSz_)) {
                            break;
                        }
                        j2 += c7973x.f31159d - c7973x.f31158c;
                        if (j2 >= j) {
                            j2 = j;
                            break;
                        }
                        c7973x = c7973x.f31162g;
                    }
                    C7937d c7937d = C7937d.this;
                    c7937d.m715r();
                    try {
                        this.f31100b.mo566q(c7949f, j2);
                        C7487r c7487r = C7487r.f29901a;
                        if (c7937d.m714s()) {
                            throw c7937d.m720m(null);
                        }
                        j -= j2;
                    } catch (IOException e) {
                        if (!c7937d.m714s()) {
                            throw e;
                        }
                        throw c7937d.m720m(e);
                    } finally {
                        c7937d.m714s();
                    }
                } else {
                    return;
                }
            }
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.f31100b + ')';
        }
    }

    /* renamed from: i.d$d */
    /* loaded from: classes2.dex */
    public static final class C7941d implements AbstractC7936c0 {

        /* renamed from: b */
        final /* synthetic */ AbstractC7936c0 f31102b;

        C7941d(AbstractC7936c0 abstractC7936c0) {
            C7937d.this = r1;
            this.f31102b = abstractC7936c0;
        }

        @Override // p466i.AbstractC7936c0
        /* renamed from: b */
        public C7937d mo552f() {
            return C7937d.this;
        }

        @Override // p466i.AbstractC7936c0
        /* renamed from: c */
        public long mo352c(C7949f c7949f, long j) {
            C7603l.m1980e(c7949f, "sink");
            C7937d c7937d = C7937d.this;
            c7937d.m715r();
            try {
                long mo352c = this.f31102b.mo352c(c7949f, j);
                if (c7937d.m714s()) {
                    throw c7937d.m720m(null);
                }
                return mo352c;
            } catch (IOException e) {
                if (!c7937d.m714s()) {
                    throw e;
                }
                throw c7937d.m720m(e);
            } finally {
                c7937d.m714s();
            }
        }

        @Override // p466i.AbstractC7936c0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            C7937d c7937d = C7937d.this;
            c7937d.m715r();
            try {
                this.f31102b.close();
                C7487r c7487r = C7487r.f29901a;
                if (c7937d.m714s()) {
                    throw c7937d.m720m(null);
                }
            } catch (IOException e) {
                if (c7937d.m714s()) {
                    throw c7937d.m720m(e);
                }
            } finally {
                c7937d.m714s();
            }
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.f31102b + ')';
        }
    }

    static {
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f31092f = millis;
        f31093g = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    /* renamed from: u */
    public final long m712u(long j) {
        return this.f31098l - j;
    }

    /* renamed from: m */
    public final IOException m720m(IOException iOException) {
        return mo713t(iOException);
    }

    /* renamed from: r */
    public final void m715r() {
        if (!this.f31096j) {
            long mo616h = mo616h();
            boolean mo619e = mo619e();
            if (mo616h == 0 && !mo619e) {
                return;
            }
            this.f31096j = true;
            f31095i.m704e(this, mo616h, mo619e);
            return;
        }
        throw new IllegalStateException("Unbalanced enter/exit".toString());
    }

    /* renamed from: s */
    public final boolean m714s() {
        if (!this.f31096j) {
            return false;
        }
        this.f31096j = false;
        return f31095i.m705d(this);
    }

    /* renamed from: t */
    protected IOException mo713t(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    /* renamed from: v */
    public final AbstractC7932a0 m711v(AbstractC7932a0 abstractC7932a0) {
        C7603l.m1980e(abstractC7932a0, "sink");
        return new C7940c(abstractC7932a0);
    }

    /* renamed from: w */
    public final AbstractC7936c0 m710w(AbstractC7936c0 abstractC7936c0) {
        C7603l.m1980e(abstractC7936c0, "source");
        return new C7941d(abstractC7936c0);
    }

    /* renamed from: x */
    protected void mo709x() {
    }
}
