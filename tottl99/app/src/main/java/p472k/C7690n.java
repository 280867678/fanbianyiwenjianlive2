package p472k;

import java.io.IOException;
import java.util.Objects;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;
import p448h.AbstractC7291e;
import p448h.AbstractC7295f;
import p448h.AbstractC7296f0;
import p448h.C7281c0;
import p448h.C7293e0;
import p448h.C7533y;
import p462i.AbstractC7543b0;
import p462i.AbstractC7561h;
import p462i.AbstractC7565k;
import p462i.C7557f;
import p462i.C7570p;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: k.n */
/* loaded from: classes2.dex */
public final class C7690n<T> implements AbstractC7659d<T> {

    /* renamed from: a */
    private final C7720s f27628a;

    /* renamed from: b */
    private final Object[] f27629b;

    /* renamed from: c */
    private final AbstractC7291e.AbstractC7292a f27630c;

    /* renamed from: d */
    private final AbstractC7669h<AbstractC7296f0, T> f27631d;

    /* renamed from: e */
    private volatile boolean f27632e;
    @GuardedBy("this")
    @Nullable

    /* renamed from: f */
    private AbstractC7291e f27633f;
    @GuardedBy("this")
    @Nullable

    /* renamed from: g */
    private Throwable f27634g;
    @GuardedBy("this")

    /* renamed from: h */
    private boolean f27635h;

    /* renamed from: k.n$a */
    /* loaded from: classes2.dex */
    class C7691a implements AbstractC7295f {

        /* renamed from: a */
        final /* synthetic */ AbstractC7662f f27636a;

        C7691a(AbstractC7662f abstractC7662f) {
            this.f27636a = abstractC7662f;
        }

        /* renamed from: a */
        private void m32509a(Throwable th) {
            try {
                this.f27636a.mo26291a(C7690n.this, th);
            } catch (Throwable th2) {
                C7729y.m32626s(th2);
                th2.printStackTrace();
            }
        }

        @Override // p448h.AbstractC7295f
        /* renamed from: c */
        public void mo20817c(AbstractC7291e abstractC7291e, C7293e0 c7293e0) {
            try {
                try {
                    this.f27636a.mo26292b(C7690n.this, C7690n.this.mo26313d(c7293e0));
                } catch (Throwable th) {
                    C7729y.m32626s(th);
                    th.printStackTrace();
                }
            } catch (Throwable th2) {
                C7729y.m32626s(th2);
                m32509a(th2);
            }
        }

