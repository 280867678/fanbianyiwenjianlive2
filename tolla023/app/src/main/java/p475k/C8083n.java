package p475k;

import java.io.IOException;
import java.util.Objects;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;
import p451h.AbstractC7661e;
import p451h.AbstractC7665f;
import p451h.AbstractC7666f0;
import p451h.C7651c0;
import p451h.C7663e0;
import p451h.C7924y;
import p466i.AbstractC7936c0;
import p466i.AbstractC7954h;
import p466i.AbstractC7959l;
import p466i.C7949f;
import p466i.C7964q;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: k.n */
/* loaded from: classes2.dex */
public final class C8083n<T> implements AbstractC8052d<T> {

    /* renamed from: a */
    private final C8113s f31349a;

    /* renamed from: b */
    private final Object[] f31350b;

    /* renamed from: c */
    private final AbstractC7661e.AbstractC7662a f31351c;

    /* renamed from: d */
    private final AbstractC8062h<AbstractC7666f0, T> f31352d;

    /* renamed from: e */
    private volatile boolean f31353e;
    @GuardedBy("this")
    @Nullable

    /* renamed from: f */
    private AbstractC7661e f31354f;
    @GuardedBy("this")
    @Nullable

    /* renamed from: g */
    private Throwable f31355g;
    @GuardedBy("this")

    /* renamed from: h */
    private boolean f31356h;

    /* renamed from: k.n$a */
    /* loaded from: classes2.dex */
    class C8084a implements AbstractC7665f {

        /* renamed from: a */
        final /* synthetic */ AbstractC8055f f31357a;

        C8084a(AbstractC8055f abstractC8055f) {
            this.f31357a = abstractC8055f;
        }

        /* renamed from: a */
        private void m356a(Throwable th) {
            try {
                this.f31357a.mo255a(C8083n.this, th);
            } catch (Throwable th2) {
                C8122y.m258s(th2);
                th2.printStackTrace();
            }
        }

        @Override // p451h.AbstractC7665f
        /* renamed from: c */
        public void mo355c(AbstractC7661e abstractC7661e, C7663e0 c7663e0) {
            try {
                try {
                    this.f31357a.mo254b(C8083n.this, C8083n.this.m358d(c7663e0));
                } catch (Throwable th) {
                    C8122y.m258s(th);
                    th.printStackTrace();
                }
            } catch (Throwable th2) {
                C8122y.m258s(th2);
                m356a(th2);
            }
        }

