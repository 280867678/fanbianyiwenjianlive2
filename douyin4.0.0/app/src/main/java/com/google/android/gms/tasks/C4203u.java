package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;

/* renamed from: com.google.android.gms.tasks.u */
/* loaded from: classes.dex */
final class C4203u<TResult> implements AbstractC4171ae<TResult> {

    /* renamed from: a */
    private final Executor f23686a;

    /* renamed from: b */
    private final Object f23687b = new Object();
    @GuardedBy("mLock")

    /* renamed from: c */
    private AbstractC4182d f23688c;

    public C4203u(@NonNull Executor executor, @NonNull AbstractC4182d dVar) {
        this.f23686a = executor;
        this.f23688c = dVar;
    }

    @Override // com.google.android.gms.tasks.AbstractC4171ae
    /* renamed from: a */
    public final void mo18113a(@NonNull AbstractC4189k kVar) {
        if (kVar.mo18155c()) {
            synchronized (this.f23687b) {
                if (this.f23688c != null) {
                    this.f23686a.execute(new RunnableC4204v(this));
                }
            }
        }
    }

    @Override // com.google.android.gms.tasks.AbstractC4171ae
    /* renamed from: a */
    public final void mo18114a() {
        synchronized (this.f23687b) {
            this.f23688c = null;
        }
    }
}
