package com.coloros.ocs.base.task;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.coloros.ocs.base.task.d */
/* loaded from: classes6.dex */
public final class C1634d<TResult> implements AbstractC1632b<TResult> {

    /* renamed from: a */
    private Executor f1025a;

    /* renamed from: b */
    private final Object f1026b = new Object();
    @GuardedBy("mLock")

    /* renamed from: c */
    private volatile OnCanceledListener f1027c;

    public C1634d(@NonNull Executor executor, @NonNull OnCanceledListener onCanceledListener) {
        this.f1025a = executor;
        this.f1027c = onCanceledListener;
    }

    /* renamed from: a */
    public final OnCanceledListener m1808a() {
        OnCanceledListener onCanceledListener;
        synchronized (this.f1026b) {
            onCanceledListener = this.f1027c;
        }
        return onCanceledListener;
    }

    @Override // com.coloros.ocs.base.task.AbstractC1632b
    /* renamed from: a */
    public final void mo1804a(@NonNull Task task) {
        if (task.isCanceled()) {
            synchronized (this.f1026b) {
                if (this.f1027c != null) {
                    this.f1025a.execute(new RunnableC1635e(this));
                }
            }
        }
    }
}