        @Override // p451h.AbstractC7665f
        /* renamed from: d */
        public void mo354d(AbstractC7661e abstractC7661e, IOException iOException) {
            m356a(iOException);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.n$b */
    /* loaded from: classes2.dex */
    public static final class C8085b extends AbstractC7666f0 {

        /* renamed from: a */
        private final AbstractC7666f0 f31359a;

        /* renamed from: b */
        private final AbstractC7954h f31360b;
        @Nullable

        /* renamed from: c */
        IOException f31361c;

        /* renamed from: k.n$b$a */
        /* loaded from: classes2.dex */
        class C8086a extends AbstractC7959l {
            C8086a(AbstractC7936c0 abstractC7936c0) {
                super(abstractC7936c0);
            }

            @Override // p466i.AbstractC7959l, p466i.AbstractC7936c0
            /* renamed from: c */
            public long mo352c(C7949f c7949f, long j) {
                try {
                    return super.mo352c(c7949f, j);
                } catch (IOException e) {
                    C8085b.this.f31361c = e;
                    throw e;
                }
            }
        }

        C8085b(AbstractC7666f0 abstractC7666f0) {
            this.f31359a = abstractC7666f0;
            this.f31360b = C7964q.m603d(new C8086a(abstractC7666f0.source()));
        }

        /* renamed from: b */
        void m353b() {
            IOException iOException = this.f31361c;
            if (iOException == null) {
                return;
            }
            throw iOException;
        }

        @Override // p451h.AbstractC7666f0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f31359a.close();
        }

        @Override // p451h.AbstractC7666f0
        public long contentLength() {
            return this.f31359a.contentLength();
        }

        @Override // p451h.AbstractC7666f0
        public C7924y contentType() {
            return this.f31359a.contentType();
        }

        @Override // p451h.AbstractC7666f0
        public AbstractC7954h source() {
            return this.f31360b;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.n$c */
    /* loaded from: classes2.dex */
    public static final class C8087c extends AbstractC7666f0 {
        @Nullable

        /* renamed from: a */
        private final C7924y f31363a;

        /* renamed from: b */
        private final long f31364b;

        C8087c(@Nullable C7924y c7924y, long j) {
            this.f31363a = c7924y;
            this.f31364b = j;
        }

        @Override // p451h.AbstractC7666f0
        public long contentLength() {
            return this.f31364b;
        }

        @Override // p451h.AbstractC7666f0
        public C7924y contentType() {
            return this.f31363a;
        }

        @Override // p451h.AbstractC7666f0
        public AbstractC7954h source() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C8083n(C8113s c8113s, Object[] objArr, AbstractC7661e.AbstractC7662a abstractC7662a, AbstractC8062h<AbstractC7666f0, T> abstractC8062h) {
        this.f31349a = c8113s;
        this.f31350b = objArr;
        this.f31351c = abstractC7662a;
        this.f31352d = abstractC8062h;
    }

    /* renamed from: b */
    private AbstractC7661e m360b() {
        AbstractC7661e mo1733a = this.f31351c.mo1733a(this.f31349a.m314a(this.f31350b));
        Objects.requireNonNull(mo1733a, "Call.Factory returned null.");
        return mo1733a;
    }

    @GuardedBy("this")
    /* renamed from: c */
    private AbstractC7661e m359c() {
        AbstractC7661e abstractC7661e = this.f31354f;
        if (abstractC7661e != null) {
            return abstractC7661e;
        }
        Throwable th = this.f31355g;
        if (th != null) {
            if (th instanceof IOException) {
                throw ((IOException) th);
            }
            if (!(th instanceof RuntimeException)) {
                throw ((Error) th);
            }
            throw ((RuntimeException) th);
        }
        try {
            AbstractC7661e m360b = m360b();
            this.f31354f = m360b;
            return m360b;
        } catch (IOException | Error | RuntimeException e) {
            C8122y.m258s(e);
            this.f31355g = e;
            throw e;
        }
    }

    @Override // p475k.AbstractC8052d
    /* renamed from: S */
    public synchronized C7651c0 mo365S() {
        try {
        } catch (IOException e) {
            throw new RuntimeException("Unable to create request.", e);
        }
        return m359c().mo1439S();
    }

    @Override // p475k.AbstractC8052d
    /* renamed from: T */
    public boolean mo364T() {
        boolean z = true;
        if (this.f31353e) {
            return true;
        }
        synchronized (this) {
            AbstractC7661e abstractC7661e = this.f31354f;
            if (abstractC7661e == null || !abstractC7661e.mo1438T()) {
                z = false;
            }
        }
        return z;
    }

    @Override // p475k.AbstractC8052d
    /* renamed from: U */
    public C8115t<T> mo363U() {
        AbstractC7661e m359c;
        synchronized (this) {
            if (this.f31356h) {
                throw new IllegalStateException("Already executed.");
            }
            this.f31356h = true;
            m359c = m359c();
        }
        if (this.f31353e) {
            m359c.cancel();
        }
        return m358d(m359c.mo1437U());
    }

    @Override // p475k.AbstractC8052d
    /* renamed from: a */
    public C8083n<T> clone() {
        return new C8083n<>(this.f31349a, this.f31350b, this.f31351c, this.f31352d);
    }

    @Override // p475k.AbstractC8052d
    public void cancel() {
        AbstractC7661e abstractC7661e;
        this.f31353e = true;
        synchronized (this) {
            abstractC7661e = this.f31354f;
        }
        if (abstractC7661e != null) {
            abstractC7661e.cancel();
        }
    }

    /* renamed from: d */
    C8115t<T> m358d(C7663e0 c7663e0) {
        AbstractC7666f0 m1715b = c7663e0.m1715b();
        C7663e0 m1710c = c7663e0.m1721O().m1711b(new C8087c(m1715b.contentType(), m1715b.contentLength())).m1710c();
        int m1731E = m1710c.m1731E();
        if (m1731E < 200 || m1731E >= 300) {
            try {
                return C8115t.m300c(C8122y.m276a(m1715b), m1710c);
            } finally {
                m1715b.close();
            }
        } else if (m1731E == 204 || m1731E == 205) {
            m1715b.close();
            return C8115t.m297f(null, m1710c);
        } else {
            C8085b c8085b = new C8085b(m1715b);
            try {
                return C8115t.m297f(this.f31352d.mo350a(c8085b), m1710c);
            } catch (RuntimeException e) {
                c8085b.m353b();
                throw e;
            }
        }
    }

    @Override // p475k.AbstractC8052d
    /* renamed from: n */
    public void mo357n(AbstractC8055f<T> abstractC8055f) {
        AbstractC7661e abstractC7661e;
        Throwable th;
        Objects.requireNonNull(abstractC8055f, "callback == null");
        synchronized (this) {
            if (this.f31356h) {
                throw new IllegalStateException("Already executed.");
            }
            this.f31356h = true;
            abstractC7661e = this.f31354f;
            th = this.f31355g;
            if (abstractC7661e == null && th == null) {
                AbstractC7661e m360b = m360b();
                this.f31354f = m360b;
                abstractC7661e = m360b;
            }
        }
        if (th != null) {
            abstractC8055f.mo255a(this, th);
            return;
        }
        if (this.f31353e) {
            abstractC7661e.cancel();
        }
        abstractC7661e.mo1436V(new C8084a(abstractC8055f));
    }
}
