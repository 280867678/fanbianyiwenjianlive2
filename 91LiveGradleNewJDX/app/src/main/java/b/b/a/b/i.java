package b.b.a.b;

import b.b.a.C0085e;
import b.b.a.b.i;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes2.dex */
public class i<T> extends h implements c<T> {
    public C0085e f;
    public Exception g;
    public T h;
    public boolean i;
    public a<T> j;

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes2.dex */
    public interface a<T> {
        void a(Exception exc, T t, b bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public Exception f58a;

        /* renamed from: b  reason: collision with root package name */
        public Object f59b;
        public a c;

        /* JADX WARN: Multi-variable type inference failed */
        public void a() {
            while (true) {
                a aVar = this.c;
                if (aVar != 0) {
                    Exception exc = this.f58a;
                    Object obj = this.f59b;
                    this.c = null;
                    this.f58a = null;
                    this.f59b = null;
                    aVar.a(exc, obj, this);
                } else {
                    return;
                }
            }
        }
    }

    public i() {
    }

    public i(T t) {
        a((i<T>) t);
    }

    public static /* synthetic */ d a(j jVar, Object obj) {
        return new i(jVar.a(obj));
    }

    public static /* synthetic */ void a(i iVar, k kVar, Exception exc, Object obj, b bVar) {
        if (exc != null) {
            iVar.a(exc, (Exception) null, bVar);
            return;
        }
        try {
            iVar.a(kVar.a(obj), bVar);
        } catch (Exception e) {
            iVar.a(e, (Exception) null, bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void a(i iVar, Exception exc, Object obj) {
        CancellationException cancellationException = null;
        if (!a(exc, (Exception) obj, (b) null)) {
            cancellationException = new CancellationException();
        }
        iVar.a((Exception) cancellationException);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void a(i iVar, Exception exc, Object obj, b bVar) {
        iVar.a((Exception) (a(exc, (Exception) obj, bVar) ? null : new CancellationException()), (CancellationException) obj, bVar);
    }

    public final d<T> a(d<T> dVar, b bVar) {
        a((b.b.a.b.a) dVar);
        final i iVar = new i();
        if (dVar instanceof i) {
            ((i) dVar).b(bVar, new a() { // from class: b.b.a.b.-$$Lambda$i$8oa6XnNl7rp9d-6te7HwQ_AGO4c
                @Override // b.b.a.b.i.a
                public final void a(Exception exc, Object obj, i.b bVar2) {
                    i.this.a(iVar, exc, obj, bVar2);
                }
            });
        } else {
            dVar.a(new e() { // from class: b.b.a.b.-$$Lambda$i$5txuQUJTYO9EwUnbcgNzjiFPjAk
                @Override // b.b.a.b.e
                public final void a(Exception exc, Object obj) {
                    i.this.a(iVar, exc, obj);
                }
            });
        }
        return iVar;
    }

    @Override // b.b.a.b.d
    public <R> d<R> a(final j<R, T> jVar) {
        return a((k) new k() { // from class: b.b.a.b.-$$Lambda$zdisgViLrk_67euimrnnWXX1QKA
            @Override // b.b.a.b.k
            public final d a(Object obj) {
                return i.a(j.this, obj);
            }
        });
    }

    public <R> d<R> a(final k<R, T> kVar) {
        final i iVar = new i();
        iVar.a((b.b.a.b.a) this);
        b(null, new a() { // from class: b.b.a.b.-$$Lambda$4wc1JztgN57XG3D4Yi6iuoY-9Vo
            @Override // b.b.a.b.i.a
            public final void a(Exception exc, Object obj, i.b bVar) {
                i.a(i.this, kVar, exc, obj, bVar);
            }
        });
        return iVar;
    }

    @Override // b.b.a.b.d
    public void a(final e<T> eVar) {
        if (eVar == null) {
            b(null, null);
        } else {
            b(null, new a() { // from class: b.b.a.b.-$$Lambda$3lbbPSc-tBtC5ChHpRiLYjg7LSg
                @Override // b.b.a.b.i.a
                public final void a(Exception exc, Object obj, i.b bVar) {
                    e.this.a(exc, obj);
                }
            });
        }
    }

    public final void a(b bVar, a<T> aVar) {
        if (!this.i && aVar != null) {
            boolean z = false;
            if (bVar == null) {
                z = true;
                bVar = new b();
            }
            bVar.c = aVar;
            bVar.f58a = this.g;
            bVar.f59b = this.h;
            if (z) {
                bVar.a();
            }
        }
    }

    @Override // b.b.a.b.h
    public boolean a(b.b.a.b.a aVar) {
        return super.a(aVar);
    }

    public boolean a(Exception exc) {
        return a(exc, (Exception) null, (b) null);
    }

    public final boolean a(Exception exc, T t, b bVar) {
        synchronized (this) {
            if (!super.d()) {
                return false;
            }
            this.h = t;
            this.g = exc;
            h();
            a(bVar, g());
            return true;
        }
    }

    public boolean a(T t) {
        return a((Exception) null, (Exception) t, (b) null);
    }

    public final boolean a(boolean z) {
        a<T> g;
        if (!super.cancel()) {
            return false;
        }
        synchronized (this) {
            this.g = new CancellationException();
            h();
            g = g();
            this.i = z;
        }
        a((b) null, g);
        return true;
    }

    public void b(b bVar, a<T> aVar) {
        synchronized (this) {
            this.j = aVar;
            if (isDone() || isCancelled()) {
                a(bVar, g());
            }
        }
    }

    @Override // b.b.a.b.h, b.b.a.b.a
    public boolean cancel() {
        return a(this.i);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return cancel();
    }

    public C0085e e() {
        if (this.f == null) {
            this.f = new C0085e();
        }
        return this.f;
    }

    public final T f() {
        Exception exc = this.g;
        if (exc == null) {
            return this.h;
        }
        throw new ExecutionException(exc);
    }

    public final a<T> g() {
        a<T> aVar = this.j;
        this.j = null;
        return aVar;
    }

    @Override // java.util.concurrent.Future
    public T get() {
        synchronized (this) {
            if (!isCancelled() && !isDone()) {
                e().a();
                return f();
            }
            return f();
        }
    }

    @Override // java.util.concurrent.Future
    public T get(long j, TimeUnit timeUnit) {
        synchronized (this) {
            if (!isCancelled() && !isDone()) {
                C0085e e = e();
                if (e.a(j, timeUnit)) {
                    return f();
                }
                throw new TimeoutException();
            }
            return f();
        }
    }

    public void h() {
        C0085e eVar = this.f;
        if (eVar != null) {
            eVar.b();
            this.f = null;
        }
    }
}
