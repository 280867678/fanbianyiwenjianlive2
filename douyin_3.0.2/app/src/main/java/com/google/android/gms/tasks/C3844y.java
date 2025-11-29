package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;

/* renamed from: com.google.android.gms.tasks.y */
/* loaded from: classes.dex */
final class C3844y<TResult> implements AbstractC3808ae<TResult> {

    /* renamed from: a */
    private final Executor f21669a;

    /* renamed from: b */
    private final Object f21670b = new Object();
    @GuardedBy("mLock")

    /* renamed from: c */
    private AbstractC3821f f21671c;

    public C3844y(@NonNull Executor executor, @NonNull AbstractC3821f fVar) {
        this.f21669a = executor;
        this.f21671c = fVar;
    }

    @Override // com.google.android.gms.tasks.AbstractC3808ae
    /* renamed from: a */
    public final void mo15528a(@NonNull AbstractC3826k<TResult> kVar) {
        if (!kVar.mo15573b() && !kVar.mo15570c()) {
            synchronized (this.f21670b) {
                if (this.f21671c != null) {
                    this.f21669a.execute(new RunnableC3845z(this, kVar));
                }
            }
        }
    }

    @Override // com.google.android.gms.tasks.AbstractC3808ae
    /* renamed from: a */
    public final void mo15529a() {
        synchronized (this.f21670b) {
            this.f21671c = null;
        }
    }
}
