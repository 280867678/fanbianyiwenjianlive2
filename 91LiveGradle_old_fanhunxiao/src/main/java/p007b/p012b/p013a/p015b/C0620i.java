package p007b.p012b.p013a.p015b;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import p007b.p012b.p013a.C0692e;
import p007b.p012b.p013a.p015b.C0620i;

/* renamed from: b.b.a.b.i */
public class C0620i<T> extends C0619h implements AbstractC0614c<T> {

    /* renamed from: f */
    public C0692e f179f;

    /* renamed from: g */
    public Exception f180g;

    /* renamed from: h */
    public T f181h;

    /* renamed from: i */
    public boolean f182i;

    /* renamed from: j */
    public AbstractC0621a<T> f183j;

    /* access modifiers changed from: protected */
    /* renamed from: b.b.a.b.i$a */
    public interface AbstractC0621a<T> {
        /* renamed from: a */
        void mo11276a(Exception exc, T t, C0622b bVar);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: b.b.a.b.i$b */
    public static class C0622b {

        /* renamed from: a */
        public Exception f184a;

        /* renamed from: b */
        public Object f185b;

        /* renamed from: c */
        public AbstractC0621a f186c;

        /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: b.b.a.b.i$a */
        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public void mo11304a() {
            while (true) {
                AbstractC0621a aVar = this.f186c;
                if (aVar != 0) {
                    Exception exc = this.f184a;
                    Object obj = this.f185b;
                    this.f186c = null;
                    this.f184a = null;
                    this.f185b = null;
                    aVar.mo11276a(exc, obj, this);
                } else {
                    return;
                }
            }
        }
    }

    public C0620i() {
    }

    public C0620i(T t) {
        mo11294a((Object) t);
    }

    /* renamed from: a */
    public static /* synthetic */ AbstractFutureC0615d m117a(AbstractC0623j jVar, Object obj) {
        return new C0620i(jVar.mo11305a(obj));
    }

