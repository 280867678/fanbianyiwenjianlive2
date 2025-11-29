package retrofit2;

import java.io.IOException;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;
import okhttp3.AbstractC19979ae;
import okhttp3.AbstractC19999e;
import okhttp3.AbstractC20001f;
import okhttp3.C19971ab;
import okhttp3.C19977ad;
import okhttp3.C20160x;
import okio.AbstractC20178e;
import okio.AbstractC20181h;
import okio.C20173c;
import okio.C20188o;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: retrofit2.l */
/* loaded from: classes3.dex */
public final class C21775l<T> implements AbstractC21751c<T> {

    /* renamed from: a */
    private final C21804q f67465a;

    /* renamed from: b */
    private final Object[] f67466b;

    /* renamed from: c */
    private final AbstractC19999e.AbstractC20000a f67467c;

    /* renamed from: d */
    private final AbstractC21763g<AbstractC19979ae, T> f67468d;

    /* renamed from: e */
    private volatile boolean f67469e;
    @GuardedBy("this")
    @Nullable

    /* renamed from: f */
    private AbstractC19999e f67470f;
    @GuardedBy("this")
    @Nullable

    /* renamed from: g */
    private Throwable f67471g;
    @GuardedBy("this")

    /* renamed from: h */
    private boolean f67472h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C21775l(C21804q qVar, Object[] objArr, AbstractC19999e.AbstractC20000a aVar, AbstractC21763g<AbstractC19979ae, T> gVar) {
        this.f67465a = qVar;
        this.f67466b = objArr;
        this.f67467c = aVar;
        this.f67468d = gVar;
    }

    /* renamed from: g */
    public C21775l<T> mo351e() {
        return new C21775l<>(this.f67465a, this.f67466b, this.f67467c, this.f67468d);
    }

    @Override // retrofit2.AbstractC21751c
    /* renamed from: f */
    public synchronized C19971ab mo350f() {
        Throwable e;
        AbstractC19999e eVar = this.f67470f;
        if (eVar != null) {
            return eVar.mo8431a();
        } else if (this.f67471g == null) {
            try {
                AbstractC19999e h = m348h();
                this.f67470f = h;
                return h.mo8431a();
            } catch (IOException e2) {
                this.f67471g = e2;
                throw new RuntimeException("Unable to create request.", e2);
            } catch (Error e3) {
                e = e3;
                C21811u.m254a(e);
                this.f67471g = e;
                throw e;
            } catch (RuntimeException e4) {
                e = e4;
                C21811u.m254a(e);
                this.f67471g = e;
                throw e;
            }
        } else if (this.f67471g instanceof IOException) {
            throw new RuntimeException("Unable to create request.", this.f67471g);
        } else if (this.f67471g instanceof RuntimeException) {
            throw ((RuntimeException) this.f67471g);
        } else {
            throw ((Error) this.f67471g);
        }
    }

