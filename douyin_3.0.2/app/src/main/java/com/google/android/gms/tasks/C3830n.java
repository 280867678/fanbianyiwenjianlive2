package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.C2793aa;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import javax.annotation.concurrent.GuardedBy;

/* renamed from: com.google.android.gms.tasks.n */
/* loaded from: classes.dex */
public final class C3830n {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.gms.tasks.n$b */
    /* loaded from: classes.dex */
    public interface AbstractC3832b extends AbstractC3819d, AbstractC3821f, AbstractC3822g<Object> {
    }

    /* renamed from: a */
    public static <TResult> AbstractC3826k<TResult> m15556a(TResult tresult) {
        C3812ai aiVar = new C3812ai();
        aiVar.m15606a((C3812ai) tresult);
        return aiVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.gms.tasks.n$a */
    /* loaded from: classes.dex */
    public static final class C3831a implements AbstractC3832b {

        /* renamed from: a */
        private final CountDownLatch f21639a;

        private C3831a() {
            this.f21639a = new CountDownLatch(1);
        }

        @Override // com.google.android.gms.tasks.AbstractC3822g
        /* renamed from: a */
        public final void mo15535a(Object obj) {
            this.f21639a.countDown();
        }

        @Override // com.google.android.gms.tasks.AbstractC3821f
        /* renamed from: a */
        public final void mo15536a(@NonNull Exception exc) {
            this.f21639a.countDown();
        }

        @Override // com.google.android.gms.tasks.AbstractC3819d
        /* renamed from: K_ */
        public final void mo15538K_() {
            this.f21639a.countDown();
        }

        /* renamed from: b */
        public final void m15545b() throws InterruptedException {
            this.f21639a.await();
        }

        /* renamed from: a */
        public final boolean m15546a(long j, TimeUnit timeUnit) throws InterruptedException {
            return this.f21639a.await(j, timeUnit);
        }

        /* synthetic */ C3831a(RunnableC3814aj ajVar) {
            this();
        }
    }

    /* renamed from: a */
    public static <TResult> AbstractC3826k<TResult> m15557a(@NonNull Exception exc) {
        C3812ai aiVar = new C3812ai();
        aiVar.m15607a(exc);
        return aiVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.gms.tasks.n$c */
    /* loaded from: classes.dex */
    public static final class C3833c implements AbstractC3832b {

        /* renamed from: a */
        private final Object f21640a = new Object();

        /* renamed from: b */
        private final int f21641b;

        /* renamed from: c */
        private final C3812ai<Void> f21642c;
        @GuardedBy("mLock")

        /* renamed from: d */
        private int f21643d;
        @GuardedBy("mLock")

        /* renamed from: e */
        private int f21644e;
        @GuardedBy("mLock")

        /* renamed from: f */
        private int f21645f;
        @GuardedBy("mLock")

        /* renamed from: g */
        private Exception f21646g;
        @GuardedBy("mLock")

        /* renamed from: h */
        private boolean f21647h;

        public C3833c(int i, C3812ai<Void> aiVar) {
            this.f21641b = i;
            this.f21642c = aiVar;
        }

        @Override // com.google.android.gms.tasks.AbstractC3821f
        /* renamed from: a */
        public final void mo15536a(@NonNull Exception exc) {
            synchronized (this.f21640a) {
                this.f21644e++;
                this.f21646g = exc;
                m15544b();
            }
        }

        @Override // com.google.android.gms.tasks.AbstractC3822g
        /* renamed from: a */
        public final void mo15535a(Object obj) {
            synchronized (this.f21640a) {
                this.f21643d++;
                m15544b();
            }
        }

        @Override // com.google.android.gms.tasks.AbstractC3819d
        /* renamed from: K_ */
        public final void mo15538K_() {
            synchronized (this.f21640a) {
                this.f21645f++;
                this.f21647h = true;
                m15544b();
            }
        }

        @GuardedBy("mLock")
        /* renamed from: b */
        private final void m15544b() {
            int i = this.f21643d;
            int i2 = this.f21644e;
            int i3 = i + i2 + this.f21645f;
            int i4 = this.f21641b;
            if (i3 != i4) {
                return;
            }
            if (this.f21646g != null) {
                C3812ai<Void> aiVar = this.f21642c;
                StringBuilder sb = new StringBuilder(54);
                sb.append(i2);
                sb.append(" out of ");
                sb.append(i4);
                sb.append(" underlying tasks failed");
                aiVar.m15607a(new ExecutionException(sb.toString(), this.f21646g));
            } else if (this.f21647h) {
                this.f21642c.m15603f();
            } else {
                this.f21642c.m15606a((C3812ai<Void>) null);
            }
        }
    }

    /* renamed from: a */
    public static <TResult> AbstractC3826k<TResult> m15561a() {
        C3812ai aiVar = new C3812ai();
        aiVar.m15603f();
        return aiVar;
    }

    /* renamed from: a */
    public static <TResult> AbstractC3826k<TResult> m15554a(@NonNull Callable<TResult> callable) {
        return m15553a(C3828m.f21636a, callable);
    }

    /* renamed from: a */
    public static <TResult> AbstractC3826k<TResult> m15553a(@NonNull Executor executor, @NonNull Callable<TResult> callable) {
        C2793aa.m19049a(executor, "Executor must not be null");
        C2793aa.m19049a(callable, "Callback must not be null");
        C3812ai aiVar = new C3812ai();
        executor.execute(new RunnableC3814aj(aiVar, callable));
        return aiVar;
    }

    /* renamed from: a */
    public static <TResult> TResult m15560a(@NonNull AbstractC3826k<TResult> kVar) throws ExecutionException, InterruptedException {
        C2793aa.m19057a();
        C2793aa.m19049a(kVar, "Task must not be null");
        if (kVar.mo15591a()) {
            return (TResult) m15551b(kVar);
        }
        C3831a aVar = new C3831a(null);
        m15558a((AbstractC3826k<?>) kVar, (AbstractC3832b) aVar);
        aVar.m15545b();
        return (TResult) m15551b(kVar);
    }

    /* renamed from: a */
    public static <TResult> TResult m15559a(@NonNull AbstractC3826k<TResult> kVar, long j, @NonNull TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        C2793aa.m19057a();
        C2793aa.m19049a(kVar, "Task must not be null");
        C2793aa.m19049a(timeUnit, "TimeUnit must not be null");
        if (kVar.mo15591a()) {
            return (TResult) m15551b(kVar);
        }
        C3831a aVar = new C3831a(null);
        m15558a((AbstractC3826k<?>) kVar, (AbstractC3832b) aVar);
        if (aVar.m15546a(j, timeUnit)) {
            return (TResult) m15551b(kVar);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    /* renamed from: a */
    public static AbstractC3826k<Void> m15555a(Collection<? extends AbstractC3826k<?>> collection) {
        if (collection.isEmpty()) {
            return m15556a((Object) null);
        }
        Iterator<? extends AbstractC3826k<?>> it = collection.iterator();
        while (it.hasNext()) {
            if (((AbstractC3826k) it.next()) == null) {
                throw new NullPointerException("null tasks are not accepted");
            }
        }
        C3812ai aiVar = new C3812ai();
        C3833c cVar = new C3833c(collection.size(), aiVar);
        Iterator<? extends AbstractC3826k<?>> it2 = collection.iterator();
        while (it2.hasNext()) {
            m15558a((AbstractC3826k) it2.next(), cVar);
        }
        return aiVar;
    }

    /* renamed from: a */
    public static AbstractC3826k<Void> m15552a(AbstractC3826k<?>... kVarArr) {
        if (kVarArr.length == 0) {
            return m15556a((Object) null);
        }
        return m15555a((Collection<? extends AbstractC3826k<?>>) Arrays.asList(kVarArr));
    }

    /* renamed from: b */
    public static <TResult> AbstractC3826k<List<TResult>> m15550b(Collection<? extends AbstractC3826k<?>> collection) {
        return (AbstractC3826k<List<TResult>>) m15555a(collection).mo15586a(new C3815ak(collection));
    }

    /* renamed from: b */
    public static <TResult> AbstractC3826k<List<TResult>> m15549b(AbstractC3826k<?>... kVarArr) {
        return m15550b(Arrays.asList(kVarArr));
    }

    /* renamed from: c */
    public static AbstractC3826k<List<AbstractC3826k<?>>> m15548c(Collection<? extends AbstractC3826k<?>> collection) {
        return m15555a(collection).mo15572b(new C3816al(collection));
    }

    /* renamed from: c */
    public static AbstractC3826k<List<AbstractC3826k<?>>> m15547c(AbstractC3826k<?>... kVarArr) {
        return m15548c(Arrays.asList(kVarArr));
    }

    /* renamed from: b */
    private static <TResult> TResult m15551b(AbstractC3826k<TResult> kVar) throws ExecutionException {
        if (kVar.mo15573b()) {
            return kVar.mo15569d();
        }
        if (kVar.mo15570c()) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(kVar.mo15568e());
    }

    /* renamed from: a */
    private static void m15558a(AbstractC3826k<?> kVar, AbstractC3832b bVar) {
        kVar.mo15575a(C3828m.f21637b, (AbstractC3822g<? super Object>) bVar);
        kVar.mo15576a(C3828m.f21637b, (AbstractC3821f) bVar);
        kVar.mo15578a(C3828m.f21637b, (AbstractC3819d) bVar);
    }

    private C3830n() {
    }
}
