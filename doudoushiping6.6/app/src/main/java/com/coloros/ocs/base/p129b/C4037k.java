package com.coloros.ocs.base.p129b;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import com.coloros.ocs.base.p128a.C4015c;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: com.coloros.ocs.base.b.k */
/* loaded from: classes2.dex */
public class C4037k {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.coloros.ocs.base.b.k$c */
    /* loaded from: classes2.dex */
    public interface AbstractC4040c extends AbstractC4027b, AbstractC4029d, AbstractC4030e<Object> {
    }

    /* renamed from: com.coloros.ocs.base.b.k$b */
    /* loaded from: classes2.dex */
    static class C4039b implements AbstractC4040c {

        /* renamed from: a */
        CountDownLatch f11759a;

        private C4039b() {
            this.f11759a = new CountDownLatch(1);
        }

        @Override // com.coloros.ocs.base.p129b.AbstractC4030e
        /* renamed from: a */
        public final void mo57053a(Object obj) {
            this.f11759a.countDown();
        }

        @Override // com.coloros.ocs.base.p129b.AbstractC4029d
        /* renamed from: a */
        public final void mo57054a(@NonNull Exception exc) {
            this.f11759a.countDown();
        }

        @Override // com.coloros.ocs.base.p129b.AbstractC4027b
        /* renamed from: a */
        public final void mo57056a() {
            this.f11759a.countDown();
        }

        C4039b(byte b) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.coloros.ocs.base.b.k$a */
    /* loaded from: classes2.dex */
    public static class C4038a implements AbstractC4040c {

        /* renamed from: a */
        private final Object f11751a = new Object();

        /* renamed from: b */
        private C4036j<Void> f11752b;
        @GuardedBy("mLock")

        /* renamed from: c */
        private Exception f11753c;

        /* renamed from: d */
        private volatile int f11754d;
        @GuardedBy("mLock")

        /* renamed from: e */
        private volatile int f11755e;
        @GuardedBy("mLock")

        /* renamed from: f */
        private volatile int f11756f;
        @GuardedBy("mLock")

        /* renamed from: g */
        private volatile int f11757g;
        @GuardedBy("mLock")

        /* renamed from: h */
        private volatile boolean f11758h;

        public C4038a(int i, C4036j<Void> jVar) {
            this.f11754d = i;
            this.f11752b = jVar;
        }

        @Override // com.coloros.ocs.base.p129b.AbstractC4029d
        /* renamed from: a */
        public final void mo57054a(@NonNull Exception exc) {
            synchronized (this.f11751a) {
                this.f11756f++;
                this.f11753c = exc;
                m57061b();
            }
        }

        @Override // com.coloros.ocs.base.p129b.AbstractC4030e
        /* renamed from: a */
        public final void mo57053a(Object obj) {
            synchronized (this.f11751a) {
                this.f11755e++;
                m57061b();
            }
        }

        @Override // com.coloros.ocs.base.p129b.AbstractC4027b
        /* renamed from: a */
        public final void mo57056a() {
            synchronized (this.f11751a) {
                this.f11757g++;
                this.f11758h = true;
                m57061b();
            }
        }

