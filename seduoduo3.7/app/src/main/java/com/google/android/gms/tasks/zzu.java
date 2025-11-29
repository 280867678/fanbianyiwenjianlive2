package com.google.android.gms.tasks;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import com.google.android.gms.common.internal.Preconditions;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class zzu<TResult> extends Task<TResult> {

    /* renamed from: a */
    public final Object f22101a = new Object();

    /* renamed from: b */
    public final zzr<TResult> f22102b = new zzr<>();

    /* renamed from: c */
    public boolean f22103c;

    /* renamed from: d */
    public volatile boolean f22104d;

    /* renamed from: e */
    public TResult f22105e;

    /* renamed from: f */
    public Exception f22106f;

    /* loaded from: classes.dex */
    private static class zza extends LifecycleCallback {

        /* renamed from: a */
        public final List<WeakReference<zzq<?>>> f22107a;

        @Override // com.google.android.gms.common.api.internal.LifecycleCallback
        @MainThread
        /* renamed from: d */
        public void mo21831d() {
            synchronized (this.f22107a) {
                for (WeakReference<zzq<?>> weakReference : this.f22107a) {
                    zzq<?> zzqVar = weakReference.get();
                    if (zzqVar != null) {
                        zzqVar.cancel();
                    }
                }
                this.f22107a.clear();
            }
        }
    }

    @Override // com.google.android.gms.tasks.Task
    @Nullable
    /* renamed from: a */
    public final Exception mo21853a() {
        Exception exc;
        synchronized (this.f22101a) {
            exc = this.f22106f;
        }
        return exc;
    }

    @Override // com.google.android.gms.tasks.Task
    /* renamed from: b */
    public final TResult mo21843b() {
        TResult tresult;
        synchronized (this.f22101a) {
            m21835g();
            m21833i();
            if (this.f22106f == null) {
                tresult = this.f22105e;
            } else {
                throw new RuntimeExecutionException(this.f22106f);
            }
        }
        return tresult;
    }

    @Override // com.google.android.gms.tasks.Task
    /* renamed from: c */
    public final boolean mo21839c() {
        return this.f22104d;
    }

    @Override // com.google.android.gms.tasks.Task
    /* renamed from: d */
    public final boolean mo21838d() {
        boolean z;
        synchronized (this.f22101a) {
            z = this.f22103c;
        }
        return z;
    }

    @Override // com.google.android.gms.tasks.Task
    /* renamed from: e */
    public final boolean mo21837e() {
        boolean z;
        synchronized (this.f22101a) {
            z = this.f22103c && !this.f22104d && this.f22106f == null;
        }
        return z;
    }

    /* renamed from: f */
    public final boolean m21836f() {
        synchronized (this.f22101a) {
            if (this.f22103c) {
                return false;
            }
            this.f22103c = true;
            this.f22104d = true;
            this.f22102b.m21856a(this);
            return true;
        }
    }

    /* renamed from: g */
    public final void m21835g() {
        Preconditions.m24849b(this.f22103c, "Task is not yet complete");
    }

    /* renamed from: h */
    public final void m21834h() {
        Preconditions.m24849b(!this.f22103c, "Task is already complete");
    }

    /* renamed from: i */
    public final void m21833i() {
        if (this.f22104d) {
            throw new CancellationException("Task is already canceled.");
        }
    }

    /* renamed from: j */
    public final void m21832j() {
        synchronized (this.f22101a) {
            if (this.f22103c) {
                this.f22102b.m21856a(this);
            }
        }
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    /* renamed from: a */
    public final Task<TResult> mo21845a(@NonNull Executor executor, @NonNull OnSuccessListener<? super TResult> onSuccessListener) {
        this.f22102b.m21855a(new zzm(executor, onSuccessListener));
        m21832j();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    /* renamed from: a */
    public final Task<TResult> mo21846a(@NonNull Executor executor, @NonNull OnFailureListener onFailureListener) {
        this.f22102b.m21855a(new zzk(executor, onFailureListener));
        m21832j();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    /* renamed from: a */
    public final <TContinuationResult> Task<TContinuationResult> mo21852a(@NonNull Continuation<TResult, TContinuationResult> continuation) {
        return mo21848a(TaskExecutors.f22049a, continuation);
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    /* renamed from: b */
    public final <TContinuationResult> Task<TContinuationResult> mo21840b(@NonNull Executor executor, @NonNull Continuation<TResult, Task<TContinuationResult>> continuation) {
        zzu zzuVar = new zzu();
        this.f22102b.m21855a(new zze(executor, continuation, zzuVar));
        m21832j();
        return zzuVar;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    /* renamed from: a */
    public final <TContinuationResult> Task<TContinuationResult> mo21848a(@NonNull Executor executor, @NonNull Continuation<TResult, TContinuationResult> continuation) {
        zzu zzuVar = new zzu();
        this.f22102b.m21855a(new zzc(executor, continuation, zzuVar));
        m21832j();
        return zzuVar;
    }

    /* renamed from: b */
    public final boolean m21841b(TResult tresult) {
        synchronized (this.f22101a) {
            if (this.f22103c) {
                return false;
            }
            this.f22103c = true;
            this.f22105e = tresult;
            this.f22102b.m21856a(this);
            return true;
        }
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    /* renamed from: a */
    public final Task<TResult> mo21847a(@NonNull Executor executor, @NonNull OnCanceledListener onCanceledListener) {
        this.f22102b.m21855a(new zzg(executor, onCanceledListener));
        m21832j();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    /* renamed from: a */
    public final <TContinuationResult> Task<TContinuationResult> mo21844a(Executor executor, SuccessContinuation<TResult, TContinuationResult> successContinuation) {
        zzu zzuVar = new zzu();
        this.f22102b.m21855a(new zzo(executor, successContinuation, zzuVar));
        m21832j();
        return zzuVar;
    }

    @Override // com.google.android.gms.tasks.Task
    @NonNull
    /* renamed from: a */
    public final <TContinuationResult> Task<TContinuationResult> mo21851a(@NonNull SuccessContinuation<TResult, TContinuationResult> successContinuation) {
        return mo21844a(TaskExecutors.f22049a, successContinuation);
    }

    /* renamed from: a */
    public final void m21849a(TResult tresult) {
        synchronized (this.f22101a) {
            m21834h();
            this.f22103c = true;
            this.f22105e = tresult;
        }
        this.f22102b.m21856a(this);
    }

    /* renamed from: b */
    public final boolean m21842b(@NonNull Exception exc) {
        Preconditions.m24857a(exc, "Exception must not be null");
        synchronized (this.f22101a) {
            if (this.f22103c) {
                return false;
            }
            this.f22103c = true;
            this.f22106f = exc;
            this.f22102b.m21856a(this);
            return true;
        }
    }

    /* renamed from: a */
    public final void m21850a(@NonNull Exception exc) {
        Preconditions.m24857a(exc, "Exception must not be null");
        synchronized (this.f22101a) {
            m21834h();
            this.f22103c = true;
            this.f22106f = exc;
        }
        this.f22102b.m21856a(this);
    }
}
