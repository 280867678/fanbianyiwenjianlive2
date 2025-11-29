package androidx.work.impl.utils.p068a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.google.p177a.p178a.p179a.ListenableFuture;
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
    static final AbstractC1381a f9927b;

    /* renamed from: g */
    private static final long f9929g = 1000;

    /* renamed from: h */
    private static final Object f9930h;
    @Nullable

    /* renamed from: c */
    volatile Object f9931c;
    @Nullable

    /* renamed from: d */
    volatile C1385d f9932d;
    @Nullable

    /* renamed from: e */
    volatile C1389h f9933e;

    /* renamed from: a */
    static final boolean f9926a = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* renamed from: f */
    private static final Logger f9928f = Logger.getLogger(AbstractFuture.class.getName());

    /* renamed from: a */
    protected void m34517a() {
    }

    /* renamed from: c */
    protected void m34505c() {
    }

    static {
        Throwable th;
        AbstractC1381a aVar;
        try {
            aVar = new C1386e(AtomicReferenceFieldUpdater.newUpdater(C1389h.class, Thread.class, "b"), AtomicReferenceFieldUpdater.newUpdater(C1389h.class, C1389h.class, "c"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, C1389h.class, "e"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, C1385d.class, "d"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, Object.class, "c"));
            th = null;
        } catch (Throwable th2) {
            th = th2;
            aVar = new C1388g();
        }
        f9927b = aVar;
        if (th != null) {
            f9928f.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f9930h = new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbstractFuture.java */
    /* renamed from: androidx.work.impl.utils.a.a$h */
    /* loaded from: classes.dex */
    public static final class C1389h {

        /* renamed from: a */
        static final C1389h f9951a = new C1389h(false);
        @Nullable

        /* renamed from: b */
        volatile Thread f9952b;
        @Nullable

        /* renamed from: c */
        volatile C1389h f9953c;

        C1389h(boolean z) {
        }

        C1389h() {
            AbstractFuture.f9927b.mo34499a(this, Thread.currentThread());
        }

        /* renamed from: a */
        void m34494a(C1389h hVar) {
            AbstractFuture.f9927b.mo34500a(this, hVar);
        }

        /* renamed from: a */
        void m34495a() {
            Thread thread = this.f9952b;
            if (thread != null) {
                this.f9952b = null;
                LockSupport.unpark(thread);
            }
        }
    }

    /* renamed from: a */
    private void m34515a(C1389h hVar) {
        hVar.f9952b = null;
        while (true) {
            C1389h hVar2 = this.f9933e;
            if (hVar2 != C1389h.f9951a) {
                C1389h hVar3 = null;
                while (hVar2 != null) {
                    C1389h hVar4 = hVar2.f9953c;
                    if (hVar2.f9952b != null) {
                        hVar3 = hVar2;
                    } else if (hVar3 != null) {
                        hVar3.f9953c = hVar4;
                        if (hVar3.f9952b == null) {
                            break;
                        }
                    } else if (!f9927b.mo34497a((AbstractFuture<?>) this, hVar2, hVar4)) {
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
    public static final class C1385d {

        /* renamed from: a */
        static final C1385d f9940a = new C1385d(null, null);

        /* renamed from: b */
        final Runnable f9941b;

        /* renamed from: c */
        final Executor f9942c;
        @Nullable

        /* renamed from: d */
        C1385d f9943d;

        C1385d(Runnable runnable, Executor executor) {
            this.f9941b = runnable;
            this.f9942c = executor;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbstractFuture.java */
    /* renamed from: androidx.work.impl.utils.a.a$c */
    /* loaded from: classes.dex */
    public static final class C1383c {

        /* renamed from: a */
        static final C1383c f9938a = new C1383c(new Throwable("Failure occurred while trying to finish a future.") { // from class: androidx.work.impl.utils.a.a.c.1
            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        });

        /* renamed from: b */
        final Throwable f9939b;

        C1383c(Throwable th) {
            this.f9939b = (Throwable) AbstractFuture.m34508b(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbstractFuture.java */
    /* renamed from: androidx.work.impl.utils.a.a$b */
    /* loaded from: classes.dex */
    public static final class C1382b {

        /* renamed from: a */
        static final C1382b f9934a;

        /* renamed from: b */
        static final C1382b f9935b;

        /* renamed from: c */
        final boolean f9936c;
        @Nullable

        /* renamed from: d */
        final Throwable f9937d;

        static {
            if (AbstractFuture.f9926a) {
                f9935b = null;
                f9934a = null;
                return;
            }
            f9935b = new C1382b(false, null);
            f9934a = new C1382b(true, null);
        }

        C1382b(boolean z, @Nullable Throwable th) {
            this.f9936c = z;
            this.f9937d = th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbstractFuture.java */
    /* renamed from: androidx.work.impl.utils.a.a$f */
    /* loaded from: classes.dex */
    public static final class RunnableC1387f<V> implements Runnable {

        /* renamed from: a */
        final AbstractFuture<V> f9949a;

        /* renamed from: b */
        final ListenableFuture<? extends V> f9950b;

        RunnableC1387f(AbstractFuture<V> aVar, ListenableFuture<? extends V> aVar2) {
            this.f9949a = aVar;
            this.f9950b = aVar2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f9949a.f9931c == this) {
                if (AbstractFuture.f9927b.mo34496a((AbstractFuture<?>) this.f9949a, (Object) this, AbstractFuture.m34509b((ListenableFuture<?>) this.f9950b))) {
                    AbstractFuture.m34514a((AbstractFuture<?>) this.f9949a);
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
        r4 = r17.f9931c;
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
        if ((r4 instanceof androidx.work.impl.utils.p068a.AbstractFuture.RunnableC1387f) != false) goto L_0x0066;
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
        return m34504c(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x006f, code lost:
        r4 = r11 - java.lang.System.nanoTime();
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0077, code lost:
        if (r4 >= 1000) goto L_0x0050;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0079, code lost:
        m34515a(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x007d, code lost:
        m34515a(r15);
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.utils.p068a.AbstractFuture.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0034, code lost:
        java.util.concurrent.locks.LockSupport.park(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003b, code lost:
        if (java.lang.Thread.interrupted() != false) goto L_0x0053;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003d, code lost:
        r0 = r6.f9931c;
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
        if ((r0 instanceof androidx.work.impl.utils.p068a.AbstractFuture.RunnableC1387f) != false) goto L_0x004a;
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
        return m34504c(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0053, code lost:
        m34515a(r3);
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
            java.lang.Object r0 = r6.f9931c
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x000e
            r3 = 1
            goto L_0x000f
        L_0x000e:
            r3 = 0
        L_0x000f:
            boolean r4 = r0 instanceof androidx.work.impl.utils.p068a.AbstractFuture.RunnableC1387f
            if (r4 != 0) goto L_0x0015
            r4 = 1
            goto L_0x0016
        L_0x0015:
            r4 = 0
        L_0x0016:
            r3 = r3 & r4
            if (r3 == 0) goto L_0x001e
            java.lang.Object r0 = r6.m34504c(r0)
            return r0
        L_0x001e:
            androidx.work.impl.utils.a.a$h r0 = r6.f9933e
            androidx.work.impl.utils.a.a$h r3 = androidx.work.impl.utils.p068a.AbstractFuture.C1389h.f9951a
            if (r0 == r3) goto L_0x0062
            androidx.work.impl.utils.a.a$h r3 = new androidx.work.impl.utils.a.a$h
            r3.<init>()
        L_0x0029:
            r3.m34494a(r0)
            androidx.work.impl.utils.a.a$a r4 = androidx.work.impl.utils.p068a.AbstractFuture.f9927b
            boolean r0 = r4.mo34497a(r6, r0, r3)
            if (r0 == 0) goto L_0x005c
        L_0x0034:
            java.util.concurrent.locks.LockSupport.park(r6)
            boolean r0 = java.lang.Thread.interrupted()
            if (r0 != 0) goto L_0x0053
            java.lang.Object r0 = r6.f9931c
            if (r0 == 0) goto L_0x0043
            r4 = 1
            goto L_0x0044
        L_0x0043:
            r4 = 0
        L_0x0044:
            boolean r5 = r0 instanceof androidx.work.impl.utils.p068a.AbstractFuture.RunnableC1387f
            if (r5 != 0) goto L_0x004a
            r5 = 1
            goto L_0x004b
        L_0x004a:
            r5 = 0
        L_0x004b:
            r4 = r4 & r5
            if (r4 == 0) goto L_0x0034
            java.lang.Object r0 = r6.m34504c(r0)
            return r0
        L_0x0053:
            r6.m34515a(r3)
            java.lang.InterruptedException r0 = new java.lang.InterruptedException
            r0.<init>()
            throw r0
        L_0x005c:
            androidx.work.impl.utils.a.a$h r0 = r6.f9933e
            androidx.work.impl.utils.a.a$h r4 = androidx.work.impl.utils.p068a.AbstractFuture.C1389h.f9951a
            if (r0 != r4) goto L_0x0029
        L_0x0062:
            java.lang.Object r0 = r6.f9931c
            java.lang.Object r0 = r6.m34504c(r0)
            return r0
        L_0x0069:
            java.lang.InterruptedException r0 = new java.lang.InterruptedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.utils.p068a.AbstractFuture.get():java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    private V m34504c(Object obj) throws ExecutionException {
        if (obj instanceof C1382b) {
            throw m34513a("Task was cancelled.", ((C1382b) obj).f9937d);
        } else if (obj instanceof C1383c) {
            throw new ExecutionException(((C1383c) obj).f9939b);
        } else if (obj == f9930h) {
            return null;
        } else {
            return obj;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.f9931c;
        boolean z = true;
        boolean z2 = obj != null;
        if (obj instanceof RunnableC1387f) {
            z = false;
        }
        return z2 & z;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f9931c instanceof C1382b;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        C1382b bVar;
        Object obj = this.f9931c;
        if (!(obj == null) && !(obj instanceof RunnableC1387f)) {
            return false;
        }
        if (f9926a) {
            bVar = new C1382b(z, new CancellationException("Future.cancel() was called."));
        } else if (z) {
            bVar = C1382b.f9934a;
        } else {
            bVar = C1382b.f9935b;
        }
        boolean z2 = false;
        Object obj2 = obj;
        AbstractFuture<V> aVar = this;
        while (true) {
            if (f9927b.mo34496a((AbstractFuture<?>) aVar, obj2, (Object) bVar)) {
                if (z) {
                    aVar.m34517a();
                }
                m34514a((AbstractFuture<?>) aVar);
                if (!(obj2 instanceof RunnableC1387f)) {
                    return true;
                }
                ListenableFuture<? extends V> aVar2 = ((RunnableC1387f) obj2).f9950b;
                if (aVar2 instanceof AbstractFuture) {
                    aVar = (AbstractFuture) aVar2;
                    obj2 = aVar.f9931c;
                    if (!(obj2 == null) && !(obj2 instanceof RunnableC1387f)) {
                        return true;
                    }
                    z2 = true;
                } else {
                    aVar2.cancel(z);
                    return true;
                }
            } else {
                obj2 = aVar.f9931c;
                if (!(obj2 instanceof RunnableC1387f)) {
                    return z2;
                }
            }
        }
    }

    /* renamed from: b */
    protected final boolean m34510b() {
        Object obj = this.f9931c;
        return (obj instanceof C1382b) && ((C1382b) obj).f9936c;
    }

    @Override // com.google.p177a.p178a.p179a.ListenableFuture
    /* renamed from: a */
    public final void mo26392a(Runnable runnable, Executor executor) {
        m34508b(runnable);
        m34508b(executor);
        C1385d dVar = this.f9932d;
        if (dVar != C1385d.f9940a) {
            C1385d dVar2 = new C1385d(runnable, executor);
            do {
                dVar2.f9943d = dVar;
                if (!f9927b.mo34498a((AbstractFuture<?>) this, dVar, dVar2)) {
                    dVar = this.f9932d;
                } else {
                    return;
                }
            } while (dVar != C1385d.f9940a);
            m34507b(runnable, executor);
        }
        m34507b(runnable, executor);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public boolean mo34492a(@Nullable V v) {
        if (v == null) {
            v = (V) f9930h;
        }
        if (!f9927b.mo34496a((AbstractFuture<?>) this, (Object) null, (Object) v)) {
            return false;
        }
        m34514a((AbstractFuture<?>) this);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public boolean mo34491a(Throwable th) {
        if (!f9927b.mo34496a((AbstractFuture<?>) this, (Object) null, (Object) new C1383c((Throwable) m34508b(th)))) {
            return false;
        }
        m34514a((AbstractFuture<?>) this);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public boolean mo34493a(ListenableFuture<? extends V> aVar) {
        C1383c cVar;
        m34508b(aVar);
        Object obj = this.f9931c;
        if (obj == null) {
            if (aVar.isDone()) {
                if (!f9927b.mo34496a((AbstractFuture<?>) this, (Object) null, m34509b((ListenableFuture<?>) aVar))) {
                    return false;
                }
                m34514a((AbstractFuture<?>) this);
                return true;
            }
            RunnableC1387f fVar = new RunnableC1387f(this, aVar);
            if (f9927b.mo34496a((AbstractFuture<?>) this, (Object) null, (Object) fVar)) {
                try {
                    aVar.mo26392a(fVar, DirectExecutor.INSTANCE);
                } catch (Throwable th) {
                    try {
                        cVar = new C1383c(th);
                    } catch (Throwable unused) {
                        cVar = C1383c.f9938a;
                    }
                    f9927b.mo34496a((AbstractFuture<?>) this, (Object) fVar, (Object) cVar);
                }
                return true;
            }
            obj = this.f9931c;
        }
        if (obj instanceof C1382b) {
            aVar.cancel(((C1382b) obj).f9936c);
        }
        return false;
    }

    /* renamed from: b */
    static Object m34509b(ListenableFuture<?> aVar) {
        if (aVar instanceof AbstractFuture) {
            Object obj = ((AbstractFuture) aVar).f9931c;
            if (!(obj instanceof C1382b)) {
                return obj;
            }
            C1382b bVar = (C1382b) obj;
            return bVar.f9936c ? bVar.f9937d != null ? new C1382b(false, bVar.f9937d) : C1382b.f9935b : obj;
        }
        boolean isCancelled = aVar.isCancelled();
        if ((!f9926a) && isCancelled) {
            return C1382b.f9935b;
        }
        try {
            Object b = m34506b((Future<Object>) aVar);
            return b == null ? f9930h : b;
        } catch (CancellationException e) {
            if (isCancelled) {
                return new C1382b(false, e);
            }
            return new C1383c(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + aVar, e));
        } catch (ExecutionException e2) {
            return new C1383c(e2.getCause());
        } catch (Throwable th) {
            return new C1383c(th);
        }
    }

    /* renamed from: b */
    private static <V> V m34506b(Future<V> future) throws ExecutionException {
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
    static void m34514a(AbstractFuture<?> aVar) {
        C1385d dVar = null;
        while (true) {
            aVar.m34501e();
            aVar.m34505c();
            C1385d a = aVar.m34516a(dVar);
            while (a != null) {
                dVar = a.f9943d;
                Runnable runnable = a.f9941b;
                if (runnable instanceof RunnableC1387f) {
                    RunnableC1387f fVar = (RunnableC1387f) runnable;
                    aVar = fVar.f9949a;
                    if (aVar.f9931c == fVar) {
                        if (f9927b.mo34496a(aVar, fVar, m34509b((ListenableFuture<?>) fVar.f9950b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    m34507b(runnable, a.f9942c);
                }
                a = dVar;
            }
            return;
        }
    }

    /* renamed from: a */
    final void m34511a(@Nullable Future<?> future) {
        if ((future != null) && isCancelled()) {
            future.cancel(m34510b());
        }
    }

    /* renamed from: e */
    private void m34501e() {
        C1389h hVar;
        do {
            hVar = this.f9933e;
        } while (!f9927b.mo34497a((AbstractFuture<?>) this, hVar, C1389h.f9951a));
        while (hVar != null) {
            hVar.m34495a();
            hVar = hVar.f9953c;
        }
    }

    /* renamed from: a */
    private C1385d m34516a(C1385d dVar) {
        C1385d dVar2;
        do {
            dVar2 = this.f9932d;
        } while (!f9927b.mo34498a((AbstractFuture<?>) this, dVar2, C1385d.f9940a));
        C1385d dVar3 = dVar;
        C1385d dVar4 = dVar2;
        while (dVar4 != null) {
            C1385d dVar5 = dVar4.f9943d;
            dVar4.f9943d = dVar3;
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
            m34512a(sb);
        } else {
            try {
                str = m34503d();
            } catch (RuntimeException e) {
                str = "Exception thrown from implementation: " + e.getClass();
            }
            if (str != null && !str.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(str);
                sb.append("]");
            } else if (isDone()) {
                m34512a(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Nullable
    /* renamed from: d */
    protected String m34503d() {
        Object obj = this.f9931c;
        if (obj instanceof RunnableC1387f) {
            return "setFuture=[" + m34502d(((RunnableC1387f) obj).f9950b) + "]";
        } else if (!(this instanceof ScheduledFuture)) {
            return null;
        } else {
            return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
        }
    }

    /* renamed from: a */
    private void m34512a(StringBuilder sb) {
        try {
            Object b = m34506b((Future<Object>) this);
            sb.append("SUCCESS, result=[");
            sb.append(m34502d(b));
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
    private String m34502d(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    /* renamed from: b */
    private static void m34507b(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            Logger logger = f9928f;
            Level level = Level.SEVERE;
            logger.log(level, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbstractFuture.java */
    /* renamed from: androidx.work.impl.utils.a.a$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1381a {
        /* renamed from: a */
        abstract void mo34500a(C1389h hVar, C1389h hVar2);

        /* renamed from: a */
        abstract void mo34499a(C1389h hVar, Thread thread);

        /* renamed from: a */
        abstract boolean mo34498a(AbstractFuture<?> aVar, C1385d dVar, C1385d dVar2);

        /* renamed from: a */
        abstract boolean mo34497a(AbstractFuture<?> aVar, C1389h hVar, C1389h hVar2);

        /* renamed from: a */
        abstract boolean mo34496a(AbstractFuture<?> aVar, Object obj, Object obj2);

        private AbstractC1381a() {
        }
    }

    /* compiled from: AbstractFuture.java */
    /* renamed from: androidx.work.impl.utils.a.a$e */
    /* loaded from: classes.dex */
    private static final class C1386e extends AbstractC1381a {

        /* renamed from: a */
        final AtomicReferenceFieldUpdater<C1389h, Thread> f9944a;

        /* renamed from: b */
        final AtomicReferenceFieldUpdater<C1389h, C1389h> f9945b;

        /* renamed from: c */
        final AtomicReferenceFieldUpdater<AbstractFuture, C1389h> f9946c;

        /* renamed from: d */
        final AtomicReferenceFieldUpdater<AbstractFuture, C1385d> f9947d;

        /* renamed from: e */
        final AtomicReferenceFieldUpdater<AbstractFuture, Object> f9948e;

        C1386e(AtomicReferenceFieldUpdater<C1389h, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<C1389h, C1389h> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<AbstractFuture, C1389h> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<AbstractFuture, C1385d> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<AbstractFuture, Object> atomicReferenceFieldUpdater5) {
            super();
            this.f9944a = atomicReferenceFieldUpdater;
            this.f9945b = atomicReferenceFieldUpdater2;
            this.f9946c = atomicReferenceFieldUpdater3;
            this.f9947d = atomicReferenceFieldUpdater4;
            this.f9948e = atomicReferenceFieldUpdater5;
        }

        @Override // androidx.work.impl.utils.p068a.AbstractFuture.AbstractC1381a
        /* renamed from: a */
        void mo34499a(C1389h hVar, Thread thread) {
            this.f9944a.lazySet(hVar, thread);
        }

        @Override // androidx.work.impl.utils.p068a.AbstractFuture.AbstractC1381a
        /* renamed from: a */
        void mo34500a(C1389h hVar, C1389h hVar2) {
            this.f9945b.lazySet(hVar, hVar2);
        }

        @Override // androidx.work.impl.utils.p068a.AbstractFuture.AbstractC1381a
        /* renamed from: a */
        boolean mo34497a(AbstractFuture<?> aVar, C1389h hVar, C1389h hVar2) {
            return this.f9946c.compareAndSet(aVar, hVar, hVar2);
        }

        @Override // androidx.work.impl.utils.p068a.AbstractFuture.AbstractC1381a
        /* renamed from: a */
        boolean mo34498a(AbstractFuture<?> aVar, C1385d dVar, C1385d dVar2) {
            return this.f9947d.compareAndSet(aVar, dVar, dVar2);
        }

        @Override // androidx.work.impl.utils.p068a.AbstractFuture.AbstractC1381a
        /* renamed from: a */
        boolean mo34496a(AbstractFuture<?> aVar, Object obj, Object obj2) {
            return this.f9948e.compareAndSet(aVar, obj, obj2);
        }
    }

    /* compiled from: AbstractFuture.java */
    /* renamed from: androidx.work.impl.utils.a.a$g */
    /* loaded from: classes.dex */
    private static final class C1388g extends AbstractC1381a {
        C1388g() {
            super();
        }

        @Override // androidx.work.impl.utils.p068a.AbstractFuture.AbstractC1381a
        /* renamed from: a */
        void mo34499a(C1389h hVar, Thread thread) {
            hVar.f9952b = thread;
        }

        @Override // androidx.work.impl.utils.p068a.AbstractFuture.AbstractC1381a
        /* renamed from: a */
        void mo34500a(C1389h hVar, C1389h hVar2) {
            hVar.f9953c = hVar2;
        }

        @Override // androidx.work.impl.utils.p068a.AbstractFuture.AbstractC1381a
        /* renamed from: a */
        boolean mo34497a(AbstractFuture<?> aVar, C1389h hVar, C1389h hVar2) {
            synchronized (aVar) {
                if (aVar.f9933e != hVar) {
                    return false;
                }
                aVar.f9933e = hVar2;
                return true;
            }
        }

        @Override // androidx.work.impl.utils.p068a.AbstractFuture.AbstractC1381a
        /* renamed from: a */
        boolean mo34498a(AbstractFuture<?> aVar, C1385d dVar, C1385d dVar2) {
            synchronized (aVar) {
                if (aVar.f9932d != dVar) {
                    return false;
                }
                aVar.f9932d = dVar2;
                return true;
            }
        }

        @Override // androidx.work.impl.utils.p068a.AbstractFuture.AbstractC1381a
        /* renamed from: a */
        boolean mo34496a(AbstractFuture<?> aVar, Object obj, Object obj2) {
            synchronized (aVar) {
                if (aVar.f9931c != obj) {
                    return false;
                }
                aVar.f9931c = obj2;
                return true;
            }
        }
    }

    /* renamed from: a */
    private static CancellationException m34513a(@Nullable String str, @Nullable Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    @NonNull
    /* renamed from: b */
    static <T> T m34508b(@Nullable T t) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException();
    }
}
