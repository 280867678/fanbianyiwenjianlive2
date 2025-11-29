package com.bumptech.glide.load.engine;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.core.i.h;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.h;
import com.bumptech.glide.load.engine.p;
import com.bumptech.glide.util.k;
import com.bumptech.glide.util.n.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: EngineJob.java */
/* loaded from: classes.dex */
class l<R> implements h.b<R>, a.f {
    private static final c M0 = new c();
    private boolean A0;
    private boolean B0;
    private boolean C0;
    private boolean D0;
    private u<?> E0;
    DataSource F0;
    private boolean G0;
    GlideException H0;
    private boolean I0;
    p<?> J0;
    private h<R> K0;
    private volatile boolean L0;
    final e o0;
    private final com.bumptech.glide.util.n.c p0;
    private final p.a q0;
    private final h.a<l<?>> r0;
    private final c s0;
    private final m t0;
    private final com.bumptech.glide.load.engine.b0.a u0;
    private final com.bumptech.glide.load.engine.b0.a v0;
    private final com.bumptech.glide.load.engine.b0.a w0;
    private final com.bumptech.glide.load.engine.b0.a x0;
    private final AtomicInteger y0;
    private com.bumptech.glide.load.c z0;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: EngineJob.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        private final com.bumptech.glide.request.h o0;

