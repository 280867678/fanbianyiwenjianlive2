package androidx.work.impl.utils.r;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: AbstractFuture.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public abstract class a<V> implements c.c.b.a.a.a<V> {
    static final boolean r0 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    private static final Logger s0 = Logger.getLogger(a.class.getName());
    private static final long t0 = 1000;
    static final b u0;
    private static final Object v0;
    @Nullable
    volatile Object o0;
    @Nullable
    volatile e p0;
    @Nullable
    volatile i q0;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbstractFuture.java */
    /* loaded from: classes.dex */
    public static abstract class b {
        private b() {
        }

        abstract void a(i iVar, i iVar2);

        abstract void a(i iVar, Thread thread);

        abstract boolean a(a<?> aVar, e eVar, e eVar2);

        abstract boolean a(a<?> aVar, i iVar, i iVar2);

        abstract boolean a(a<?> aVar, Object obj, Object obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbstractFuture.java */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: c  reason: collision with root package name */
        static final c f2382c;

        /* renamed from: d  reason: collision with root package name */
        static final c f2383d;

        /* renamed from: a  reason: collision with root package name */
        final boolean f2384a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        final Throwable f2385b;

        static {
            if (a.r0) {
                f2383d = null;
                f2382c = null;
                return;
            }
            f2383d = new c(false, null);
            f2382c = new c(true, null);
        }

        c(boolean z, @Nullable Throwable th) {
            this.f2384a = z;
            this.f2385b = th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbstractFuture.java */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: b  reason: collision with root package name */
        static final d f2386b = new d(new C0074a("Failure occurred while trying to finish a future."));

        /* renamed from: a  reason: collision with root package name */
        final Throwable f2387a;

        /* compiled from: AbstractFuture.java */
        /* renamed from: androidx.work.impl.utils.r.a$d$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0074a extends Throwable {
            C0074a(String str) {
                super(str);
            }

            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        d(Throwable th) {
            this.f2387a = (Throwable) a.b(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbstractFuture.java */
    /* loaded from: classes.dex */
    public static final class e {

        /* renamed from: d  reason: collision with root package name */
        static final e f2388d = new e(null, null);

        /* renamed from: a  reason: collision with root package name */
        final Runnable f2389a;

        /* renamed from: b  reason: collision with root package name */
        final Executor f2390b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        e f2391c;

        e(Runnable runnable, Executor executor) {
            this.f2389a = runnable;
            this.f2390b = executor;
        }
    }

    /* compiled from: AbstractFuture.java */
    /* loaded from: classes.dex */
    private static final class f extends b {

        /* renamed from: a  reason: collision with root package name */
        final AtomicReferenceFieldUpdater<i, Thread> f2392a;

        /* renamed from: b  reason: collision with root package name */
        final AtomicReferenceFieldUpdater<i, i> f2393b;

        /* renamed from: c  reason: collision with root package name */
        final AtomicReferenceFieldUpdater<a, i> f2394c;

        /* renamed from: d  reason: collision with root package name */
        final AtomicReferenceFieldUpdater<a, e> f2395d;
        final AtomicReferenceFieldUpdater<a, Object> e;

        f(AtomicReferenceFieldUpdater<i, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<i, i> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<a, i> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<a, e> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<a, Object> atomicReferenceFieldUpdater5) {
            super();
            this.f2392a = atomicReferenceFieldUpdater;
            this.f2393b = atomicReferenceFieldUpdater2;
            this.f2394c = atomicReferenceFieldUpdater3;
            this.f2395d = atomicReferenceFieldUpdater4;
            this.e = atomicReferenceFieldUpdater5;
        }

        @Override // androidx.work.impl.utils.r.a.b
        void a(i iVar, Thread thread) {
            this.f2392a.lazySet(iVar, thread);
        }

        @Override // androidx.work.impl.utils.r.a.b
        void a(i iVar, i iVar2) {
            this.f2393b.lazySet(iVar, iVar2);
        }

        @Override // androidx.work.impl.utils.r.a.b
        boolean a(a<?> aVar, i iVar, i iVar2) {
            return this.f2394c.compareAndSet(aVar, iVar, iVar2);
        }

        @Override // androidx.work.impl.utils.r.a.b
        boolean a(a<?> aVar, e eVar, e eVar2) {
            return this.f2395d.compareAndSet(aVar, eVar, eVar2);
        }

        @Override // androidx.work.impl.utils.r.a.b
        boolean a(a<?> aVar, Object obj, Object obj2) {
            return this.e.compareAndSet(aVar, obj, obj2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbstractFuture.java */
    /* loaded from: classes.dex */
    public static final class g<V> implements Runnable {
        final a<V> o0;
        final c.c.b.a.a.a<? extends V> p0;

        g(a<V> aVar, c.c.b.a.a.a<? extends V> aVar2) {
            this.o0 = aVar;
            this.p0 = aVar2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.o0.o0 == this) {
                if (a.u0.a((a<?>) this.o0, (Object) this, a.b((c.c.b.a.a.a<?>) this.p0))) {
                    a.a((a<?>) this.o0);
                }
            }
        }
    }

    /* compiled from: AbstractFuture.java */
    /* loaded from: classes.dex */
    private static final class h extends b {
        h() {
            super();
        }

        @Override // androidx.work.impl.utils.r.a.b
        void a(i iVar, Thread thread) {
            iVar.f2397a = thread;
        }

        @Override // androidx.work.impl.utils.r.a.b
        void a(i iVar, i iVar2) {
            iVar.f2398b = iVar2;
        }

        @Override // androidx.work.impl.utils.r.a.b
        boolean a(a<?> aVar, i iVar, i iVar2) {
            synchronized (aVar) {
                if (aVar.q0 != iVar) {
                    return false;
                }
                aVar.q0 = iVar2;
                return true;
            }
        }

        @Override // androidx.work.impl.utils.r.a.b
        boolean a(a<?> aVar, e eVar, e eVar2) {
            synchronized (aVar) {
                if (aVar.p0 != eVar) {
                    return false;
                }
                aVar.p0 = eVar2;
                return true;
            }
        }

        @Override // androidx.work.impl.utils.r.a.b
        boolean a(a<?> aVar, Object obj, Object obj2) {
            synchronized (aVar) {
                if (aVar.o0 != obj) {
                    return false;
                }
                aVar.o0 = obj2;
                return true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbstractFuture.java */
    /* loaded from: classes.dex */
    public static final class i {

        /* renamed from: c  reason: collision with root package name */
        static final i f2396c = new i(false);
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        volatile Thread f2397a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        volatile i f2398b;

        i(boolean z) {
        }

        void a(i iVar) {
            a.u0.a(this, iVar);
        }

        i() {
            a.u0.a(this, Thread.currentThread());
        }

        void a() {
            Thread thread = this.f2397a;
            if (thread != null) {
                this.f2397a = null;
                LockSupport.unpark(thread);
            }
        }
    }

    static {
        b bVar;
        Throwable th;
        try {
            bVar = new f(AtomicReferenceFieldUpdater.newUpdater(i.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(i.class, i.class, "b"), AtomicReferenceFieldUpdater.newUpdater(a.class, i.class, "q0"), AtomicReferenceFieldUpdater.newUpdater(a.class, e.class, "p0"), AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "o0"));
            th = null;
        } catch (Throwable th2) {
            th = th2;
            bVar = new h();
        }
        u0 = bVar;
        if (th != null) {
            s0.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        v0 = new Object();
    }

    private void a(i iVar) {
        iVar.f2397a = null;
        while (true) {
            i iVar2 = this.q0;
            if (iVar2 != i.f2396c) {
                i iVar3 = null;
                while (iVar2 != null) {
                    i iVar4 = iVar2.f2398b;
                    if (iVar2.f2397a != null) {
                        iVar3 = iVar2;
                    } else if (iVar3 != null) {
                        iVar3.f2398b = iVar4;
                        if (iVar3.f2397a == null) {
                            break;
                        }
                    } else if (!u0.a((a<?>) this, iVar2, iVar4)) {
                        break;
                    }
                    iVar2 = iVar4;
                }
                return;
            }
            return;
        }
    }

    static Object b(c.c.b.a.a.a<?> aVar) {
        if (aVar instanceof a) {
            Object obj = ((a) aVar).o0;
            if (!(obj instanceof c)) {
                return obj;
            }
            c cVar = (c) obj;
            if (!cVar.f2384a) {
                return obj;
            }
            Throwable th = cVar.f2385b;
            return th != null ? new c(false, th) : c.f2383d;
        }
        boolean isCancelled = aVar.isCancelled();
        if ((!r0) && isCancelled) {
            return c.f2383d;
        }
        try {
            Object b2 = b((Future<Object>) aVar);
            return b2 == null ? v0 : b2;
        } catch (CancellationException e2) {
            if (isCancelled) {
                return new c(false, e2);
            }
            return new d(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + aVar, e2));
        } catch (ExecutionException e3) {
            return new d(e3.getCause());
        } catch (Throwable th2) {
            return new d(th2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private V c(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            throw a("Task was cancelled.", ((c) obj).f2385b);
        } else if (obj instanceof d) {
            throw new ExecutionException(((d) obj).f2387a);
        } else if (obj == v0) {
            return null;
        } else {
            return obj;
        }
    }

    private void e() {
        i iVar;
        do {
            iVar = this.q0;
        } while (!u0.a((a<?>) this, iVar, i.f2396c));
        while (iVar != null) {
            iVar.a();
            iVar = iVar.f2398b;
        }
    }

    protected void a() {
    }

    protected void b() {
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        c cVar;
        Object obj = this.o0;
        if (!(obj == null) && !(obj instanceof g)) {
            return false;
        }
        if (r0) {
            cVar = new c(z, new CancellationException("Future.cancel() was called."));
        } else if (z) {
            cVar = c.f2382c;
        } else {
            cVar = c.f2383d;
        }
        boolean z2 = false;
        Object obj2 = obj;
        a<V> aVar = this;
        while (true) {
            if (u0.a((a<?>) aVar, obj2, (Object) cVar)) {
                if (z) {
                    aVar.b();
                }
                a((a<?>) aVar);
                if (!(obj2 instanceof g)) {
                    return true;
                }
                c.c.b.a.a.a<? extends V> aVar2 = ((g) obj2).p0;
                if (aVar2 instanceof a) {
                    aVar = (a) aVar2;
                    obj2 = aVar.o0;
                    if (!(obj2 == null) && !(obj2 instanceof g)) {
                        return true;
                    }
                    z2 = true;
                } else {
                    aVar2.cancel(z);
                    return true;
                }
            } else {
                obj2 = aVar.o0;
                if (!(obj2 instanceof g)) {
                    return z2;
                }
            }
        }
    }

    protected final boolean d() {
        Object obj = this.o0;
        return (obj instanceof c) && ((c) obj).f2384a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x004c, code lost:
        java.util.concurrent.locks.LockSupport.parkNanos(r19, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
        if (java.lang.Thread.interrupted() != false) goto L_0x0075;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0055, code lost:
        r4 = r19.o0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0057, code lost:
        if (r4 == null) goto L_0x005b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0059, code lost:
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005b, code lost:
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0060, code lost:
        if ((r5 & (!(r4 instanceof androidx.work.impl.utils.r.a.g))) == false) goto L_0x0067;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0066, code lost:
        return c(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0067, code lost:
        r4 = r11 - java.lang.System.nanoTime();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006f, code lost:
        if (r4 >= 1000) goto L_0x004c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0071, code lost:
        a(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0075, code lost:
        a(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007d, code lost:
        throw new java.lang.InterruptedException();
     */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final V get(long r20, java.util.concurrent.TimeUnit r22) throws java.lang.InterruptedException, java.util.concurrent.TimeoutException, java.util.concurrent.ExecutionException {
        /*
            Method dump skipped, instructions count: 436
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.utils.r.a.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.o0 instanceof c;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.o0;
        return (!(obj instanceof g)) & (obj != null);
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            a(sb);
        } else {
            try {
                str = c();
            } catch (RuntimeException e2) {
                str = "Exception thrown from implementation: " + e2.getClass();
            }
            if (str != null && !str.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(str);
                sb.append("]");
            } else if (isDone()) {
                a(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    private String d(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    @Nullable
    protected String c() {
        Object obj = this.o0;
        if (obj instanceof g) {
            return "setFuture=[" + d(((g) obj).p0) + "]";
        } else if (!(this instanceof ScheduledFuture)) {
            return null;
        } else {
            return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
        }
    }

    @Override // c.c.b.a.a.a
    public final void a(Runnable runnable, Executor executor) {
        b(runnable);
        b(executor);
        e eVar = this.p0;
        if (eVar != e.f2388d) {
            e eVar2 = new e(runnable, executor);
            do {
                eVar2.f2391c = eVar;
                if (!u0.a((a<?>) this, eVar, eVar2)) {
                    eVar = this.p0;
                } else {
                    return;
                }
            } while (eVar != e.f2388d);
            b(runnable, executor);
        }
        b(runnable, executor);
    }

    private static <V> V b(Future<V> future) throws ExecutionException {
        V v;
        boolean z = false;
        while (true) {
            try {
                v = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return v;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean a(@Nullable V v) {
        if (v == null) {
            v = (V) v0;
        }
        if (!u0.a((a<?>) this, (Object) null, (Object) v)) {
            return false;
        }
        a((a<?>) this);
        return true;
    }

    private static void b(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            Logger logger = s0;
            Level level = Level.SEVERE;
            logger.log(level, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e2);
        }
    }

    @NonNull
    static <T> T b(@Nullable T t) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean a(Throwable th) {
        if (!u0.a((a<?>) this, (Object) null, (Object) new d((Throwable) b(th)))) {
            return false;
        }
        a((a<?>) this);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean a(c.c.b.a.a.a<? extends V> aVar) {
        d dVar;
        b(aVar);
        Object obj = this.o0;
        if (obj == null) {
            if (aVar.isDone()) {
                if (!u0.a((a<?>) this, (Object) null, b((c.c.b.a.a.a<?>) aVar))) {
                    return false;
                }
                a((a<?>) this);
                return true;
            }
            g gVar = new g(this, aVar);
            if (u0.a((a<?>) this, (Object) null, (Object) gVar)) {
                try {
                    aVar.a(gVar, androidx.work.impl.utils.r.b.INSTANCE);
                } catch (Throwable th) {
                    try {
                        dVar = new d(th);
                    } catch (Throwable unused) {
                        dVar = d.f2386b;
                    }
                    u0.a((a<?>) this, (Object) gVar, (Object) dVar);
                }
                return true;
            }
            obj = this.o0;
        }
        if (obj instanceof c) {
            aVar.cancel(((c) obj).f2384a);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [androidx.work.impl.utils.r.a$b] */
    /* JADX WARN: Type inference failed for: r4v0, types: [androidx.work.impl.utils.r.a<?>] */
    /* JADX WARN: Type inference failed for: r4v1, types: [androidx.work.impl.utils.r.a] */
    /* JADX WARN: Type inference failed for: r4v6, types: [androidx.work.impl.utils.r.a, androidx.work.impl.utils.r.a<V>] */
    static void a(a<?> aVar) {
        e eVar = null;
        while (true) {
            aVar.e();
            aVar.a();
            e a2 = aVar.a(eVar);
            while (a2 != null) {
                eVar = a2.f2391c;
                Runnable runnable = a2.f2389a;
                if (runnable instanceof g) {
                    g gVar = (g) runnable;
                    aVar = gVar.o0;
                    if (aVar.o0 == gVar) {
                        if (u0.a(aVar, gVar, b((c.c.b.a.a.a<?>) gVar.p0))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    b(runnable, a2.f2390b);
                }
                a2 = eVar;
            }
            return;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0030, code lost:
        java.util.concurrent.locks.LockSupport.park(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0037, code lost:
        if (java.lang.Thread.interrupted() != false) goto L_0x004b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0039, code lost:
        r0 = r6.o0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003b, code lost:
        if (r0 == null) goto L_0x003f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003d, code lost:
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003f, code lost:
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0044, code lost:
        if ((r4 & (!(r0 instanceof androidx.work.impl.utils.r.a.g))) == false) goto L_0x0030;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004a, code lost:
        return c(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004b, code lost:
        a(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0053, code lost:
        throw new java.lang.InterruptedException();
     */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final V get() throws java.lang.InterruptedException, java.util.concurrent.ExecutionException {
        /*
            r6 = this;
            boolean r0 = java.lang.Thread.interrupted()
            if (r0 != 0) goto L_0x0061
            java.lang.Object r0 = r6.o0
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x000e
            r3 = 1
            goto L_0x000f
        L_0x000e:
            r3 = 0
        L_0x000f:
            boolean r4 = r0 instanceof androidx.work.impl.utils.r.a.g
            r4 = r4 ^ r2
            r3 = r3 & r4
            if (r3 == 0) goto L_0x001a
            java.lang.Object r0 = r6.c(r0)
            return r0
        L_0x001a:
            androidx.work.impl.utils.r.a$i r0 = r6.q0
            androidx.work.impl.utils.r.a$i r3 = androidx.work.impl.utils.r.a.i.f2396c
            if (r0 == r3) goto L_0x005a
            androidx.work.impl.utils.r.a$i r3 = new androidx.work.impl.utils.r.a$i
            r3.<init>()
        L_0x0025:
            r3.a(r0)
            androidx.work.impl.utils.r.a$b r4 = androidx.work.impl.utils.r.a.u0
            boolean r0 = r4.a(r6, r0, r3)
            if (r0 == 0) goto L_0x0054
        L_0x0030:
            java.util.concurrent.locks.LockSupport.park(r6)
            boolean r0 = java.lang.Thread.interrupted()
            if (r0 != 0) goto L_0x004b
            java.lang.Object r0 = r6.o0
            if (r0 == 0) goto L_0x003f
            r4 = 1
            goto L_0x0040
        L_0x003f:
            r4 = 0
        L_0x0040:
            boolean r5 = r0 instanceof androidx.work.impl.utils.r.a.g
            r5 = r5 ^ r2
            r4 = r4 & r5
            if (r4 == 0) goto L_0x0030
            java.lang.Object r0 = r6.c(r0)
            return r0
        L_0x004b:
            r6.a(r3)
            java.lang.InterruptedException r0 = new java.lang.InterruptedException
            r0.<init>()
            throw r0
        L_0x0054:
            androidx.work.impl.utils.r.a$i r0 = r6.q0
            androidx.work.impl.utils.r.a$i r4 = androidx.work.impl.utils.r.a.i.f2396c
            if (r0 != r4) goto L_0x0025
        L_0x005a:
            java.lang.Object r0 = r6.o0
            java.lang.Object r0 = r6.c(r0)
            return r0
        L_0x0061:
            java.lang.InterruptedException r0 = new java.lang.InterruptedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.utils.r.a.get():java.lang.Object");
    }

    final void a(@Nullable Future<?> future) {
        if ((future != null) && isCancelled()) {
            future.cancel(d());
        }
    }

    private e a(e eVar) {
        e eVar2;
        do {
            eVar2 = this.p0;
        } while (!u0.a((a<?>) this, eVar2, e.f2388d));
        e eVar3 = eVar;
        e eVar4 = eVar2;
        while (eVar4 != null) {
            e eVar5 = eVar4.f2391c;
            eVar4.f2391c = eVar3;
            eVar3 = eVar4;
            eVar4 = eVar5;
        }
        return eVar3;
    }

    private void a(StringBuilder sb) {
        try {
            Object b2 = b((Future<Object>) this);
            sb.append("SUCCESS, result=[");
            sb.append(d(b2));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e2) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e2.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e3) {
            sb.append("FAILURE, cause=[");
            sb.append(e3.getCause());
            sb.append("]");
        }
    }

    private static CancellationException a(@Nullable String str, @Nullable Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }
}
