package p469k;

import java.io.IOException;
import java.util.Objects;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;
import p446h.AbstractC7318e;
import p446h.AbstractC7322f;
import p446h.AbstractC7323f0;
import p446h.C7308c0;
import p446h.C7320e0;
import p446h.C7560y;
import p460i.AbstractC7570b0;
import p460i.AbstractC7588h;
import p460i.AbstractC7592k;
import p460i.C7584f;
import p460i.C7597p;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: k.n */
/* loaded from: classes2.dex */
public final class C7717n<T> implements AbstractC7686d<T> {

    /* renamed from: a */
    private final C7747s f30477a;

    /* renamed from: b */
    private final Object[] f30478b;

    /* renamed from: c */
    private final AbstractC7318e.AbstractC7319a f30479c;

    /* renamed from: d */
    private final AbstractC7696h<AbstractC7323f0, T> f30480d;

    /* renamed from: e */
    private volatile boolean f30481e;
    @GuardedBy("this")
    @Nullable

    /* renamed from: f */
    private AbstractC7318e f30482f;
    @GuardedBy("this")
    @Nullable

    /* renamed from: g */
    private Throwable f30483g;
    @GuardedBy("this")

    /* renamed from: h */
    private boolean f30484h;

    /* renamed from: k.n$a */
    /* loaded from: classes2.dex */
    class C7718a implements AbstractC7322f {

        /* renamed from: a */
        final /* synthetic */ AbstractC7689f f30485a;

        C7718a(AbstractC7689f abstractC7689f) {
            this.f30485a = abstractC7689f;
        }

        /* renamed from: a */
        private void m324a(Throwable th) {
            try {
                this.f30485a.mo223a(C7717n.this, th);
            } catch (Throwable th2) {
                C7756y.m226s(th2);
                th2.printStackTrace();
            }
        }

        @Override // p446h.AbstractC7322f
        /* renamed from: c */
        public void mo323c(AbstractC7318e abstractC7318e, C7320e0 c7320e0) {
            try {
                try {
                    this.f30485a.mo222b(C7717n.this, C7717n.this.m326d(c7320e0));
                } catch (Throwable th) {
                    C7756y.m226s(th);
                    th.printStackTrace();
                }
            } catch (Throwable th2) {
                C7756y.m226s(th2);
                m324a(th2);
            }
        }

