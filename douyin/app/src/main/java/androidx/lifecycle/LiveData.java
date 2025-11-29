package androidx.lifecycle;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class LiveData<T> {
    static final int j = -1;
    static final Object k = new Object();

    /* renamed from: a  reason: collision with root package name */
    final Object f1371a;

    /* renamed from: b  reason: collision with root package name */
    private b.a.a.c.b<o<? super T>, LiveData<T>.c> f1372b;

    /* renamed from: c  reason: collision with root package name */
    int f1373c;

    /* renamed from: d  reason: collision with root package name */
    private volatile Object f1374d;
    volatile Object e;
    private int f;
    private boolean g;
    private boolean h;
    private final Runnable i;

    /* loaded from: classes.dex */
    class LifecycleBoundObserver extends LiveData<T>.c implements g {
        @NonNull
        final i s0;

        LifecycleBoundObserver(@NonNull i iVar, o<? super T> oVar) {
            super(oVar);
            this.s0 = iVar;
        }

        @Override // androidx.lifecycle.LiveData.c
        boolean a(i iVar) {
            return this.s0 == iVar;
        }

        @Override // androidx.lifecycle.LiveData.c
        boolean b() {
            return this.s0.getLifecycle().a().isAtLeast(Lifecycle.State.STARTED);
        }

        @Override // androidx.lifecycle.g
        public void onStateChanged(i iVar, Lifecycle.Event event) {
            if (this.s0.getLifecycle().a() == Lifecycle.State.DESTROYED) {
                LiveData.this.b((o) this.o0);
            } else {
                a(b());
            }
        }

        @Override // androidx.lifecycle.LiveData.c
        void a() {
            this.s0.getLifecycle().b(this);
        }
    }

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (LiveData.this.f1371a) {
                obj = LiveData.this.e;
                LiveData.this.e = LiveData.k;
            }
            LiveData.this.b((LiveData) obj);
        }
    }

    /* loaded from: classes.dex */
    private class b extends LiveData<T>.c {
        b(o<? super T> oVar) {
            super(oVar);
        }

        @Override // androidx.lifecycle.LiveData.c
        boolean b() {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public abstract class c {
        final o<? super T> o0;
        boolean p0;
        int q0 = -1;

        c(o<? super T> oVar) {
            this.o0 = oVar;
        }

        void a() {
        }

        void a(boolean z) {
            if (z != this.p0) {
                this.p0 = z;
                int i = 1;
                boolean z2 = LiveData.this.f1373c == 0;
                LiveData liveData = LiveData.this;
                int i2 = liveData.f1373c;
                if (!this.p0) {
                    i = -1;
                }
                liveData.f1373c = i2 + i;
                if (z2 && this.p0) {
                    LiveData.this.e();
                }
                LiveData liveData2 = LiveData.this;
                if (liveData2.f1373c == 0 && !this.p0) {
                    liveData2.f();
                }
                if (this.p0) {
                    LiveData.this.a(this);
                }
            }
        }

        boolean a(i iVar) {
            return false;
        }

        abstract boolean b();
    }

    public LiveData(T t) {
        this.f1371a = new Object();
        this.f1372b = new b.a.a.c.b<>();
        this.f1373c = 0;
        this.e = k;
        this.i = new a();
        this.f1374d = t;
        this.f = 0;
    }

    private void b(LiveData<T>.c cVar) {
        if (cVar.p0) {
            if (!cVar.b()) {
                cVar.a(false);
                return;
            }
            int i = cVar.q0;
            int i2 = this.f;
            if (i < i2) {
                cVar.q0 = i2;
                cVar.o0.a((Object) this.f1374d);
            }
        }
    }

    void a(@Nullable LiveData<T>.c cVar) {
        if (this.g) {
            this.h = true;
            return;
        }
        this.g = true;
        do {
            this.h = false;
            if (cVar == null) {
                b.a.a.c.b<o<? super T>, LiveData<T>.c>.d c2 = this.f1372b.c();
                while (c2.hasNext()) {
                    b((c) ((c) c2.next().getValue()));
                    if (this.h) {
                        break;
                    }
                }
            } else {
                b((c) cVar);
                cVar = null;
            }
        } while (this.h);
        this.g = false;
    }

    public boolean c() {
        return this.f1373c > 0;
    }

    public boolean d() {
        return this.f1372b.size() > 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void e() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void f() {
    }

    @MainThread
    public void b(@NonNull o<? super T> oVar) {
        a("removeObserver");
        LiveData<T>.c remove = this.f1372b.remove(oVar);
        if (remove != null) {
            remove.a();
            remove.a(false);
        }
    }

    public LiveData() {
        this.f1371a = new Object();
        this.f1372b = new b.a.a.c.b<>();
        this.f1373c = 0;
        this.e = k;
        this.i = new a();
        this.f1374d = k;
        this.f = -1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @MainThread
    public void b(T t) {
        a("setValue");
        this.f++;
        this.f1374d = t;
        a((c) null);
    }

    @MainThread
    public void a(@NonNull i iVar, @NonNull o<? super T> oVar) {
        a("observe");
        if (iVar.getLifecycle().a() != Lifecycle.State.DESTROYED) {
            LifecycleBoundObserver lifecycleBoundObserver = new LifecycleBoundObserver(iVar, oVar);
            LiveData<T>.c b2 = this.f1372b.b(oVar, lifecycleBoundObserver);
            if (b2 != null && !b2.a(iVar)) {
                throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
            } else if (b2 == null) {
                iVar.getLifecycle().a(lifecycleBoundObserver);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        return this.f;
    }

    @MainThread
    public void a(@NonNull o<? super T> oVar) {
        a("observeForever");
        b bVar = new b(oVar);
        LiveData<T>.c b2 = this.f1372b.b(oVar, bVar);
        if (b2 instanceof LifecycleBoundObserver) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        } else if (b2 == null) {
            bVar.a(true);
        }
    }

    @MainThread
    public void a(@NonNull i iVar) {
        a("removeObservers");
        Iterator<Map.Entry<o<? super T>, LiveData<T>.c>> it = this.f1372b.iterator();
        while (it.hasNext()) {
            Map.Entry<o<? super T>, LiveData<T>.c> next = it.next();
            if (next.getValue().a(iVar)) {
                b((o) next.getKey());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(T t) {
        boolean z;
        synchronized (this.f1371a) {
            z = this.e == k;
            this.e = t;
        }
        if (z) {
            b.a.a.b.a.c().c(this.i);
        }
    }

    @Nullable
    public T a() {
        T t = (T) this.f1374d;
        if (t != k) {
            return t;
        }
        return null;
    }

    static void a(String str) {
        if (!b.a.a.b.a.c().a()) {
            throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
        }
    }
}
