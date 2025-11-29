package com.coloros.ocs.base.task;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.coloros.ocs.base.p026a.C1604c;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* loaded from: classes7.dex */
public class TaskImpl<TResult> extends Task<TResult> {
    @GuardedBy("mLock")

    /* renamed from: b */
    private TResult f1006b;
    @GuardedBy("mLock")

    /* renamed from: c */
    private Exception f1007c;
    @GuardedBy("mLock")

    /* renamed from: e */
    private volatile boolean f1009e;

    /* renamed from: f */
    private volatile boolean f1010f;

    /* renamed from: a */
    private final Object f1005a = new Object();

    /* renamed from: d */
    private C1646q<TResult> f1008d = new C1646q<>();

    @Override // com.coloros.ocs.base.task.Task
    public boolean isComplete() {
        boolean z;
        synchronized (this.f1005a) {
            z = this.f1009e;
        }
        return z;
    }

    @Override // com.coloros.ocs.base.task.Task
    public boolean isCanceled() {
        return this.f1010f;
    }

    @Override // com.coloros.ocs.base.task.Task
    public boolean isSuccessful() {
        boolean z;
        synchronized (this.f1005a) {
            z = this.f1009e && !this.f1010f && this.f1007c == null;
        }
        return z;
    }

    @Override // com.coloros.ocs.base.task.Task
    public TResult getResult() {
        TResult tresult;
        synchronized (this.f1005a) {
            m1688a();
            m1686c();
            if (this.f1007c == null) {
                tresult = this.f1006b;
            } else {
                throw new RuntimeException(this.f1007c);
            }
        }
        return tresult;
    }

    @Override // com.coloros.ocs.base.task.Task
    public <X extends Throwable> TResult getResult(@NonNull Class<X> cls) throws Throwable {
        TResult tresult;
        synchronized (this.f1005a) {
            m1688a();
            m1686c();
            if (cls.isInstance(this.f1007c)) {
                throw cls.cast(this.f1007c);
            } else if (this.f1007c == null) {
                tresult = this.f1006b;
            } else {
                throw new RuntimeException(this.f1007c);
            }
        }
        return tresult;
    }

    @Override // com.coloros.ocs.base.task.Task
    @Nullable
    public Exception getException() {
        Exception exc;
        synchronized (this.f1005a) {
            exc = this.f1007c;
        }
        return exc;
    }

    @Override // com.coloros.ocs.base.task.Task
    @NonNull
    public Task<TResult> addOnSuccessListener(@NonNull OnSuccessListener<? super TResult> onSuccessListener) {
        return addOnSuccessListener(TaskExecutors.MAIN_THREAD, onSuccessListener);
    }

    @Override // com.coloros.ocs.base.task.Task
    @NonNull
    public Task<TResult> addOnSuccessListener(@NonNull Executor executor, @NonNull OnSuccessListener<? super TResult> onSuccessListener) {
        this.f1008d.m1675a(new C1639j(executor, onSuccessListener));
        m1685d();
        return this;
    }

    @Override // com.coloros.ocs.base.task.Task
    @NonNull
    public Task<TResult> addOnFailureListener(@NonNull OnFailureListener onFailureListener) {
        return addOnFailureListener(TaskExecutors.MAIN_THREAD, onFailureListener);
    }

    @Override // com.coloros.ocs.base.task.Task
    @NonNull
    public Task<TResult> addOnFailureListener(@NonNull Executor executor, @NonNull OnFailureListener onFailureListener) {
        this.f1008d.m1675a(new C1637h(executor, onFailureListener));
        m1685d();
        return this;
    }

    @Override // com.coloros.ocs.base.task.Task
    @NonNull
    public Task<TResult> addOnCompleteListener(@NonNull OnCompleteListener<TResult> onCompleteListener) {
        return addOnCompleteListener(TaskExecutors.MAIN_THREAD, onCompleteListener);
    }

    @Override // com.coloros.ocs.base.task.Task
    @NonNull
    public Task<TResult> addOnCompleteListener(@NonNull Executor executor, @NonNull OnCompleteListener<TResult> onCompleteListener) {
        this.f1008d.m1675a(new C1635f(executor, onCompleteListener));
        m1685d();
        return this;
    }

    @Override // com.coloros.ocs.base.task.Task
    @NonNull
    public <TContinuationResult> Task<TContinuationResult> continueWith(@NonNull Continuation<TResult, TContinuationResult> continuation) {
        return continueWith(TaskExecutors.MAIN_THREAD, continuation);
    }

