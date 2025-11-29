package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.C3156aa;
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
public final class C4193n {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.gms.tasks.n$b */
    /* loaded from: classes.dex */
    public interface AbstractC4195b extends AbstractC4182d, AbstractC4184f, AbstractC4185g<Object> {
    }

    /* renamed from: a */
    public static <TResult> AbstractC4189k<TResult> m18141a(TResult tresult) {
        C4175ai aiVar = new C4175ai();
        aiVar.m18191a((C4175ai) tresult);
        return aiVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.gms.tasks.n$a */
    /* loaded from: classes.dex */
    public static final class C4194a implements AbstractC4195b {

        /* renamed from: a */
        private final CountDownLatch f23665a;

        private C4194a() {
            this.f23665a = new CountDownLatch(1);
        }

        @Override // com.google.android.gms.tasks.AbstractC4185g
        /* renamed from: a */
        public final void mo18120a(Object obj) {
            this.f23665a.countDown();
        }

        @Override // com.google.android.gms.tasks.AbstractC4184f
        /* renamed from: a */
        public final void mo18121a(@NonNull Exception exc) {
            this.f23665a.countDown();
        }

        @Override // com.google.android.gms.tasks.AbstractC4182d
        /* renamed from: J_ */
        public final void mo18123J_() {
            this.f23665a.countDown();
        }

        /* renamed from: b */
        public final void m18130b() throws InterruptedException {
            this.f23665a.await();
        }

        /* renamed from: a */
        public final boolean m18131a(long j, TimeUnit timeUnit) throws InterruptedException {
            return this.f23665a.await(j, timeUnit);
        }

        /* synthetic */ C4194a(RunnableC4177aj ajVar) {
            this();
        }
    }

    /* renamed from: a */
    public static <TResult> AbstractC4189k<TResult> m18142a(@NonNull Exception exc) {
        C4175ai aiVar = new C4175ai();
        aiVar.m18192a(exc);
        return aiVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.gms.tasks.n$c */
    /* loaded from: classes.dex */
    public static final class C4196c implements AbstractC4195b {

        /* renamed from: a */
        private final Object f23666a = new Object();

        /* renamed from: b */
        private final int f23667b;

        /* renamed from: c */
        private final C4175ai<Void> f23668c;
        @GuardedBy("mLock")

        /* renamed from: d */
        private int f23669d;
        @GuardedBy("mLock")

        /* renamed from: e */
        private int f23670e;
        @GuardedBy("mLock")

        /* renamed from: f */
        private int f23671f;
        @GuardedBy("mLock")

        /* renamed from: g */
        private Exception f23672g;
        @GuardedBy("mLock")

        /* renamed from: h */
        private boolean f23673h;

        public C4196c(int i, C4175ai<Void> aiVar) {
            this.f23667b = i;
            this.f23668c = aiVar;
        }

        @Override // com.google.android.gms.tasks.AbstractC4184f
        /* renamed from: a */
        public final void mo18121a(@NonNull Exception exc) {
            synchronized (this.f23666a) {
                this.f23670e++;
                this.f23672g = exc;
                m18129b();
            }
        }

        @Override // com.google.android.gms.tasks.AbstractC4185g
        /* renamed from: a */
        public final void mo18120a(Object obj) {
            synchronized (this.f23666a) {
                this.f23669d++;
                m18129b();
            }
        }

        @Override // com.google.android.gms.tasks.AbstractC4182d
        /* renamed from: J_ */
        public final void mo18123J_() {
            synchronized (this.f23666a) {
                this.f23671f++;
                this.f23673h = true;
                m18129b();
            }
        }

        @GuardedBy("mLock")
        /* renamed from: b */
        private final void m18129b() {
            int i = this.f23669d;
            int i2 = this.f23670e;
            int i3 = i + i2 + this.f23671f;
            int i4 = this.f23667b;
            if (i3 != i4) {
                return;
            }
            if (this.f23672g != null) {
                C4175ai<Void> aiVar = this.f23668c;
                StringBuilder sb = new StringBuilder(54);
                sb.append(i2);
                sb.append(" out of ");
                sb.append(i4);
                sb.append(" underlying tasks failed");
                aiVar.m18192a(new ExecutionException(sb.toString(), this.f23672g));
            } else if (this.f23673h) {
                this.f23668c.m18188f();
            } else {
                this.f23668c.m18191a((C4175ai<Void>) null);
            }
        }
    }

    /* renamed from: a */
    public static <TResult> AbstractC4189k<TResult> m18146a() {
        C4175ai aiVar = new C4175ai();
        aiVar.m18188f();
        return aiVar;
    }

    /* renamed from: a */
    public static <TResult> AbstractC4189k<TResult> m18139a(@NonNull Callable<TResult> callable) {
        return m18138a(C4191m.f23662a, callable);
    }

    /* renamed from: a */
    public static <TResult> AbstractC4189k<TResult> m18138a(@NonNull Executor executor, @NonNull Callable<TResult> callable) {
        C3156aa.m21634a(executor, "Executor must not be null");
        C3156aa.m21634a(callable, "Callback must not be null");
        C4175ai aiVar = new C4175ai();
        executor.execute(new RunnableC4177aj(aiVar, callable));
        return aiVar;
    }

    /* renamed from: a */
    public static <TResult> TResult m18145a(@NonNull AbstractC4189k<TResult> kVar) throws ExecutionException, InterruptedException {
        C3156aa.m21642a();
        C3156aa.m21634a(kVar, "Task must not be null");
        if (kVar.mo18176a()) {
            return (TResult) m18136b(kVar);
        }
        C4194a aVar = new C4194a(null);
        m18143a((AbstractC4189k<?>) kVar, (AbstractC4195b) aVar);
        aVar.m18130b();
        return (TResult) m18136b(kVar);
    }

    /* renamed from: a */
    public static <TResult> TResult m18144a(@NonNull AbstractC4189k<TResult> kVar, long j, @NonNull TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        C3156aa.m21642a();
        C3156aa.m21634a(kVar, "Task must not be null");
        C3156aa.m21634a(timeUnit, "TimeUnit must not be null");
        if (kVar.mo18176a()) {
            return (TResult) m18136b(kVar);
        }
        C4194a aVar = new C4194a(null);
        m18143a((AbstractC4189k<?>) kVar, (AbstractC4195b) aVar);
        if (aVar.m18131a(j, timeUnit)) {
            return (TResult) m18136b(kVar);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    /* renamed from: a */
    public static AbstractC4189k<Void> m18140a(Collection<? extends AbstractC4189k<?>> collection) {
        if (collection.isEmpty()) {
            return m18141a((Object) null);
        }
        Iterator<? extends AbstractC4189k<?>> it = collection.iterator();
        while (it.hasNext()) {
            if (((AbstractC4189k) it.next()) == null) {
                throw new NullPointerException("null tasks are not accepted");
            }
        }
        C4175ai aiVar = new C4175ai();
        C4196c cVar = new C4196c(collection.size(), aiVar);
        Iterator<? extends AbstractC4189k<?>> it2 = collection.iterator();
        while (it2.hasNext()) {
            m18143a((AbstractC4189k) it2.next(), cVar);
        }
        return aiVar;
    }

    /* renamed from: a */
    public static AbstractC4189k<Void> m18137a(AbstractC4189k<?>... kVarArr) {
        if (kVarArr.length == 0) {
            return m18141a((Object) null);
        }
        return m18140a((Collection<? extends AbstractC4189k<?>>) Arrays.asList(kVarArr));
    }

    /* renamed from: b */
    public static <TResult> AbstractC4189k<List<TResult>> m18135b(Collection<? extends AbstractC4189k<?>> collection) {
        return (AbstractC4189k<List<TResult>>) m18140a(collection).mo18171a(new C4178ak(collection));
    }

    /* renamed from: b */
    public static <TResult> AbstractC4189k<List<TResult>> m18134b(AbstractC4189k<?>... kVarArr) {
        return m18135b(Arrays.asList(kVarArr));
    }

    /* renamed from: c */
    public static AbstractC4189k<List<AbstractC4189k<?>>> m18133c(Collection<? extends AbstractC4189k<?>> collection) {
        return m18140a(collection).mo18157b(new C4179al(collection));
    }

    /* renamed from: c */
    public static AbstractC4189k<List<AbstractC4189k<?>>> m18132c(AbstractC4189k<?>... kVarArr) {
        return m18133c(Arrays.asList(kVarArr));
    }

    /* renamed from: b */
    private static <TResult> TResult m18136b(AbstractC4189k<TResult> kVar) throws ExecutionException {
        if (kVar.mo18158b()) {
            return kVar.mo18154d();
        }
        if (kVar.mo18155c()) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(kVar.mo18153e());
    }

    /* renamed from: a */
    private static void m18143a(AbstractC4189k<?> kVar, AbstractC4195b bVar) {
        kVar.mo18160a(C4191m.f23663b, (AbstractC4185g<? super Object>) bVar);
        kVar.mo18161a(C4191m.f23663b, (AbstractC4184f) bVar);
        kVar.mo18163a(C4191m.f23663b, (AbstractC4182d) bVar);
    }

    private C4193n() {
    }
}
