package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.a0;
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

/* loaded from: classes.dex */
public final class n {

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class a implements b {

        /* renamed from: a  reason: collision with root package name */
        private final CountDownLatch f6733a;

        private a() {
            this.f6733a = new CountDownLatch(1);
        }

        @Override // com.google.android.gms.tasks.g
        public final void a(Object obj) {
            this.f6733a.countDown();
        }

        public final void b() throws InterruptedException {
            this.f6733a.await();
        }

        @Override // com.google.android.gms.tasks.f
        public final void a(@NonNull Exception exc) {
            this.f6733a.countDown();
        }

        /* synthetic */ a(j0 j0Var) {
            this();
        }

        @Override // com.google.android.gms.tasks.d
        public final void a() {
            this.f6733a.countDown();
        }

        public final boolean a(long j, TimeUnit timeUnit) throws InterruptedException {
            return this.f6733a.await(j, timeUnit);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface b extends d, f, g<Object> {
    }

    private n() {
    }

    public static <TResult> k<TResult> a(TResult tresult) {
        i0 i0Var = new i0();
        i0Var.a((i0) tresult);
        return i0Var;
    }

    public static k<List<k<?>>> b(Collection<? extends k<?>> collection) {
        return a(collection).b(new l0(collection));
    }

    public static <TResult> k<List<TResult>> c(Collection<? extends k<?>> collection) {
        return (k<List<TResult>>) a(collection).a(new k0(collection));
    }

    public static <TResult> k<TResult> a(@NonNull Exception exc) {
        i0 i0Var = new i0();
        i0Var.a(exc);
        return i0Var;
    }

    public static k<List<k<?>>> b(k<?>... kVarArr) {
        return b(Arrays.asList(kVarArr));
    }

    public static <TResult> k<List<TResult>> c(k<?>... kVarArr) {
        return c(Arrays.asList(kVarArr));
    }

    private static <TResult> TResult b(k<TResult> kVar) throws ExecutionException {
        if (kVar.e()) {
            return kVar.b();
        }
        if (kVar.c()) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(kVar.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class c implements b {

        /* renamed from: a  reason: collision with root package name */
        private final Object f6734a = new Object();

        /* renamed from: b  reason: collision with root package name */
        private final int f6735b;

        /* renamed from: c  reason: collision with root package name */
        private final i0<Void> f6736c;
        @GuardedBy("mLock")

        /* renamed from: d  reason: collision with root package name */
        private int f6737d;
        @GuardedBy("mLock")
        private int e;
        @GuardedBy("mLock")
        private int f;
        @GuardedBy("mLock")
        private Exception g;
        @GuardedBy("mLock")
        private boolean h;

        public c(int i, i0<Void> i0Var) {
            this.f6735b = i;
            this.f6736c = i0Var;
        }

        @GuardedBy("mLock")
        private final void b() {
            int i = this.f6737d;
            int i2 = this.e;
            int i3 = i + i2 + this.f;
            int i4 = this.f6735b;
            if (i3 != i4) {
                return;
            }
            if (this.g != null) {
                i0<Void> i0Var = this.f6736c;
                StringBuilder sb = new StringBuilder(54);
                sb.append(i2);
                sb.append(" out of ");
                sb.append(i4);
                sb.append(" underlying tasks failed");
                i0Var.a(new ExecutionException(sb.toString(), this.g));
            } else if (this.h) {
                this.f6736c.f();
            } else {
                this.f6736c.a((i0<Void>) null);
            }
        }

        @Override // com.google.android.gms.tasks.f
        public final void a(@NonNull Exception exc) {
            synchronized (this.f6734a) {
                this.e++;
                this.g = exc;
                b();
            }
        }

        @Override // com.google.android.gms.tasks.g
        public final void a(Object obj) {
            synchronized (this.f6734a) {
                this.f6737d++;
                b();
            }
        }

        @Override // com.google.android.gms.tasks.d
        public final void a() {
            synchronized (this.f6734a) {
                this.f++;
                this.h = true;
                b();
            }
        }
    }

    public static <TResult> k<TResult> a() {
        i0 i0Var = new i0();
        i0Var.f();
        return i0Var;
    }

    public static <TResult> k<TResult> a(@NonNull Callable<TResult> callable) {
        return a(m.f6731a, callable);
    }

    public static <TResult> k<TResult> a(@NonNull Executor executor, @NonNull Callable<TResult> callable) {
        a0.a(executor, "Executor must not be null");
        a0.a(callable, "Callback must not be null");
        i0 i0Var = new i0();
        executor.execute(new j0(i0Var, callable));
        return i0Var;
    }

    public static <TResult> TResult a(@NonNull k<TResult> kVar) throws ExecutionException, InterruptedException {
        a0.a();
        a0.a(kVar, "Task must not be null");
        if (kVar.d()) {
            return (TResult) b(kVar);
        }
        a aVar = new a(null);
        a((k<?>) kVar, (b) aVar);
        aVar.b();
        return (TResult) b(kVar);
    }

    public static <TResult> TResult a(@NonNull k<TResult> kVar, long j, @NonNull TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        a0.a();
        a0.a(kVar, "Task must not be null");
        a0.a(timeUnit, "TimeUnit must not be null");
        if (kVar.d()) {
            return (TResult) b(kVar);
        }
        a aVar = new a(null);
        a((k<?>) kVar, (b) aVar);
        if (aVar.a(j, timeUnit)) {
            return (TResult) b(kVar);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    public static k<Void> a(Collection<? extends k<?>> collection) {
        if (collection.isEmpty()) {
            return a((Object) null);
        }
        Iterator<? extends k<?>> it = collection.iterator();
        while (it.hasNext()) {
            if (((k) it.next()) == null) {
                throw new NullPointerException("null tasks are not accepted");
            }
        }
        i0 i0Var = new i0();
        c cVar = new c(collection.size(), i0Var);
        Iterator<? extends k<?>> it2 = collection.iterator();
        while (it2.hasNext()) {
            a((k) it2.next(), cVar);
        }
        return i0Var;
    }

    public static k<Void> a(k<?>... kVarArr) {
        if (kVarArr.length == 0) {
            return a((Object) null);
        }
        return a((Collection<? extends k<?>>) Arrays.asList(kVarArr));
    }

    private static void a(k<?> kVar, b bVar) {
        kVar.a(m.f6732b, (g<? super Object>) bVar);
        kVar.a(m.f6732b, (f) bVar);
        kVar.a(m.f6732b, (d) bVar);
    }
}
