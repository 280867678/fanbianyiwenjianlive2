package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;

/* renamed from: com.google.android.gms.tasks.w */
/* loaded from: classes.dex */
final class C3842w<TResult> implements AbstractC3808ae<TResult> {

    /* renamed from: a */
    private final Executor f21664a;

    /* renamed from: b */
    private final Object f21665b = new Object();
    @GuardedBy("mLock")

    /* renamed from: c */
    private AbstractC3820e<TResult> f21666c;

    public C3842w(@NonNull Executor executor, @NonNull AbstractC3820e<TResult> eVar) {
        this.f21664a = executor;
        this.f21666c = eVar;
    }

    @Override // com.google.android.gms.tasks.AbstractC3808ae
    /* renamed from: a */
    public final void mo15528a(@NonNull AbstractC3826k<TResult> kVar) {
        synchronized (this.f21665b) {
            if (this.f21666c != null) {
                this.f21664a.execute(new RunnableC3843x(this, kVar));
            }
        }
    }

    @Override // com.google.android.gms.tasks.AbstractC3808ae
    /* renamed from: a */
    public final void mo15529a() {
        synchronized (this.f21665b) {
            this.f21666c = null;
        }
    }
}
