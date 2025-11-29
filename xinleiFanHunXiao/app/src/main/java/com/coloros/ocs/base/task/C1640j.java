package com.coloros.ocs.base.task;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.coloros.ocs.base.task.j */
/* loaded from: classes6.dex */
public final class C1640j<TResult> implements AbstractC1632b<TResult> {

    /* renamed from: a */
    private Executor f1039a;

    /* renamed from: b */
    private final Object f1040b = new Object();
    @GuardedBy("mLock")

    /* renamed from: c */
    private volatile OnSuccessListener<? super TResult> f1041c;

    public C1640j(@NonNull Executor executor, @NonNull OnSuccessListener<? super TResult> onSuccessListener) {
        this.f1039a = executor;
        this.f1041c = onSuccessListener;
    }

    /* renamed from: a */
    public final OnSuccessListener<? super TResult> m1805a() {
        OnSuccessListener<? super TResult> onSuccessListener;
        synchronized (this.f1040b) {
            onSuccessListener = this.f1041c;
        }
        return onSuccessListener;
    }

    @Override // com.coloros.ocs.base.task.AbstractC1632b
    /* renamed from: a */
    public final void mo1804a(@NonNull Task<TResult> task) {
        if (task.isSuccessful()) {
            synchronized (this.f1040b) {
                if (this.f1041c != null) {
                    this.f1039a.execute(new RunnableC1641k(this, task));
                }
            }
        }
    }
}
