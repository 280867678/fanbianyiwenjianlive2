package com.coloros.ocs.base.task;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.coloros.ocs.base.task.h */
/* loaded from: classes7.dex */
public final class C1637h<TResult> implements AbstractC1631b<TResult> {

    /* renamed from: a */
    private Executor f1034a;

    /* renamed from: b */
    private final Object f1035b = new Object();
    @GuardedBy("mLock")

    /* renamed from: c */
    private volatile OnFailureListener f1036c;

    public C1637h(@NonNull Executor executor, @NonNull OnFailureListener onFailureListener) {
        this.f1034a = executor;
        this.f1036c = onFailureListener;
    }

    /* renamed from: a */
    public final OnFailureListener m1679a() {
        OnFailureListener onFailureListener;
        synchronized (this.f1035b) {
            onFailureListener = this.f1036c;
        }
        return onFailureListener;
    }

    @Override // com.coloros.ocs.base.task.AbstractC1631b
    /* renamed from: a */
    public final void mo1677a(@NonNull Task<TResult> task) {
        if (!task.isSuccessful() && !task.isCanceled()) {
            synchronized (this.f1035b) {
                if (this.f1036c != null) {
                    this.f1034a.execute(new RunnableC1638i(this, task));
                }
            }
        }
    }
}
