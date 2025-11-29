package com.coloros.ocs.base.task;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.coloros.ocs.base.task.f */
/* loaded from: classes6.dex */
public final class C1636f<TResult> implements AbstractC1632b<TResult> {

    /* renamed from: a */
    final Object f1029a = new Object();

    /* renamed from: b */
    private Executor f1030b;
    @GuardedBy("mLock")

    /* renamed from: c */
    private volatile OnCompleteListener<TResult> f1031c;

    public C1636f(@NonNull Executor executor, @NonNull OnCompleteListener<TResult> onCompleteListener) {
        this.f1030b = executor;
        this.f1031c = onCompleteListener;
    }

    /* renamed from: a */
    public final OnCompleteListener<TResult> m1807a() {
        OnCompleteListener<TResult> onCompleteListener;
        synchronized (this.f1029a) {
            onCompleteListener = this.f1031c;
        }
        return onCompleteListener;
    }

    @Override // com.coloros.ocs.base.task.AbstractC1632b
    /* renamed from: a */
    public final void mo1804a(@NonNull Task<TResult> task) {
        synchronized (this.f1029a) {
            if (this.f1031c != null) {
                this.f1030b.execute(new RunnableC1637g(this, task));
            }
        }
    }
}
