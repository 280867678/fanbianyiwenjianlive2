package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;

/* renamed from: com.google.android.gms.tasks.aa */
/* loaded from: classes.dex */
final class C4167aa<TResult> implements AbstractC4171ae<TResult> {

    /* renamed from: a */
    private final Executor f23635a;

    /* renamed from: b */
    private final Object f23636b = new Object();
    @GuardedBy("mLock")

    /* renamed from: c */
    private AbstractC4185g<? super TResult> f23637c;

    public C4167aa(@NonNull Executor executor, @NonNull AbstractC4185g<? super TResult> gVar) {
        this.f23635a = executor;
        this.f23637c = gVar;
    }

    @Override // com.google.android.gms.tasks.AbstractC4171ae
    /* renamed from: a */
    public final void mo18113a(@NonNull AbstractC4189k<TResult> kVar) {
        if (kVar.mo18158b()) {
            synchronized (this.f23636b) {
                if (this.f23637c != null) {
                    this.f23635a.execute(new RunnableC4168ab(this, kVar));
                }
            }
        }
    }

    @Override // com.google.android.gms.tasks.AbstractC4171ae
    /* renamed from: a */
    public final void mo18114a() {
        synchronized (this.f23636b) {
            this.f23637c = null;
        }
    }
}