        a(com.bumptech.glide.request.h hVar) {
            this.o0 = hVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.o0.e()) {
                synchronized (l.this) {
                    if (l.this.o0.a(this.o0)) {
                        l.this.a(this.o0);
                    }
                    l.this.b();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: EngineJob.java */
    /* loaded from: classes.dex */
    public class b implements Runnable {
        private final com.bumptech.glide.request.h o0;

        b(com.bumptech.glide.request.h hVar) {
            this.o0 = hVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.o0.e()) {
                synchronized (l.this) {
                    if (l.this.o0.a(this.o0)) {
                        l.this.J0.c();
                        l.this.b(this.o0);
                        l.this.c(this.o0);
                    }
                    l.this.b();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EngineJob.java */
    @VisibleForTesting
    /* loaded from: classes.dex */
    public static class c {
        c() {
        }

        public <R> p<R> a(u<R> uVar, boolean z, com.bumptech.glide.load.c cVar, p.a aVar) {
            return new p<>(uVar, z, true, cVar, aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EngineJob.java */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        final com.bumptech.glide.request.h f3850a;

        /* renamed from: b  reason: collision with root package name */
        final Executor f3851b;

        d(com.bumptech.glide.request.h hVar, Executor executor) {
            this.f3850a = hVar;
            this.f3851b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.f3850a.equals(((d) obj).f3850a);
            }
            return false;
        }

        public int hashCode() {
            return this.f3850a.hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EngineJob.java */
    /* loaded from: classes.dex */
    public static final class e implements Iterable<d> {
        private final List<d> o0;

        e() {
            this(new ArrayList(2));
        }

        private static d c(com.bumptech.glide.request.h hVar) {
            return new d(hVar, com.bumptech.glide.util.e.a());
        }

        void a(com.bumptech.glide.request.h hVar, Executor executor) {
            this.o0.add(new d(hVar, executor));
        }

        void b(com.bumptech.glide.request.h hVar) {
            this.o0.remove(c(hVar));
        }

        void clear() {
            this.o0.clear();
        }

        boolean isEmpty() {
            return this.o0.isEmpty();
        }

        @Override // java.lang.Iterable
        @NonNull
        public Iterator<d> iterator() {
            return this.o0.iterator();
        }

        int size() {
            return this.o0.size();
        }

        e(List<d> list) {
            this.o0 = list;
        }

        boolean a(com.bumptech.glide.request.h hVar) {
            return this.o0.contains(c(hVar));
        }

        e a() {
            return new e(new ArrayList(this.o0));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(com.bumptech.glide.load.engine.b0.a aVar, com.bumptech.glide.load.engine.b0.a aVar2, com.bumptech.glide.load.engine.b0.a aVar3, com.bumptech.glide.load.engine.b0.a aVar4, m mVar, p.a aVar5, h.a<l<?>> aVar6) {
        this(aVar, aVar2, aVar3, aVar4, mVar, aVar5, aVar6, M0);
    }

    private com.bumptech.glide.load.engine.b0.a h() {
        if (this.B0) {
            return this.w0;
        }
        return this.C0 ? this.x0 : this.v0;
    }

    private boolean i() {
        return this.I0 || this.G0 || this.L0;
    }

    private synchronized void j() {
        if (this.z0 != null) {
            this.o0.clear();
            this.z0 = null;
            this.J0 = null;
            this.E0 = null;
            this.I0 = false;
            this.L0 = false;
            this.G0 = false;
            this.K0.a(false);
            this.K0 = null;
            this.H0 = null;
            this.F0 = null;
            this.r0.a(this);
        } else {
            throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    public synchronized l<R> a(com.bumptech.glide.load.c cVar, boolean z, boolean z2, boolean z3, boolean z4) {
        this.z0 = cVar;
        this.A0 = z;
        this.B0 = z2;
        this.C0 = z3;
        this.D0 = z4;
        return this;
    }

    public synchronized void b(h<R> hVar) {
        this.K0 = hVar;
        (hVar.g() ? this.u0 : h()).execute(hVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void c(com.bumptech.glide.request.h hVar) {
        boolean z;
        this.p0.a();
        this.o0.b(hVar);
        if (this.o0.isEmpty()) {
            a();
            if (!this.G0 && !this.I0) {
                z = false;
                if (z && this.y0.get() == 0) {
                    j();
                }
            }
            z = true;
            if (z) {
                j();
            }
        }
    }

    void d() {
        synchronized (this) {
            this.p0.a();
            if (this.L0) {
                j();
            } else if (this.o0.isEmpty()) {
                throw new IllegalStateException("Received an exception without any callbacks to notify");
            } else if (!this.I0) {
                this.I0 = true;
                com.bumptech.glide.load.c cVar = this.z0;
                e a2 = this.o0.a();
                a(a2.size() + 1);
                this.t0.a(this, cVar, null);
                Iterator<d> it = a2.iterator();
                while (it.hasNext()) {
                    d next = it.next();
                    next.f3851b.execute(new a(next.f3850a));
                }
                b();
            } else {
                throw new IllegalStateException("Already failed once");
            }
        }
    }

    void e() {
        synchronized (this) {
            this.p0.a();
            if (this.L0) {
                this.E0.recycle();
                j();
            } else if (this.o0.isEmpty()) {
                throw new IllegalStateException("Received a resource without any callbacks to notify");
            } else if (!this.G0) {
                this.J0 = this.s0.a(this.E0, this.A0, this.z0, this.q0);
                this.G0 = true;
                e a2 = this.o0.a();
                a(a2.size() + 1);
                this.t0.a(this, this.z0, this.J0);
                Iterator<d> it = a2.iterator();
                while (it.hasNext()) {
                    d next = it.next();
                    next.f3851b.execute(new b(next.f3850a));
                }
                b();
            } else {
                throw new IllegalStateException("Already have resource");
            }
        }
    }

    @Override // com.bumptech.glide.util.n.a.f
    @NonNull
    public com.bumptech.glide.util.n.c f() {
        return this.p0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean g() {
        return this.D0;
    }

    @VisibleForTesting
    l(com.bumptech.glide.load.engine.b0.a aVar, com.bumptech.glide.load.engine.b0.a aVar2, com.bumptech.glide.load.engine.b0.a aVar3, com.bumptech.glide.load.engine.b0.a aVar4, m mVar, p.a aVar5, h.a<l<?>> aVar6, c cVar) {
        this.o0 = new e();
        this.p0 = com.bumptech.glide.util.n.c.b();
        this.y0 = new AtomicInteger();
        this.u0 = aVar;
        this.v0 = aVar2;
        this.w0 = aVar3;
        this.x0 = aVar4;
        this.t0 = mVar;
        this.q0 = aVar5;
        this.r0 = aVar6;
        this.s0 = cVar;
    }

    @GuardedBy("this")
    void b(com.bumptech.glide.request.h hVar) {
        try {
            hVar.a(this.J0, this.F0);
        } catch (Throwable th) {
            throw new com.bumptech.glide.load.engine.b(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void a(com.bumptech.glide.request.h hVar, Executor executor) {
        this.p0.a();
        this.o0.a(hVar, executor);
        boolean z = true;
        if (this.G0) {
            a(1);
            executor.execute(new b(hVar));
        } else if (this.I0) {
            a(1);
            executor.execute(new a(hVar));
        } else {
            if (this.L0) {
                z = false;
            }
            k.a(z, "Cannot add callbacks to a cancelled EngineJob");
        }
    }

    void b() {
        p<?> pVar;
        synchronized (this) {
            this.p0.a();
            k.a(i(), "Not yet complete!");
            int decrementAndGet = this.y0.decrementAndGet();
            k.a(decrementAndGet >= 0, "Can't decrement below 0");
            if (decrementAndGet == 0) {
                pVar = this.J0;
                j();
            } else {
                pVar = null;
            }
        }
        if (pVar != null) {
            pVar.f();
        }
    }

    synchronized boolean c() {
        return this.L0;
    }

    @GuardedBy("this")
    void a(com.bumptech.glide.request.h hVar) {
        try {
            hVar.a(this.H0);
        } catch (Throwable th) {
            throw new com.bumptech.glide.load.engine.b(th);
        }
    }

    void a() {
        if (!i()) {
            this.L0 = true;
            this.K0.a();
            this.t0.a(this, this.z0);
        }
    }

    synchronized void a(int i) {
        k.a(i(), "Not yet complete!");
        if (this.y0.getAndAdd(i) == 0 && this.J0 != null) {
            this.J0.c();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.load.engine.h.b
    public void a(u<R> uVar, DataSource dataSource) {
        synchronized (this) {
            this.E0 = uVar;
            this.F0 = dataSource;
        }
        e();
    }

    @Override // com.bumptech.glide.load.engine.h.b
    public void a(GlideException glideException) {
        synchronized (this) {
            this.H0 = glideException;
        }
        d();
    }

    @Override // com.bumptech.glide.load.engine.h.b
    public void a(h<?> hVar) {
        h().execute(hVar);
    }
}