    @Override // retrofit2.AbstractC21751c
    /* renamed from: a */
    public void mo355a(final AbstractC21755e<T> eVar) {
        AbstractC19999e eVar2;
        Throwable th;
        C21811u.m255a(eVar, "callback == null");
        synchronized (this) {
            if (!this.f67472h) {
                this.f67472h = true;
                eVar2 = this.f67470f;
                th = this.f67471g;
                if (eVar2 == null && th == null) {
                    AbstractC19999e h = m348h();
                    this.f67470f = h;
                    eVar2 = h;
                }
            } else {
                throw new IllegalStateException("Already executed.");
            }
        }
        if (th != null) {
            eVar.mo365a(this, th);
            return;
        }
        if (this.f67469e) {
            eVar2.mo8428c();
        }
        eVar2.mo8430a(new AbstractC20001f() { // from class: retrofit2.l.1
            @Override // okhttp3.AbstractC20001f
            public void onResponse(AbstractC19999e eVar3, C19977ad adVar) {
                try {
                    try {
                        eVar.mo364a(C21775l.this, C21775l.this.m356a(adVar));
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                } catch (Throwable th3) {
                    C21811u.m254a(th3);
                    m347a(th3);
                }
            }

            @Override // okhttp3.AbstractC20001f
            public void onFailure(AbstractC19999e eVar3, IOException iOException) {
                m347a(iOException);
            }

            /* renamed from: a */
            private void m347a(Throwable th2) {
                try {
                    eVar.mo365a(C21775l.this, th2);
                } catch (Throwable th3) {
                    th3.printStackTrace();
                }
            }
        });
    }

    @Override // retrofit2.AbstractC21751c
    /* renamed from: b */
    public synchronized boolean mo354b() {
        return this.f67472h;
    }

    @Override // retrofit2.AbstractC21751c
    /* renamed from: a */
    public C21806r<T> mo357a() throws IOException {
        AbstractC19999e eVar;
        synchronized (this) {
            if (!this.f67472h) {
                this.f67472h = true;
                if (this.f67471g == null) {
                    eVar = this.f67470f;
                    if (eVar == null) {
                        try {
                            eVar = m348h();
                            this.f67470f = eVar;
                        } catch (IOException | Error | RuntimeException e) {
                            C21811u.m254a(e);
                            this.f67471g = e;
                            throw e;
                        }
                    }
                } else if (this.f67471g instanceof IOException) {
                    throw ((IOException) this.f67471g);
                } else if (this.f67471g instanceof RuntimeException) {
                    throw ((RuntimeException) this.f67471g);
                } else {
                    throw ((Error) this.f67471g);
                }
            } else {
                throw new IllegalStateException("Already executed.");
            }
        }
        if (this.f67469e) {
            eVar.mo8428c();
        }
        return m356a(eVar.mo8429b());
    }

    /* renamed from: h */
    private AbstractC19999e m348h() throws IOException {
        AbstractC19999e a = this.f67467c.mo7596a(this.f67465a.m310a(this.f67466b));
        if (a != null) {
            return a;
        }
        throw new NullPointerException("Call.Factory returned null.");
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    C21806r<T> m356a(C19977ad adVar) throws IOException {
        AbstractC19979ae h = adVar.m8531h();
        C19977ad a = adVar.m8530i().m8512a(new C21779b(h.mo344a(), h.mo343b())).m8521a();
        int c = a.m8536c();
        if (c < 200 || c >= 300) {
            try {
                C21806r<T> a2 = C21806r.m293a(C21811u.m243a(h), a);
                h.close();
                return a2;
            } catch (Throwable th) {
                h.close();
                throw th;
            }
        } else if (c == 204 || c == 205) {
            h.close();
            return C21806r.m295a((Object) null, a);
        } else {
            C21777a aVar = new C21777a(h);
            try {
                return C21806r.m295a(this.f67468d.convert(aVar), a);
            } catch (RuntimeException e) {
                aVar.m346h();
                throw e;
            }
        }
    }

    @Override // retrofit2.AbstractC21751c
    /* renamed from: c */
    public void mo353c() {
        AbstractC19999e eVar;
        this.f67469e = true;
        synchronized (this) {
            eVar = this.f67470f;
        }
        if (eVar != null) {
            eVar.mo8428c();
        }
    }

    @Override // retrofit2.AbstractC21751c
    /* renamed from: d */
    public boolean mo352d() {
        boolean z = true;
        if (this.f67469e) {
            return true;
        }
        synchronized (this) {
            if (this.f67470f == null || !this.f67470f.mo8426e()) {
                z = false;
            }
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: retrofit2.l$b */
    /* loaded from: classes3.dex */
    public static final class C21779b extends AbstractC19979ae {
        @Nullable

        /* renamed from: a */
        private final C20160x f67478a;

        /* renamed from: b */
        private final long f67479b;

        C21779b(@Nullable C20160x xVar, long j) {
            this.f67478a = xVar;
            this.f67479b = j;
        }

        @Override // okhttp3.AbstractC19979ae
        /* renamed from: a */
        public C20160x mo344a() {
            return this.f67478a;
        }

        @Override // okhttp3.AbstractC19979ae
        /* renamed from: b */
        public long mo343b() {
            return this.f67479b;
        }

        @Override // okhttp3.AbstractC19979ae
        /* renamed from: c */
        public AbstractC20178e mo342c() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: retrofit2.l$a */
    /* loaded from: classes3.dex */
    public static final class C21777a extends AbstractC19979ae {
        @Nullable

        /* renamed from: a */
        IOException f67475a;

        /* renamed from: b */
        private final AbstractC19979ae f67476b;

        C21777a(AbstractC19979ae aeVar) {
            this.f67476b = aeVar;
        }

        @Override // okhttp3.AbstractC19979ae
        /* renamed from: a */
        public C20160x mo344a() {
            return this.f67476b.mo344a();
        }

        @Override // okhttp3.AbstractC19979ae
        /* renamed from: b */
        public long mo343b() {
            return this.f67476b.mo343b();
        }

        @Override // okhttp3.AbstractC19979ae
        /* renamed from: c */
        public AbstractC20178e mo342c() {
            return C20188o.m7401a(new AbstractC20181h(this.f67476b.mo342c()) { // from class: retrofit2.l.a.1
                @Override // okio.AbstractC20181h, okio.AbstractC20204w
                /* renamed from: b */
                public long mo345b(C20173c cVar, long j) throws IOException {
                    try {
                        return super.mo345b(cVar, j);
                    } catch (IOException e) {
                        C21777a.this.f67475a = e;
                        throw e;
                    }
                }
            });
        }

        @Override // okhttp3.AbstractC19979ae, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f67476b.close();
        }

        /* renamed from: h */
        void m346h() throws IOException {
            IOException iOException = this.f67475a;
            if (iOException != null) {
                throw iOException;
            }
        }
    }
}
