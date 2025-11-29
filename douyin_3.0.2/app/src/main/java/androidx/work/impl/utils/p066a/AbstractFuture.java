package androidx.work.impl.utils.p066a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.google.p157a.p158a.p159a.ListenableFuture;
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

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.utils.a.a */
/* loaded from: classes.dex */
public abstract class AbstractFuture<V> implements ListenableFuture<V> {

    /* renamed from: b */
    static final AbstractC1191a f8448b;

    /* renamed from: g */
    private static final long f8450g = 1000;

    /* renamed from: h */
    private static final Object f8451h;
    @Nullable

    /* renamed from: c */
    volatile Object f8452c;
    @Nullable

    /* renamed from: d */
    volatile C1195d f8453d;
    @Nullable

    /* renamed from: e */
    volatile C1199h f8454e;

    /* renamed from: a */
    static final boolean f8447a = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* renamed from: f */
    private static final Logger f8449f = Logger.getLogger(AbstractFuture.class.getName());

    /* renamed from: a */
    protected void m30606a() {
    }

    /* renamed from: c */
    protected void m30594c() {
    }

    static {
        Throwable th;
        AbstractC1191a aVar;
        try {
            aVar = new C1196e(AtomicReferenceFieldUpdater.newUpdater(C1199h.class, Thread.class, "b"), AtomicReferenceFieldUpdater.newUpdater(C1199h.class, C1199h.class, "c"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, C1199h.class, "e"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, C1195d.class, "d"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, Object.class, "c"));
            th = null;
        } catch (Throwable th2) {
            th = th2;
            aVar = new C1198g();
        }
        f8448b = aVar;
        if (th != null) {
            f8449f.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f8451h = new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbstractFuture.java */
    /* renamed from: androidx.work.impl.utils.a.a$h */
    /* loaded from: classes.dex */
    public static final class C1199h {

        /* renamed from: a */
        static final C1199h f8472a = new C1199h(false);
        @Nullable

        /* renamed from: b */
        volatile Thread f8473b;
        @Nullable

        /* renamed from: c */
        volatile C1199h f8474c;

        C1199h(boolean z) {
        }

        C1199h() {
            AbstractFuture.f8448b.mo30588a(this, Thread.currentThread());
        }

        /* renamed from: a */
        void m30583a(C1199h hVar) {
            AbstractFuture.f8448b.mo30589a(this, hVar);
        }

        /* renamed from: a */
        void m30584a() {
            Thread thread = this.f8473b;
            if (thread != null) {
                this.f8473b = null;
                LockSupport.unpark(thread);
            }
        }
    }

    /* renamed from: a */
    private void m30604a(C1199h hVar) {
        hVar.f8473b = null;
        while (true) {
            C1199h hVar2 = this.f8454e;
            if (hVar2 != C1199h.f8472a) {
                C1199h hVar3 = null;
                while (hVar2 != null) {
                    C1199h hVar4 = hVar2.f8474c;
                    if (hVar2.f8473b != null) {
                        hVar3 = hVar2;
                    } else if (hVar3 != null) {
                        hVar3.f8474c = hVar4;
                        if (hVar3.f8473b == null) {
                            break;
                        }
                    } else if (!f8448b.mo30586a((AbstractFuture<?>) this, hVar2, hVar4)) {
                        break;
                    }
                    hVar2 = hVar4;
                }
                return;
            }
            return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbstractFuture.java */
    /* renamed from: androidx.work.impl.utils.a.a$d */
    /* loaded from: classes.dex */
    public static final class C1195d {

        /* renamed from: a */
        static final C1195d f8461a = new C1195d(null, null);

        /* renamed from: b */
        final Runnable f8462b;

        /* renamed from: c */
        final Executor f8463c;
        @Nullable

        /* renamed from: d */
        C1195d f8464d;

        C1195d(Runnable runnable, Executor executor) {
            this.f8462b = runnable;
            this.f8463c = executor;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbstractFuture.java */
    /* renamed from: androidx.work.impl.utils.a.a$c */
    /* loaded from: classes.dex */
    public static final class C1193c {

        /* renamed from: a */
        static final C1193c f8459a = new C1193c(new Throwable("Failure occurred while trying to finish a future.") { // from class: androidx.work.impl.utils.a.a.c.1
            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        });

        /* renamed from: b */
        final Throwable f8460b;

        C1193c(Throwable th) {
            this.f8460b = (Throwable) AbstractFuture.m30597b(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbstractFuture.java */
    /* renamed from: androidx.work.impl.utils.a.a$b */
    /* loaded from: classes.dex */
    public static final class C1192b {

        /* renamed from: a */
        static final C1192b f8455a;

        /* renamed from: b */
        static final C1192b f8456b;

        /* renamed from: c */
        final boolean f8457c;
        @Nullable

        /* renamed from: d */
        final Throwable f8458d;

        static {
            if (AbstractFuture.f8447a) {
                f8456b = null;
                f8455a = null;
                return;
            }
            f8456b = new C1192b(false, null);
            f8455a = new C1192b(true, null);
        }

        C1192b(boolean z, @Nullable Throwable th) {
            this.f8457c = z;
            this.f8458d = th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbstractFuture.java */
    /* renamed from: androidx.work.impl.utils.a.a$f */
    /* loaded from: classes.dex */
    public static final class RunnableC1197f<V> implements Runnable {

        /* renamed from: a */
        final AbstractFuture<V> f8470a;

        /* renamed from: b */
        final ListenableFuture<? extends V> f8471b;

        RunnableC1197f(AbstractFuture<V> aVar, ListenableFuture<? extends V> aVar2) {
            this.f8470a = aVar;
            this.f8471b = aVar2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f8470a.f8452c == this) {
                if (AbstractFuture.f8448b.mo30585a((AbstractFuture<?>) this.f8470a, (Object) this, AbstractFuture.m30598b((ListenableFuture<?>) this.f8471b))) {
                    AbstractFuture.m30603a((AbstractFuture<?>) this.f8470a);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0050, code lost:
        java.util.concurrent.locks.LockSupport.parkNanos(r17, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0057, code lost:
        if (java.lang.Thread.interrupted() != false) goto L_0x007d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0059, code lost:
        r4 = r17.f8452c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005b, code lost:
        if (r4 == null) goto L_0x005f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005d, code lost:
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005f, code lost:
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0062, code lost:
        if ((r4 instanceof androidx.work.impl.utils.p066a.AbstractFuture.RunnableC1197f) != false) goto L_0x0066;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0064, code lost:
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0066, code lost:
        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0068, code lost:
        if ((r5 & r6) == false) goto L_0x006f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x006e, code lost:
        return m30593c(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x006f, code lost:
        r4 = r11 - java.lang.System.nanoTime();
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0077, code lost:
        if (r4 >= 1000) goto L_0x0050;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0079, code lost:
        m30604a(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x007d, code lost:
        m30604a(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0085, code lost:
        throw new java.lang.InterruptedException();
     */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final V get(long r18, java.util.concurrent.TimeUnit r20) throws java.lang.InterruptedException, java.util.concurrent.TimeoutException, java.util.concurrent.ExecutionException {
        /*
            Method dump skipped, instructions count: 451
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.utils.p066a.AbstractFuture.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0034, code lost:
        java.util.concurrent.locks.LockSupport.park(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003b, code lost:
        if (java.lang.Thread.interrupted() != false) goto L_0x0053;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003d, code lost:
        r0 = r6.f8452c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x003f, code lost:
        if (r0 == null) goto L_0x0043;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0041, code lost:
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0043, code lost:
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0046, code lost:
        if ((r0 instanceof androidx.work.impl.utils.p066a.AbstractFuture.RunnableC1197f) != false) goto L_0x004a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0048, code lost:
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x004a, code lost:
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x004c, code lost:
        if ((r4 & r5) == false) goto L_0x0034;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0052, code lost:
        return m30593c(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0053, code lost:
        m30604a(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x005b, code lost:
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
            if (r0 != 0) goto L_0x0069
            java.lang.Object r0 = r6.f8452c
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x000e
            r3 = 1
            goto L_0x000f
        L_0x000e:
            r3 = 0
        L_0x000f:
            boolean r4 = r0 instanceof androidx.work.impl.utils.p066a.AbstractFuture.RunnableC1197f
            if (r4 != 0) goto L_0x0015
            r4 = 1
            goto L_0x0016
        L_0x0015:
            r4 = 0
        L_0x0016:
            r3 = r3 & r4
            if (r3 == 0) goto L_0x001e
            java.lang.Object r0 = r6.m30593c(r0)
            return r0
        L_0x001e:
            androidx.work.impl.utils.a.a$h r0 = r6.f8454e
            androidx.work.impl.utils.a.a$h r3 = androidx.work.impl.utils.p066a.AbstractFuture.C1199h.f8472a
            if (r0 == r3) goto L_0x0062
            androidx.work.impl.utils.a.a$h r3 = new androidx.work.impl.utils.a.a$h
            r3.<init>()
        L_0x0029:
            r3.m30583a(r0)
            androidx.work.impl.utils.a.a$a r4 = androidx.work.impl.utils.p066a.AbstractFuture.f8448b
            boolean r0 = r4.mo30586a(r6, r0, r3)
            if (r0 == 0) goto L_0x005c
        L_0x0034:
            java.util.concurrent.locks.LockSupport.park(r6)
            boolean r0 = java.lang.Thread.interrupted()
            if (r0 != 0) goto L_0x0053
            java.lang.Object r0 = r6.f8452c
            if (r0 == 0) goto L_0x0043
            r4 = 1
            goto L_0x0044
        L_0x0043:
            r4 = 0
        L_0x0044:
            boolean r5 = r0 instanceof androidx.work.impl.utils.p066a.AbstractFuture.RunnableC1197f
            if (r5 != 0) goto L_0x004a
            r5 = 1
            goto L_0x004b
        L_0x004a:
            r5 = 0
        L_0x004b:
            r4 = r4 & r5
            if (r4 == 0) goto L_0x0034
            java.lang.Object r0 = r6.m30593c(r0)
            return r0
        L_0x0053:
            r6.m30604a(r3)
            java.lang.InterruptedException r0 = new java.lang.InterruptedException
            r0.<init>()
            throw r0
        L_0x005c:
            androidx.work.impl.utils.a.a$h r0 = r6.f8454e
            androidx.work.impl.utils.a.a$h r4 = androidx.work.impl.utils.p066a.AbstractFuture.C1199h.f8472a
            if (r0 != r4) goto L_0x0029
        L_0x0062:
            java.lang.Object r0 = r6.f8452c
            java.lang.Object r0 = r6.m30593c(r0)
            return r0
        L_0x0069:
            java.lang.InterruptedException r0 = new java.lang.InterruptedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.utils.p066a.AbstractFuture.get():java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    private V m30593c(Object obj) throws ExecutionException {
        if (obj instanceof C1192b) {
            throw m30602a("Task was cancelled.", ((C1192b) obj).f8458d);
        } else if (obj instanceof C1193c) {
            throw new ExecutionException(((C1193c) obj).f8460b);
        } else if (obj == f8451h) {
            return null;
        } else {
            return obj;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.f8452c;
        boolean z = true;
        boolean z2 = obj != null;
        if (obj instanceof RunnableC1197f) {
            z = false;
        }
        return z2 & z;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f8452c instanceof C1192b;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        Object obj = this.f8452c;
        if (!(obj == null) && !(obj instanceof RunnableC1197f)) {
            return false;
        }
        C1192b bVar = f8447a ? new C1192b(z, new CancellationException("Future.cancel() was called.")) : z ? C1192b.f8455a : C1192b.f8456b;
        boolean z2 = false;
        Object obj2 = obj;
        AbstractFuture<V> aVar = this;
        while (true) {
            if (f8448b.mo30585a((AbstractFuture<?>) aVar, obj2, (Object) bVar)) {
                if (z) {
                    aVar.m30606a();
                }
                m30603a((AbstractFuture<?>) aVar);
                if (!(obj2 instanceof RunnableC1197f)) {
                    return true;
                }
                ListenableFuture<? extends V> aVar2 = ((RunnableC1197f) obj2).f8471b;
                if (aVar2 instanceof AbstractFuture) {
                    aVar = (AbstractFuture) aVar2;
                    obj2 = aVar.f8452c;
                    if (!(obj2 == null) && !(obj2 instanceof RunnableC1197f)) {
                        return true;
                    }
                    z2 = true;
                } else {
                    aVar2.cancel(z);
                    return true;
                }
            } else {
                obj2 = aVar.f8452c;
                if (!(obj2 instanceof RunnableC1197f)) {
                    return z2;
                }
            }
        }
    }

    /* renamed from: b */
    protected final boolean m30599b() {
        Object obj = this.f8452c;
        return (obj instanceof C1192b) && ((C1192b) obj).f8457c;
    }

    @Override // com.google.p157a.p158a.p159a.ListenableFuture
    /* renamed from: a */
    public final void mo23807a(Runnable runnable, Executor executor) {
        m30597b(runnable);
        m30597b(executor);
        C1195d dVar = this.f8453d;
        if (dVar != C1195d.f8461a) {
            C1195d dVar2 = new C1195d(runnable, executor);
            do {
                dVar2.f8464d = dVar;
                if (!f8448b.mo30587a((AbstractFuture<?>) this, dVar, dVar2)) {
                    dVar = this.f8453d;
                } else {
                    return;
                }
            } while (dVar != C1195d.f8461a);
            m30596b(runnable, executor);
        }
        m30596b(runnable, executor);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public boolean mo30581a(@Nullable V v) {
        if (v == null) {
            v = (V) f8451h;
        }
        if (!f8448b.mo30585a((AbstractFuture<?>) this, (Object) null, (Object) v)) {
            return false;
        }
        m30603a((AbstractFuture<?>) this);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public boolean mo30580a(Throwable th) {
        if (!f8448b.mo30585a((AbstractFuture<?>) this, (Object) null, (Object) new C1193c((Throwable) m30597b(th)))) {
            return false;
        }
        m30603a((AbstractFuture<?>) this);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public boolean mo30582a(ListenableFuture<? extends V> aVar) {
        C1193c cVar;
        m30597b(aVar);
        Object obj = this.f8452c;
        if (obj == null) {
            if (aVar.isDone()) {
                if (!f8448b.mo30585a((AbstractFuture<?>) this, (Object) null, m30598b((ListenableFuture<?>) aVar))) {
                    return false;
                }
                m30603a((AbstractFuture<?>) this);
                return true;
            }
            RunnableC1197f fVar = new RunnableC1197f(this, aVar);
            if (f8448b.mo30585a((AbstractFuture<?>) this, (Object) null, (Object) fVar)) {
                try {
                    aVar.mo23807a(fVar, DirectExecutor.INSTANCE);
                } catch (Throwable th) {
                    try {
                        cVar = new C1193c(th);
                    } catch (Throwable unused) {
                        cVar = C1193c.f8459a;
                    }
                    f8448b.mo30585a((AbstractFuture<?>) this, (Object) fVar, (Object) cVar);
                }
                return true;
            }
            obj = this.f8452c;
        }
        if (obj instanceof C1192b) {
            aVar.cancel(((C1192b) obj).f8457c);
        }
        return false;
    }

    /* renamed from: b */
    static Object m30598b(ListenableFuture<?> aVar) {
        if (aVar instanceof AbstractFuture) {
            Object obj = ((AbstractFuture) aVar).f8452c;
            if (!(obj instanceof C1192b)) {
                return obj;
            }
            C1192b bVar = (C1192b) obj;
            return bVar.f8457c ? bVar.f8458d != null ? new C1192b(false, bVar.f8458d) : C1192b.f8456b : obj;
        }
        boolean isCancelled = aVar.isCancelled();
        if ((!f8447a) && isCancelled) {
            return C1192b.f8456b;
        }
        try {
            Object b = m30595b((Future<Object>) aVar);
            return b == null ? f8451h : b;
        } catch (CancellationException e) {
            if (isCancelled) {
                return new C1192b(false, e);
            }
            return new C1193c(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + aVar, e));
        } catch (ExecutionException e2) {
            return new C1193c(e2.getCause());
        } catch (Throwable th) {
            return new C1193c(th);
        }
    }

    /* renamed from: b */
    private static <V> V m30595b(Future<V> future) throws ExecutionException {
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [androidx.work.impl.utils.a.a$a] */
    /* JADX WARN: Type inference failed for: r4v0, types: [androidx.work.impl.utils.a.a<?>] */
    /* JADX WARN: Type inference failed for: r4v1, types: [androidx.work.impl.utils.a.a] */
    /* JADX WARN: Type inference failed for: r4v6, types: [androidx.work.impl.utils.a.a, androidx.work.impl.utils.a.a<V>] */
    /* renamed from: a */
    static void m30603a(AbstractFuture<?> aVar) {
        C1195d dVar = null;
        while (true) {
            aVar.m30590e();
            aVar.m30594c();
            C1195d a = aVar.m30605a(dVar);
            while (a != null) {
                dVar = a.f8464d;
                Runnable runnable = a.f8462b;
                if (runnable instanceof RunnableC1197f) {
                    RunnableC1197f fVar = (RunnableC1197f) runnable;
                    aVar = fVar.f8470a;
                    if (aVar.f8452c == fVar) {
                        if (f8448b.mo30585a(aVar, fVar, m30598b((ListenableFuture<?>) fVar.f8471b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    m30596b(runnable, a.f8463c);
                }
                a = dVar;
            }
            return;
        }
    }

    /* renamed from: a */
    final void m30600a(@Nullable Future<?> future) {
        if ((future != null) && isCancelled()) {
            future.cancel(m30599b());
        }
    }

    /* renamed from: e */
    private void m30590e() {
        C1199h hVar;
        do {
            hVar = this.f8454e;
        } while (!f8448b.mo30586a((AbstractFuture<?>) this, hVar, C1199h.f8472a));
        while (hVar != null) {
            hVar.m30584a();
            hVar = hVar.f8474c;
        }
    }

    /* renamed from: a */
    private C1195d m30605a(C1195d dVar) {
        C1195d dVar2;
        do {
            dVar2 = this.f8453d;
        } while (!f8448b.mo30587a((AbstractFuture<?>) this, dVar2, C1195d.f8461a));
        C1195d dVar3 = dVar;
        C1195d dVar4 = dVar2;
        while (dVar4 != null) {
            C1195d dVar5 = dVar4.f8464d;
            dVar4.f8464d = dVar3;
            dVar3 = dVar4;
            dVar4 = dVar5;
        }
        return dVar3;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            m30601a(sb);
        } else {
            try {
                str = m30592d();
            } catch (RuntimeException e) {
                str = "Exception thrown from implementation: " + e.getClass();
            }
            if (str != null && !str.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(str);
                sb.append("]");
            } else if (isDone()) {
                m30601a(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Nullable
    /* renamed from: d */
    protected String m30592d() {
        Object obj = this.f8452c;
        if (obj instanceof RunnableC1197f) {
            return "setFuture=[" + m30591d(((RunnableC1197f) obj).f8471b) + "]";
        } else if (!(this instanceof ScheduledFuture)) {
            return null;
        } else {
            return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
        }
    }

    /* renamed from: a */
    private void m30601a(StringBuilder sb) {
        try {
            Object b = m30595b((Future<Object>) this);
            sb.append("SUCCESS, result=[");
            sb.append(m30591d(b));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e2) {
            sb.append("FAILURE, cause=[");
            sb.append(e2.getCause());
            sb.append("]");
        }
    }

    /* renamed from: d */
    private String m30591d(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    /* renamed from: b */
    private static void m30596b(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            Logger logger = f8449f;
            Level level = Level.SEVERE;
            logger.log(level, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbstractFuture.java */
    /* renamed from: androidx.work.impl.utils.a.a$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1191a {
        /* renamed from: a */
        abstract void mo30589a(C1199h hVar, C1199h hVar2);

        /* renamed from: a */
        abstract void mo30588a(C1199h hVar, Thread thread);

        /* renamed from: a */
        abstract boolean mo30587a(AbstractFuture<?> aVar, C1195d dVar, C1195d dVar2);

        /* renamed from: a */
        abstract boolean mo30586a(AbstractFuture<?> aVar, C1199h hVar, C1199h hVar2);

        /* renamed from: a */
        abstract boolean mo30585a(AbstractFuture<?> aVar, Object obj, Object obj2);

        private AbstractC1191a() {
        }
    }

    /* compiled from: AbstractFuture.java */
    /* renamed from: androidx.work.impl.utils.a.a$e */
    /* loaded from: classes.dex */
    private static final class C1196e extends AbstractC1191a {

        /* renamed from: a */
        final AtomicReferenceFieldUpdater<C1199h, Thread> f8465a;

        /* renamed from: b */
        final AtomicReferenceFieldUpdater<C1199h, C1199h> f8466b;

        /* renamed from: c */
        final AtomicReferenceFieldUpdater<AbstractFuture, C1199h> f8467c;

        /* renamed from: d */
        final AtomicReferenceFieldUpdater<AbstractFuture, C1195d> f8468d;

        /* renamed from: e */
        final AtomicReferenceFieldUpdater<AbstractFuture, Object> f8469e;

        C1196e(AtomicReferenceFieldUpdater<C1199h, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<C1199h, C1199h> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<AbstractFuture, C1199h> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<AbstractFuture, C1195d> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<AbstractFuture, Object> atomicReferenceFieldUpdater5) {
            super();
            this.f8465a = atomicReferenceFieldUpdater;
            this.f8466b = atomicReferenceFieldUpdater2;
            this.f8467c = atomicReferenceFieldUpdater3;
            this.f8468d = atomicReferenceFieldUpdater4;
            this.f8469e = atomicReferenceFieldUpdater5;
        }

        @Override // androidx.work.impl.utils.p066a.AbstractFuture.AbstractC1191a
        /* renamed from: a */
        void mo30588a(C1199h hVar, Thread thread) {
            this.f8465a.lazySet(hVar, thread);
        }

        @Override // androidx.work.impl.utils.p066a.AbstractFuture.AbstractC1191a
        /* renamed from: a */
        void mo30589a(C1199h hVar, C1199h hVar2) {
            this.f8466b.lazySet(hVar, hVar2);
        }

        @Override // androidx.work.impl.utils.p066a.AbstractFuture.AbstractC1191a
        /* renamed from: a */
        boolean mo30586a(AbstractFuture<?> aVar, C1199h hVar, C1199h hVar2) {
            return this.f8467c.compareAndSet(aVar, hVar, hVar2);
        }

        @Override // androidx.work.impl.utils.p066a.AbstractFuture.AbstractC1191a
        /* renamed from: a */
        boolean mo30587a(AbstractFuture<?> aVar, C1195d dVar, C1195d dVar2) {
            return this.f8468d.compareAndSet(aVar, dVar, dVar2);
        }

        @Override // androidx.work.impl.utils.p066a.AbstractFuture.AbstractC1191a
        /* renamed from: a */
        boolean mo30585a(AbstractFuture<?> aVar, Object obj, Object obj2) {
            return this.f8469e.compareAndSet(aVar, obj, obj2);
        }
    }

    /* compiled from: AbstractFuture.java */
    /* renamed from: androidx.work.impl.utils.a.a$g */
    /* loaded from: classes.dex */
    private static final class C1198g extends AbstractC1191a {
        C1198g() {
            super();
        }

        @Override // androidx.work.impl.utils.p066a.AbstractFuture.AbstractC1191a
        /* renamed from: a */
        void mo30588a(C1199h hVar, Thread thread) {
            hVar.f8473b = thread;
        }

        @Override // androidx.work.impl.utils.p066a.AbstractFuture.AbstractC1191a
        /* renamed from: a */
        void mo30589a(C1199h hVar, C1199h hVar2) {
            hVar.f8474c = hVar2;
        }

        @Override // androidx.work.impl.utils.p066a.AbstractFuture.AbstractC1191a
        /* renamed from: a */
        boolean mo30586a(AbstractFuture<?> aVar, C1199h hVar, C1199h hVar2) {
            synchronized (aVar) {
                if (aVar.f8454e != hVar) {
                    return false;
                }
                aVar.f8454e = hVar2;
                return true;
            }
        }

        @Override // androidx.work.impl.utils.p066a.AbstractFuture.AbstractC1191a
        /* renamed from: a */
        boolean mo30587a(AbstractFuture<?> aVar, C1195d dVar, C1195d dVar2) {
            synchronized (aVar) {
                if (aVar.f8453d != dVar) {
                    return false;
                }
                aVar.f8453d = dVar2;
                return true;
            }
        }

        @Override // androidx.work.impl.utils.p066a.AbstractFuture.AbstractC1191a
        /* renamed from: a */
        boolean mo30585a(AbstractFuture<?> aVar, Object obj, Object obj2) {
            synchronized (aVar) {
                if (aVar.f8452c != obj) {
                    return false;
                }
                aVar.f8452c = obj2;
                return true;
            }
        }
    }

    /* renamed from: a */
    private static CancellationException m30602a(@Nullable String str, @Nullable Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    @NonNull
    /* renamed from: b */
    static <T> T m30597b(@Nullable T t) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException();
    }
}