        @Override // p448h.AbstractC7295f
        /* renamed from: d */
        public void mo20818d(AbstractC7291e abstractC7291e, IOException iOException) {
            m32509a(iOException);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.n$b */
    /* loaded from: classes2.dex */
    public static final class C7692b extends AbstractC7296f0 {

        /* renamed from: a */
        private final AbstractC7296f0 f27638a;

        /* renamed from: b */
        private final AbstractC7561h f27639b;
        @Nullable

        /* renamed from: c */
        IOException f27640c;

        /* renamed from: k.n$b$a */
        /* loaded from: classes2.dex */
        class C7693a extends AbstractC7565k {
            C7693a(AbstractC7543b0 abstractC7543b0) {
                super(abstractC7543b0);
            }

            @Override // p462i.AbstractC7565k, p462i.AbstractC7543b0
            /* renamed from: c */
            public long mo25333c(C7557f c7557f, long j) {
                try {
                    return super.mo25333c(c7557f, j);
                } catch (IOException e) {
                    C7692b.this.f27640c = e;
                    throw e;
                }
            }
        }

        C7692b(AbstractC7296f0 abstractC7296f0) {
            this.f27638a = abstractC7296f0;
            this.f27639b = C7570p.m32194d(new C7693a(abstractC7296f0.source()));
        }

        /* renamed from: b */
        void mo26314b() {
            IOException iOException = this.f27640c;
            if (iOException == null) {
                return;
            }
            throw iOException;
        }

        @Override // p448h.AbstractC7296f0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f27638a.close();
        }

        @Override // p448h.AbstractC7296f0
        public long contentLength() {
            return this.f27638a.contentLength();
        }

        @Override // p448h.AbstractC7296f0
        public C7533y contentType() {
            return this.f27638a.contentType();
        }

        @Override // p448h.AbstractC7296f0
        public AbstractC7561h source() {
            return this.f27639b;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k.n$c */
    /* loaded from: classes2.dex */
    public static final class C7694c extends AbstractC7296f0 {
        @Nullable

        /* renamed from: a */
        private final C7533y f27642a;

        /* renamed from: b */
        private final long f27643b;

        C7694c(@Nullable C7533y c7533y, long j) {
            this.f27642a = c7533y;
            this.f27643b = j;
        }

        @Override // p448h.AbstractC7296f0
        public long contentLength() {
            return this.f27643b;
        }

        @Override // p448h.AbstractC7296f0
        public C7533y contentType() {
            return this.f27642a;
        }

        @Override // p448h.AbstractC7296f0
        public AbstractC7561h source() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7690n(C7720s c7720s, Object[] objArr, AbstractC7291e.AbstractC7292a abstractC7292a, AbstractC7669h<AbstractC7296f0, T> abstractC7669h) {
        this.f27628a = c7720s;
        this.f27629b = objArr;
        this.f27630c = abstractC7292a;
        this.f27631d = abstractC7669h;
    }

    /* renamed from: b */
    private AbstractC7291e m32500b() {
        AbstractC7291e mo25087a = this.f27630c.mo25087a(this.f27628a.mo26344a(this.f27629b));
        Objects.requireNonNull(mo25087a, "Call.Factory returned null.");
        return mo25087a;
    }

    @GuardedBy("this")
    /* renamed from: c */
    private AbstractC7291e m32501c() {
        AbstractC7291e abstractC7291e = this.f27633f;
        if (abstractC7291e != null) {
            return abstractC7291e;
        }
        Throwable th = this.f27634g;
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
            AbstractC7291e m32500b = m32500b();
            this.f27633f = m32500b;
            return m32500b;
        } catch (IOException | Error | RuntimeException e) {
            C7729y.m32626s(e);
            this.f27634g = e;
            throw e;
        }
    }

    @Override // p472k.AbstractC7659d
    /* renamed from: S */
    public synchronized C7281c0 mo26282S() {
        try {
        } catch (IOException e) {
            throw new RuntimeException("Unable to create request.", e);
        }
        return m32501c().mo25232S();
    }

    @Override // p472k.AbstractC7659d
    /* renamed from: T */
    public boolean mo26283T() {
        boolean z = true;
        if (this.f27632e) {
            return true;
        }
        synchronized (this) {
            AbstractC7291e abstractC7291e = this.f27633f;
            if (abstractC7291e == null || !abstractC7291e.mo25233T()) {
                z = false;
            }
        }
        return z;
    }

    @Override // p472k.AbstractC7659d
    /* renamed from: U */
    public C7722t<T> mo26284U() {
        AbstractC7291e m32501c;
        synchronized (this) {
            if (this.f27635h) {
                throw new IllegalStateException("Already executed.");
            }
            this.f27635h = true;
            m32501c = m32501c();
        }
        if (this.f27632e) {
            m32501c.cancel();
        }
        return mo26313d(m32501c.mo25234U());
    }

    @Override // p472k.AbstractC7659d
    /* renamed from: a */
    public C7690n<T> clone() {
        return new C7690n<>(this.f27628a, this.f27629b, this.f27630c, this.f27631d);
    }

    @Override // p472k.AbstractC7659d
    public void cancel() {
        AbstractC7291e abstractC7291e;
        this.f27632e = true;
        synchronized (this) {
            abstractC7291e = this.f27633f;
        }
        if (abstractC7291e != null) {
            abstractC7291e.cancel();
        }
    }

    /* renamed from: d */
    C7722t<T> mo26313d(C7293e0 c7293e0) {
        AbstractC7296f0 mo25253b = c7293e0.mo25253b();
        C7293e0 mo25260c = c7293e0.mo25247M().mo25259b(new C7694c(mo25253b.contentType(), mo25253b.contentLength())).mo25260c();
        int mo25238C = mo25260c.mo25238C();
        if (mo25238C < 200 || mo25238C >= 300) {
            try {
                return C7722t.m32582c(C7729y.m32608a(mo25253b), mo25260c);
            } finally {
                mo25253b.close();
            }
        } else if (mo25238C == 204 || mo25238C == 205) {
            mo25253b.close();
            return C7722t.m32583f(null, mo25260c);
        } else {
            C7692b c7692b = new C7692b(mo25253b);
            try {
                return C7722t.m32583f(this.f27631d.mo21084a(c7692b), mo25260c);
            } catch (RuntimeException e) {
                c7692b.mo26314b();
                throw e;
            }
        }
    }

    @Override // p472k.AbstractC7659d
    /* renamed from: l */
    public void mo26287l(AbstractC7662f<T> abstractC7662f) {
        AbstractC7291e abstractC7291e;
        Throwable th;
        Objects.requireNonNull(abstractC7662f, "callback == null");
        synchronized (this) {
            if (this.f27635h) {
                throw new IllegalStateException("Already executed.");
            }
            this.f27635h = true;
            abstractC7291e = this.f27633f;
            th = this.f27634g;
            if (abstractC7291e == null && th == null) {
                AbstractC7291e m32500b = m32500b();
                this.f27633f = m32500b;
                abstractC7291e = m32500b;
            }
        }
        if (th != null) {
            abstractC7662f.mo26291a(this, th);
            return;
        }
        if (this.f27632e) {
            abstractC7291e.cancel();
        }
        abstractC7291e.mo25235V(new C7691a(abstractC7662f));
    }
}
