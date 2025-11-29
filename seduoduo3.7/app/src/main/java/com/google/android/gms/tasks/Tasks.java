package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
public final class Tasks {

    /* loaded from: classes.dex */
    private static final class zza implements zzb {

        /* renamed from: a */
        public final CountDownLatch f22052a;

        public zza() {
            this.f22052a = new CountDownLatch(1);
        }

        @Override // com.google.android.gms.tasks.OnFailureListener
        /* renamed from: a */
        public final void mo21859a(@NonNull Exception exc) {
            this.f22052a.countDown();
        }

        @Override // com.google.android.gms.tasks.OnSuccessListener
        /* renamed from: c */
        public final void mo21858c(Object obj) {
            this.f22052a.countDown();
        }

        @Override // com.google.android.gms.tasks.OnCanceledListener
        /* renamed from: a */
        public final void mo21861a() {
            this.f22052a.countDown();
        }

        public /* synthetic */ zza(zzv zzvVar) {
            this();
        }

        /* renamed from: a */
        public final boolean m21875a(long j, TimeUnit timeUnit) throws InterruptedException {
            return this.f22052a.await(j, timeUnit);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface zzb extends OnCanceledListener, OnFailureListener, OnSuccessListener<Object> {
    }

    /* renamed from: a */
    public static <TResult> Task<TResult> m21879a(TResult tresult) {
        zzu zzuVar = new zzu();
        zzuVar.m21849a((zzu) tresult);
        return zzuVar;
    }

    /* renamed from: a */
    public static <TResult> Task<TResult> m21880a(@NonNull Exception exc) {
        zzu zzuVar = new zzu();
        zzuVar.m21850a(exc);
        return zzuVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class zzc implements zzb {

        /* renamed from: a */
        public final Object f22053a = new Object();

        /* renamed from: b */
        public final int f22054b;

        /* renamed from: c */
        public final zzu<Void> f22055c;

        /* renamed from: d */
        public int f22056d;

        /* renamed from: e */
        public int f22057e;

        /* renamed from: f */
        public int f22058f;

        /* renamed from: g */
        public Exception f22059g;

        /* renamed from: h */
        public boolean f22060h;

        public zzc(int i, zzu<Void> zzuVar) {
            this.f22054b = i;
            this.f22055c = zzuVar;
        }

        @Override // com.google.android.gms.tasks.OnFailureListener
        /* renamed from: a */
        public final void mo21859a(@NonNull Exception exc) {
            synchronized (this.f22053a) {
                this.f22057e++;
                this.f22059g = exc;
                m21874b();
            }
        }

        /* renamed from: b */
        public final void m21874b() {
            int i = this.f22056d;
            int i2 = this.f22057e;
            int i3 = i + i2 + this.f22058f;
            int i4 = this.f22054b;
            if (i3 != i4) {
                return;
            }
            if (this.f22059g != null) {
                zzu<Void> zzuVar = this.f22055c;
                StringBuilder sb = new StringBuilder(54);
                sb.append(i2);
                sb.append(" out of ");
                sb.append(i4);
                sb.append(" underlying tasks failed");
                zzuVar.m21850a(new ExecutionException(sb.toString(), this.f22059g));
            } else if (this.f22060h) {
                this.f22055c.m21836f();
            } else {
                this.f22055c.m21849a((zzu<Void>) null);
            }
        }

        @Override // com.google.android.gms.tasks.OnSuccessListener
        /* renamed from: c */
        public final void mo21858c(Object obj) {
            synchronized (this.f22053a) {
                this.f22056d++;
                m21874b();
            }
        }

        @Override // com.google.android.gms.tasks.OnCanceledListener
        /* renamed from: a */
        public final void mo21861a() {
            synchronized (this.f22053a) {
                this.f22058f++;
                this.f22060h = true;
                m21874b();
            }
        }
    }

    /* renamed from: a */
    public static <TResult> Task<TResult> m21877a(@NonNull Executor executor, @NonNull Callable<TResult> callable) {
        Preconditions.m24857a(executor, "Executor must not be null");
        Preconditions.m24857a(callable, "Callback must not be null");
        zzu zzuVar = new zzu();
        executor.execute(new zzv(zzuVar, callable));
        return zzuVar;
    }

    /* renamed from: a */
    public static <TResult> TResult m21882a(@NonNull Task<TResult> task, long j, @NonNull TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        Preconditions.m24860a();
        Preconditions.m24857a(task, "Task must not be null");
        Preconditions.m24857a(timeUnit, "TimeUnit must not be null");
        if (task.mo21838d()) {
            return (TResult) m21883a((Task<Object>) task);
        }
        zza zzaVar = new zza(null);
        m21881a((Task<?>) task, (zzb) zzaVar);
        if (zzaVar.m21875a(j, timeUnit)) {
            return (TResult) m21883a((Task<Object>) task);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    /* renamed from: a */
    public static Task<Void> m21878a(Collection<? extends Task<?>> collection) {
        if (collection.isEmpty()) {
            return m21879a((Object) null);
        }
        for (Task<?> task : collection) {
            if (task == null) {
                throw new NullPointerException("null tasks are not accepted");
            }
        }
        zzu zzuVar = new zzu();
        zzc zzcVar = new zzc(collection.size(), zzuVar);
        for (Task<?> task2 : collection) {
            m21881a(task2, zzcVar);
        }
        return zzuVar;
    }

    /* renamed from: a */
    public static Task<Void> m21876a(Task<?>... taskArr) {
        if (taskArr.length == 0) {
            return m21879a((Object) null);
        }
        return m21878a((Collection<? extends Task<?>>) Arrays.asList(taskArr));
    }

    /* renamed from: a */
    public static <TResult> TResult m21883a(Task<TResult> task) throws ExecutionException {
        if (task.mo21837e()) {
            return task.mo21843b();
        }
        if (task.mo21839c()) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(task.mo21853a());
    }

    /* renamed from: a */
    public static void m21881a(Task<?> task, zzb zzbVar) {
        task.mo21845a(TaskExecutors.f22050b, (OnSuccessListener<? super Object>) zzbVar);
        task.mo21846a(TaskExecutors.f22050b, (OnFailureListener) zzbVar);
        task.mo21847a(TaskExecutors.f22050b, (OnCanceledListener) zzbVar);
    }
}