    @Override // com.coloros.ocs.base.task.Task
    @NonNull
    public <TContinuationResult> Task<TContinuationResult> continueWith(@NonNull Executor executor, @NonNull Continuation<TResult, TContinuationResult> continuation) {
        TaskImpl taskImpl = new TaskImpl();
        this.f1008d.m1675a(new C1632c(executor, continuation, taskImpl));
        m1685d();
        return taskImpl;
    }

    @Override // com.coloros.ocs.base.task.Task
    @NonNull
    public <TContinuationResult> Task<TContinuationResult> continueWithTask(@NonNull Continuation<TResult, Task<TContinuationResult>> continuation) {
        return continueWithTask(TaskExecutors.MAIN_THREAD, continuation);
    }

    @Override // com.coloros.ocs.base.task.Task
    @NonNull
    public Task<TResult> addOnCanceledListener(@NonNull OnCanceledListener onCanceledListener) {
        return addOnCanceledListener(TaskExecutors.MAIN_THREAD, onCanceledListener);
    }

    @Override // com.coloros.ocs.base.task.Task
    @NonNull
    public Task<TResult> addOnCanceledListener(@NonNull Executor executor, @NonNull OnCanceledListener onCanceledListener) {
        this.f1008d.m1675a(new C1633d(executor, onCanceledListener));
        m1685d();
        return this;
    }

    @Override // com.coloros.ocs.base.task.Task
    @NonNull
    public <TContinuationResult> Task<TContinuationResult> continueWithTask(@NonNull Executor executor, @NonNull Continuation<TResult, Task<TContinuationResult>> continuation) {
        TaskImpl taskImpl = new TaskImpl();
        this.f1008d.m1675a(new C1632c(executor, continuation, taskImpl));
        m1685d();
        return taskImpl;
    }

    @Override // com.coloros.ocs.base.task.Task
    @NonNull
    public <TContinuationResult> Task<TContinuationResult> onSuccessTask(Executor executor, SuccessContinuation<TResult, TContinuationResult> successContinuation) {
        TaskImpl taskImpl = new TaskImpl();
        this.f1008d.m1675a(new C1642m(executor, successContinuation, taskImpl));
        m1685d();
        return taskImpl;
    }

    @Override // com.coloros.ocs.base.task.Task
    @NonNull
    public <TContinuationResult> Task<TContinuationResult> onSuccessTask(@NonNull SuccessContinuation<TResult, TContinuationResult> successContinuation) {
        return onSuccessTask(TaskExecutors.MAIN_THREAD, successContinuation);
    }

    public void setResult(TResult tresult) {
        synchronized (this.f1005a) {
            m1687b();
            this.f1009e = true;
            this.f1006b = tresult;
        }
        this.f1008d.m1676a(this);
    }

    public boolean trySetResult(TResult tresult) {
        boolean z;
        synchronized (this.f1005a) {
            z = true;
            if (this.f1009e) {
                z = false;
            } else {
                this.f1009e = true;
                this.f1006b = tresult;
                this.f1008d.m1676a(this);
            }
        }
        return z;
    }

    public void setException(@NonNull Exception exc) {
        C1604c.m1740a(exc, "Exception must not be null");
        synchronized (this.f1005a) {
            m1687b();
            this.f1009e = true;
            this.f1007c = exc;
        }
        this.f1008d.m1676a(this);
    }

    public boolean trySetException(@NonNull Exception exc) {
        boolean z;
        C1604c.m1740a(exc, "Exception must not be null");
        synchronized (this.f1005a) {
            z = true;
            if (this.f1009e) {
                z = false;
            } else {
                this.f1009e = true;
                this.f1007c = exc;
                this.f1008d.m1676a(this);
            }
        }
        return z;
    }

    public boolean tryCancel() {
        boolean z;
        synchronized (this.f1005a) {
            z = true;
            if (this.f1009e) {
                z = false;
            } else {
                this.f1009e = true;
                this.f1010f = true;
                this.f1008d.m1676a(this);
            }
        }
        return z;
    }

    @GuardedBy("mLock")
    /* renamed from: a */
    private void m1688a() {
        synchronized (this.f1005a) {
            C1604c.m1738a(this.f1009e, "Task is not yet complete");
        }
    }

    @GuardedBy("mLock")
    /* renamed from: b */
    private void m1687b() {
        synchronized (this.f1005a) {
            C1604c.m1738a(!this.f1009e, "Task is already complete");
        }
    }

    @GuardedBy("mLock")
    /* renamed from: c */
    private void m1686c() {
        if (this.f1010f) {
            throw new CancellationException("Task is already canceled.");
        }
    }

    /* renamed from: d */
    private void m1685d() {
        synchronized (this.f1005a) {
            if (this.f1009e) {
                this.f1008d.m1676a(this);
            }
        }
    }
}
