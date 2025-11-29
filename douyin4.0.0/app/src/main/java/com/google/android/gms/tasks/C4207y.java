package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;

/* renamed from: com.google.android.gms.tasks.y */
/* loaded from: classes.dex */
final class C4207y<TResult> implements AbstractC4171ae<TResult> {

    /* renamed from: a */
    private final Executor f23695a;

    /* renamed from: b */
    private final Object f23696b = new Object();
    @GuardedBy("mLock")

    /* renamed from: c */
    private AbstractC4184f f23697c;

    public C4207y(@NonNull Executor executor, @NonNull AbstractC4184f fVar) {
        this.f23695a = executor;
        this.f23697c = fVar;
    }

    @Override // com.google.android.gms.tasks.AbstractC4171ae
    /* renamed from: a */
    public final void mo18113a(@NonNull AbstractC4189k<TResult> kVar) {
        if (!kVar.mo18158b() && !kVar.mo18155c()) {
            synchronized (this.f23696b) {
                if (this.f23697c != null) {
                    this.f23695a.execute(new RunnableC4208z(this, kVar));
                }
            }
        }
    }

    @Override // com.google.android.gms.tasks.AbstractC4171ae
    /* renamed from: a */
    public final void mo18114a() {
        synchronized (this.f23696b) {
            this.f23697c = null;
        }
    }
}
