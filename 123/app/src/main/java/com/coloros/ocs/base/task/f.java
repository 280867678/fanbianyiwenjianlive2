package com.coloros.ocs.base.task;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public final class f<TResult> implements b<TResult> {
    final Object a = new Object();
    private Executor b;
    @GuardedBy("mLock")
    private volatile OnCompleteListener<TResult> c;

    public f(@NonNull Executor executor, @NonNull OnCompleteListener<TResult> onCompleteListener) {
        this.b = executor;
        this.c = onCompleteListener;
    }

    public final OnCompleteListener<TResult> a() {
        OnCompleteListener<TResult> onCompleteListener;
        synchronized (this.a) {
            onCompleteListener = this.c;
        }
        return onCompleteListener;
    }

    @Override // com.coloros.ocs.base.task.b
    public final void a(@NonNull Task<TResult> task) {
        synchronized (this.a) {
            if (this.c != null) {
                this.b.execute(new g(this, task));
            }
        }
    }
}