    /* renamed from: a */
    public static /* synthetic */ void m119a(C0620i iVar, AbstractC0624k kVar, Exception exc, Object obj, C0622b bVar) {
        if (exc != null) {
            iVar.mo11293a(exc, (Object) null, bVar);
            return;
        }
        try {
            iVar.mo11289a(kVar.mo11278a(obj), bVar);
        } catch (Exception e) {
            iVar.mo11293a(e, (Object) null, bVar);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m120a(C0620i iVar, Exception exc, Object obj) {
        CancellationException cancellationException = null;
        if (!mo11293a(exc, obj, (C0622b) null)) {
            cancellationException = new CancellationException();
        }
        iVar.mo11292a((Exception) cancellationException);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m121a(C0620i iVar, Exception exc, Object obj, C0622b bVar) {
        iVar.mo11293a(mo11293a(exc, obj, bVar) ? null : new CancellationException(), obj, bVar);
    }

    /* renamed from: a */
    public final AbstractFutureC0615d<T> mo11289a(AbstractFutureC0615d<T> dVar, C0622b bVar) {
        mo11284a((AbstractC0612a) dVar);
        C0620i iVar = new C0620i();
        if (dVar instanceof C0620i) {
            ((C0620i) dVar).mo11296b(bVar, new AbstractC0621a(iVar) {
                /* class p007b.p012b.p013a.p015b.$$Lambda$i$8oa6XnNl7rp9d6te7HwQ_AGO4c */
                private final /* synthetic */ C0620i f$1;

                {
                    this.f$1 = r2;
                }

                @Override // p007b.p012b.p013a.p015b.C0620i.AbstractC0621a
                /* renamed from: a */
                public final void mo11276a(Exception exc, Object obj, C0620i.C0622b bVar) {
                    C0620i.m3409lambda$8oa6XnNl7rp9d6te7HwQ_AGO4c(C0620i.this, this.f$1, exc, obj, bVar);
                }
            });
        } else {
            dVar.mo11282a(new AbstractC0616e(iVar) {
                /* class p007b.p012b.p013a.p015b.$$Lambda$i$5txuQUJTYO9EwUnbcgNzjiFPjAk */
                private final /* synthetic */ C0620i f$1;

                {
                    this.f$1 = r2;
                }

                @Override // p007b.p012b.p013a.p015b.AbstractC0616e
                /* renamed from: a */
                public final void mo11277a(Exception exc, Object obj) {
                    C0620i.lambda$5txuQUJTYO9EwUnbcgNzjiFPjAk(C0620i.this, this.f$1, exc, obj);
                }
            });
        }
        return iVar;
    }

    @Override // p007b.p012b.p013a.p015b.AbstractFutureC0615d
    /* renamed from: a */
    public <R> AbstractFutureC0615d<R> mo11281a(AbstractC0623j<R, T> jVar) {
        return mo11290a((AbstractC0624k) new AbstractC0624k() {
            /* class p007b.p012b.p013a.p015b.$$Lambda$zdisgViLrk_67euimrnnWXX1QKA */

            @Override // p007b.p012b.p013a.p015b.AbstractC0624k
            /* renamed from: a */
            public final AbstractFutureC0615d mo11278a(Object obj) {
                return C0620i.m117a(AbstractC0623j.this, obj);
            }
        });
    }

    /* renamed from: a */
    public <R> AbstractFutureC0615d<R> mo11290a(AbstractC0624k<R, T> kVar) {
        C0620i iVar = new C0620i();
        iVar.mo11284a((AbstractC0612a) this);
        mo11296b(null, new AbstractC0621a(kVar) {
            /* class p007b.p012b.p013a.p015b.$$Lambda$4wc1JztgN57XG3D4Yi6iuoY9Vo */
            private final /* synthetic */ AbstractC0624k f$1;

            {
                this.f$1 = r2;
            }

            @Override // p007b.p012b.p013a.p015b.C0620i.AbstractC0621a
            /* renamed from: a */
            public final void mo11276a(Exception exc, Object obj, C0620i.C0622b bVar) {
                C0620i.m119a(C0620i.this, this.f$1, exc, obj, bVar);
            }
        });
        return iVar;
    }

    @Override // p007b.p012b.p013a.p015b.AbstractFutureC0615d
    /* renamed from: a */
    public void mo11282a(AbstractC0616e<T> eVar) {
        if (eVar == null) {
            mo11296b(null, null);
        } else {
            mo11296b(null, new AbstractC0621a() {
                /* class p007b.p012b.p013a.p015b.$$Lambda$3lbbPSctBtC5ChHpRiLYjg7LSg */

                @Override // p007b.p012b.p013a.p015b.C0620i.AbstractC0621a
                /* renamed from: a */
                public final void mo11276a(Exception exc, Object obj, C0620i.C0622b bVar) {
                    C0620i.m118a(AbstractC0616e.this, exc, obj, bVar);
                }
            });
        }
    }

    /* renamed from: a */
    public final void mo11291a(C0622b bVar, AbstractC0621a<T> aVar) {
        if (!this.f182i && aVar != null) {
            boolean z = false;
            if (bVar == null) {
                z = true;
                bVar = new C0622b();
            }
            bVar.f186c = aVar;
            bVar.f184a = this.f180g;
            bVar.f185b = this.f181h;
            if (z) {
                bVar.mo11304a();
            }
        }
    }

    @Override // p007b.p012b.p013a.p015b.C0619h
    /* renamed from: a */
    public boolean mo11284a(AbstractC0612a aVar) {
        return super.mo11284a(aVar);
    }

    /* renamed from: a */
    public boolean mo11292a(Exception exc) {
        return mo11293a(exc, (Object) null, (C0622b) null);
    }

    /* renamed from: a */
    public final boolean mo11293a(Exception exc, T t, C0622b bVar) {
        synchronized (this) {
            if (!super.mo11287d()) {
                return false;
            }
            this.f181h = t;
            this.f180g = exc;
            mo11303h();
            mo11291a(bVar, mo11300g());
            return true;
        }
    }

    /* renamed from: a */
    public boolean mo11294a(T t) {
        return mo11293a((Exception) null, t, (C0622b) null);
    }

    /* renamed from: a */
    public final boolean mo11295a(boolean z) {
        AbstractC0621a<T> g;
        if (!super.cancel()) {
            return false;
        }
        synchronized (this) {
            this.f180g = new CancellationException();
            mo11303h();
            g = mo11300g();
            this.f182i = z;
        }
        mo11291a((C0622b) null, g);
        return true;
    }

    /* renamed from: b */
    public void mo11296b(C0622b bVar, AbstractC0621a<T> aVar) {
        synchronized (this) {
            this.f183j = aVar;
            if (isDone() || isCancelled()) {
                mo11291a(bVar, mo11300g());
            }
        }
    }

    @Override // p007b.p012b.p013a.p015b.C0619h, p007b.p012b.p013a.p015b.AbstractC0612a
    public boolean cancel() {
        return mo11295a(this.f182i);
    }

    public boolean cancel(boolean z) {
        return cancel();
    }

    /* renamed from: e */
    public C0692e mo11298e() {
        if (this.f179f == null) {
            this.f179f = new C0692e();
        }
        return this.f179f;
    }

    /* renamed from: f */
    public final T mo11299f() {
        Exception exc = this.f180g;
        if (exc == null) {
            return this.f181h;
        }
        throw new ExecutionException(exc);
    }

    /* renamed from: g */
    public final AbstractC0621a<T> mo11300g() {
        AbstractC0621a<T> aVar = this.f183j;
        this.f183j = null;
        return aVar;
    }

    @Override // java.util.concurrent.Future
    public T get() {
        synchronized (this) {
            if (!isCancelled()) {
                if (!isDone()) {
                    mo11298e().mo11424a();
                    return mo11299f();
                }
            }
            return mo11299f();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0017, code lost:
        if (r0.mo11425a(r2, r4) == false) goto L_0x001e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001d, code lost:
        return mo11299f();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0023, code lost:
        throw new java.util.concurrent.TimeoutException();
     */
    @Override // java.util.concurrent.Future
    public T get(long j, TimeUnit timeUnit) {
        synchronized (this) {
            if (!isCancelled()) {
                if (!isDone()) {
                    C0692e e = mo11298e();
                }
            }
            return mo11299f();
        }
    }

    /* renamed from: h */
    public void mo11303h() {
        C0692e eVar = this.f179f;
        if (eVar != null) {
            eVar.mo11426b();
            this.f179f = null;
        }
    }
}