        @Override // p446h.AbstractC7322f
        /* renamed from: d */
        public void mo322d(AbstractC7318e abstractC7318e, IOException iOException) {
            m324a(iOException);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.n$b */
    /* loaded from: classes2.dex */
    public static final class C7719b extends AbstractC7323f0 {

        /* renamed from: a */
        private final AbstractC7323f0 f30487a;

        /* renamed from: b */
        private final AbstractC7588h f30488b;
        @Nullable

        /* renamed from: c */
        IOException f30489c;

        /* renamed from: k.n$b$a */
        /* loaded from: classes2.dex */
        class C7720a extends AbstractC7592k {
            C7720a(AbstractC7570b0 abstractC7570b0) {
                super(abstractC7570b0);
            }

            @Override // p460i.AbstractC7592k, p460i.AbstractC7570b0
            /* renamed from: c */
            public long mo320c(C7584f c7584f, long j) {
                try {
                    return super.mo320c(c7584f, j);
                } catch (IOException e) {
                    C7719b.this.f30489c = e;
                    throw e;
                }
            }
        }

        C7719b(AbstractC7323f0 abstractC7323f0) {
            this.f30487a = abstractC7323f0;
            this.f30488b = C7597p.m568d(new C7720a(abstractC7323f0.source()));
        }

        /* renamed from: b */
        void m321b() {
            IOException iOException = this.f30489c;
            if (iOException == null) {
                return;
            }
            throw iOException;
        }

        @Override // p446h.AbstractC7323f0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f30487a.close();
        }

        @Override // p446h.AbstractC7323f0
        public long contentLength() {
            return this.f30487a.contentLength();
        }

        @Override // p446h.AbstractC7323f0
        public C7560y contentType() {
            return this.f30487a.contentType();
        }

        @Override // p446h.AbstractC7323f0
        public AbstractC7588h source() {
            return this.f30488b;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.n$c */
    /* loaded from: classes2.dex */
    public static final class C7721c extends AbstractC7323f0 {
        @Nullable

        /* renamed from: a */
        private final C7560y f30491a;

        /* renamed from: b */
        private final long f30492b;

        C7721c(@Nullable C7560y c7560y, long j) {
            this.f30491a = c7560y;
            this.f30492b = j;
        }

        @Override // p446h.AbstractC7323f0
        public long contentLength() {
            return this.f30492b;
        }

        @Override // p446h.AbstractC7323f0
        public C7560y contentType() {
            return this.f30491a;
        }

        @Override // p446h.AbstractC7323f0
        public AbstractC7588h source() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7717n(C7747s c7747s, Object[] objArr, AbstractC7318e.AbstractC7319a abstractC7319a, AbstractC7696h<AbstractC7323f0, T> abstractC7696h) {
        this.f30477a = c7747s;
        this.f30478b = objArr;
        this.f30479c = abstractC7319a;
        this.f30480d = abstractC7696h;
    }

    /* renamed from: b */
    private AbstractC7318e m328b() {
        AbstractC7318e mo1622a = this.f30479c.mo1622a(this.f30477a.m282a(this.f30478b));
        Objects.requireNonNull(mo1622a, "Call.Factory returned null.");
        return mo1622a;
    }

    @GuardedBy("this")
    /* renamed from: c */
    private AbstractC7318e m327c() {
        AbstractC7318e abstractC7318e = this.f30482f;
        if (abstractC7318e != null) {
            return abstractC7318e;
        }
        Throwable th = this.f30483g;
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
            AbstractC7318e m328b = m328b();
            this.f30482f = m328b;
            return m328b;
        } catch (IOException | Error | RuntimeException e) {
            C7756y.m226s(e);
            this.f30483g = e;
            throw e;
        }
    }

    @Override // p469k.AbstractC7686d
    /* renamed from: S */
    public synchronized C7308c0 mo333S() {
        try {
        } catch (IOException e) {
            throw new RuntimeException("Unable to create request.", e);
        }
        return m327c().mo1339S();
    }

    @Override // p469k.AbstractC7686d
    /* renamed from: T */
    public boolean mo332T() {
        boolean z = true;
        if (this.f30481e) {
            return true;
        }
        synchronized (this) {
            AbstractC7318e abstractC7318e = this.f30482f;
            if (abstractC7318e == null || !abstractC7318e.mo1338T()) {
                z = false;
            }
        }
        return z;
    }

    @Override // p469k.AbstractC7686d
    /* renamed from: U */
    public C7749t<T> mo331U() {
        AbstractC7318e m327c;
        synchronized (this) {
            if (this.f30484h) {
                throw new IllegalStateException("Already executed.");
            }
            this.f30484h = true;
            m327c = m327c();
        }
        if (this.f30481e) {
            m327c.cancel();
        }
        return m326d(m327c.mo1337U());
    }

    @Override // p469k.AbstractC7686d
    /* renamed from: a */
    public C7717n<T> clone() {
        return new C7717n<>(this.f30477a, this.f30478b, this.f30479c, this.f30480d);
    }

    @Override // p469k.AbstractC7686d
    public void cancel() {
        AbstractC7318e abstractC7318e;
        this.f30481e = true;
        synchronized (this) {
            abstractC7318e = this.f30482f;
        }
        if (abstractC7318e != null) {
            abstractC7318e.cancel();
        }
    }

    /* renamed from: d */
    C7749t<T> m326d(C7320e0 c7320e0) {
        AbstractC7323f0 m1604b = c7320e0.m1604b();
        C7320e0 m1599c = c7320e0.m1610M().m1600b(new C7721c(m1604b.contentType(), m1604b.contentLength())).m1599c();
        int m1620C = m1599c.m1620C();
        if (m1620C < 200 || m1620C >= 300) {
            try {
                return C7749t.m268c(C7756y.m244a(m1604b), m1599c);
            } finally {
                m1604b.close();
            }
        } else if (m1620C == 204 || m1620C == 205) {
            m1604b.close();
            return C7749t.m265f(null, m1599c);
        } else {
            C7719b c7719b = new C7719b(m1604b);
            try {
                return C7749t.m265f(this.f30480d.mo318a(c7719b), m1599c);
            } catch (RuntimeException e) {
                c7719b.m321b();
                throw e;
            }
        }
    }

    @Override // p469k.AbstractC7686d
    /* renamed from: l */
    public void mo325l(AbstractC7689f<T> abstractC7689f) {
        AbstractC7318e abstractC7318e;
        Throwable th;
        Objects.requireNonNull(abstractC7689f, "callback == null");
        synchronized (this) {
            if (this.f30484h) {
                throw new IllegalStateException("Already executed.");
            }
            this.f30484h = true;
            abstractC7318e = this.f30482f;
            th = this.f30483g;
            if (abstractC7318e == null && th == null) {
                AbstractC7318e m328b = m328b();
                this.f30482f = m328b;
                abstractC7318e = m328b;
            }
        }
        if (th != null) {
            abstractC7689f.mo223a(this, th);
            return;
        }
        if (this.f30481e) {
            abstractC7318e.cancel();
        }
        abstractC7318e.mo1336V(new C7718a(abstractC7689f));
    }
}