        @GuardedBy("mLock")
        /* renamed from: b */
        private void m57061b() {
            synchronized (this.f11751a) {
                if (this.f11755e + this.f11756f + this.f11757g == this.f11754d) {
                    if (this.f11753c != null) {
                        C4036j<Void> jVar = this.f11752b;
                        int i = this.f11756f;
                        jVar.m57097a(new ExecutionException(i + " out of " + this.f11754d + " underlying tasks failed", this.f11753c));
                    } else if (this.f11758h) {
                        this.f11752b.m57081f();
                    } else {
                        this.f11752b.m57096a((C4036j<Void>) null);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public static <TResult> AbstractC4032g<TResult> m57071a(TResult tresult) {
        C4036j jVar = new C4036j();
        jVar.m57096a((C4036j) tresult);
        return jVar;
    }

    /* renamed from: a */
    public static <TResult> AbstractC4032g<TResult> m57072a(@NonNull Exception exc) {
        C4036j jVar = new C4036j();
        jVar.m57097a(exc);
        return jVar;
    }

    /* renamed from: a */
    public static <TResult> AbstractC4032g<TResult> m57076a() {
        C4036j jVar = new C4036j();
        jVar.m57081f();
        return jVar;
    }

    /* renamed from: a */
    public static <TResult> AbstractC4032g<TResult> m57069a(@NonNull Callable<TResult> callable) {
        return m57068a(C4034i.f11742a, callable);
    }

    /* renamed from: a */
    public static <TResult> AbstractC4032g<TResult> m57068a(@NonNull Executor executor, @NonNull Callable<TResult> callable) {
        C4015c.m57128a(executor, "Executor must not be null");
        C4015c.m57128a(callable, "Callback must not be null");
        C4036j jVar = new C4036j();
        executor.execute(new RunnableC4041l(jVar, callable));
        return jVar;
    }

    /* renamed from: a */
    public static AbstractC4032g<Void> m57070a(Collection<? extends AbstractC4032g<?>> collection) {
        if (collection.isEmpty()) {
            return m57071a((Object) null);
        }
        for (AbstractC4032g<?> gVar : collection) {
            if (gVar == null) {
                throw new NullPointerException("null tasks are not accepted");
            }
        }
        C4036j jVar = new C4036j();
        C4038a aVar = new C4038a(collection.size(), jVar);
        for (AbstractC4032g<?> gVar2 : collection) {
            m57073a(gVar2, aVar);
        }
        return jVar;
    }

    /* renamed from: a */
    public static AbstractC4032g<Void> m57067a(AbstractC4032g<?>... gVarArr) {
        if (gVarArr.length == 0) {
            return m57071a((Object) null);
        }
        return m57070a((Collection<? extends AbstractC4032g<?>>) Arrays.asList(gVarArr));
    }

    /* renamed from: b */
    public static <TResult> AbstractC4032g<List<TResult>> m57065b(Collection<? extends AbstractC4032g<?>> collection) {
        return (AbstractC4032g<List<TResult>>) m57070a(collection).mo57104a(new C4024aa(collection));
    }

    /* renamed from: b */
    public static <TResult> AbstractC4032g<List<TResult>> m57064b(AbstractC4032g<?>... gVarArr) {
        return m57065b(Arrays.asList(gVarArr));
    }

    /* renamed from: c */
    public static AbstractC4032g<List<AbstractC4032g<?>>> m57063c(Collection<? extends AbstractC4032g<?>> collection) {
        return m57070a(collection).mo57088b(new C4055z(collection));
    }

    /* renamed from: c */
    public static AbstractC4032g<List<AbstractC4032g<?>>> m57062c(AbstractC4032g<?>... gVarArr) {
        return m57063c(Arrays.asList(gVarArr));
    }

    /* renamed from: b */
    private static <TResult> TResult m57066b(AbstractC4032g<TResult> gVar) throws ExecutionException {
        if (gVar.mo57089b()) {
            return gVar.mo57083d();
        }
        if (gVar.mo57084c()) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(gVar.mo57082e());
    }

    /* renamed from: a */
    private static <TResult> void m57073a(AbstractC4032g<TResult> gVar, AbstractC4040c cVar) {
        gVar.mo57091a(C4034i.f11743b, (AbstractC4030e) cVar);
        gVar.mo57092a(C4034i.f11743b, (AbstractC4029d) cVar);
        gVar.mo57094a(C4034i.f11743b, (AbstractC4027b) cVar);
    }

    private C4037k() {
    }

    /* renamed from: a */
    public static <TResult> TResult m57075a(@NonNull AbstractC4032g<TResult> gVar) throws ExecutionException, InterruptedException {
        C4015c.m57125b("Must not be called on the main application thread");
        C4015c.m57128a(gVar, "Task must not be null");
        if (gVar.mo57105a()) {
            return (TResult) m57066b(gVar);
        }
        C4039b bVar = new C4039b((byte) 0);
        m57073a(gVar, bVar);
        bVar.f11759a.await();
        return (TResult) m57066b(gVar);
    }

    /* renamed from: a */
    public static <TResult> TResult m57074a(@NonNull AbstractC4032g<TResult> gVar, long j, @NonNull TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        C4015c.m57125b("Must not be called on the main application thread");
        C4015c.m57128a(gVar, "Task must not be null");
        C4015c.m57128a(timeUnit, "TimeUnit must not be null");
        if (gVar.mo57105a()) {
            return (TResult) m57066b(gVar);
        }
        C4039b bVar = new C4039b((byte) 0);
        m57073a(gVar, bVar);
        if (bVar.f11759a.await(j, timeUnit)) {
            return (TResult) m57066b(gVar);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }
}
