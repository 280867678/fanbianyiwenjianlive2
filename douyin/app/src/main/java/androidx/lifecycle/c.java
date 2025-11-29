package androidx.lifecycle;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: ComputableLiveData.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public abstract class c<T> {

    /* renamed from: a  reason: collision with root package name */
    final Executor f1384a;

    /* renamed from: b  reason: collision with root package name */
    final LiveData<T> f1385b;

    /* renamed from: c  reason: collision with root package name */
    final AtomicBoolean f1386c;

    /* renamed from: d  reason: collision with root package name */
    final AtomicBoolean f1387d;
    @VisibleForTesting
    final Runnable e;
    @VisibleForTesting
    final Runnable f;

    /* compiled from: ComputableLiveData.java */
    /* loaded from: classes.dex */
    class a extends LiveData<T> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.lifecycle.LiveData
        public void e() {
            c cVar = c.this;
            cVar.f1384a.execute(cVar.e);
        }
    }

    /* compiled from: ComputableLiveData.java */
    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        @WorkerThread
        public void run() {
            boolean z;
            do {
                if (c.this.f1387d.compareAndSet(false, true)) {
                    Object obj = null;
                    z = false;
                    while (c.this.f1386c.compareAndSet(true, false)) {
                        try {
                            obj = c.this.a();
                            z = true;
                        } finally {
                            c.this.f1387d.set(false);
                        }
                    }
                    if (z) {
                        c.this.f1385b.a((LiveData<T>) obj);
                    }
                } else {
                    z = false;
                }
                if (!z) {
                    return;
                }
            } while (c.this.f1386c.get());
        }
    }

    /* compiled from: ComputableLiveData.java */
    /* renamed from: androidx.lifecycle.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class RunnableC0042c implements Runnable {
        RunnableC0042c() {
        }

        @Override // java.lang.Runnable
        @MainThread
        public void run() {
            boolean c2 = c.this.f1385b.c();
            if (c.this.f1386c.compareAndSet(false, true) && c2) {
                c cVar = c.this;
                cVar.f1384a.execute(cVar.e);
            }
        }
    }

    public c() {
        this(b.a.a.b.a.b());
    }

    @WorkerThread
    protected abstract T a();

    @NonNull
    public LiveData<T> b() {
        return this.f1385b;
    }

    public void c() {
        b.a.a.b.a.c().b(this.f);
    }

    public c(@NonNull Executor executor) {
        this.f1386c = new AtomicBoolean(true);
        this.f1387d = new AtomicBoolean(false);
        this.e = new b();
        this.f = new RunnableC0042c();
        this.f1384a = executor;
        this.f1385b = new a();
    }
}
