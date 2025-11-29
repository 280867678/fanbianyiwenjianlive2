package com.coloros.ocs.base.task;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.coloros.ocs.base.task.f */
/* loaded from: classes7.dex */
public final class C1635f<TResult> implements AbstractC1631b<TResult> {

    /* renamed from: a */
    final Object f1029a = new Object();

    /* renamed from: b */
    private Executor f1030b;
    @GuardedBy("mLock")

    /* renamed from: c */
    private volatile OnCompleteListener<TResult> f1031c;

    public C1635f(@NonNull Executor executor, @NonNull OnCompleteListener<TResult> onCompleteListener) {
        this.f1030b = executor;
        this.f1031c = onCompleteListener;
    }

    /* renamed from: a */
    public final OnCompleteListener<TResult> m1680a() {
        OnCompleteListener<TResult> onCompleteListener;
        synchronized (this.f1029a) {
            onCompleteListener = this.f1031c;
        }
        return onCompleteListener;
    }

    @Override // com.coloros.ocs.base.task.AbstractC1631b
    /* renamed from: a */
    public final void mo1677a(@NonNull Task<TResult> task) {
        synchronized (this.f1029a) {
            if (this.f1031c != null) {
                this.f1030b.execute(new RunnableC1636g(this, task));
            }
        }
    }
}
