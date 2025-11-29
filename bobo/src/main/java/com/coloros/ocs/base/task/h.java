package com.coloros.ocs.base.task;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* access modifiers changed from: package-private */
public final class h<TResult> implements b<TResult> {
    private Executor a;
    private final Object b = new Object();
    @GuardedBy("mLock")
    private volatile OnFailureListener c;

    public h(@NonNull Executor executor, @NonNull OnFailureListener onFailureListener) {
        this.a = executor;
        this.c = onFailureListener;
    }

    public final OnFailureListener a() {
        OnFailureListener onFailureListener;
        synchronized (this.b) {
            onFailureListener = this.c;
        }
        return onFailureListener;
    }

    @Override // com.coloros.ocs.base.task.b
    public final void a(@NonNull Task<TResult> task) {
        if (!task.isSuccessful() && !task.isCanceled()) {
            synchronized (this.b) {
                if (this.c != null) {
                    this.a.execute(new i(this, task));
                }
            }
        }
    }
}
