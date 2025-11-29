package com.coloros.ocs.base.p129b;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.coloros.ocs.base.b.s */
/* loaded from: classes2.dex */
public final class C4048s<TResult> implements AbstractC4042m<TResult> {

    /* renamed from: a */
    private Executor f11774a;

    /* renamed from: b */
    private final Object f11775b = new Object();
    @GuardedBy("mLock")

    /* renamed from: c */
    private volatile AbstractC4029d f11776c;

    public C4048s(@NonNull Executor executor, @NonNull AbstractC4029d dVar) {
        this.f11774a = executor;
        this.f11776c = dVar;
    }

    /* renamed from: a */
    public final AbstractC4029d m57058a() {
        AbstractC4029d dVar;
        synchronized (this.f11775b) {
            dVar = this.f11776c;
        }
        return dVar;
    }

    @Override // com.coloros.ocs.base.p129b.AbstractC4042m
    /* renamed from: a */
    public final void mo57055a(@NonNull AbstractC4032g<TResult> gVar) {
        if (!gVar.mo57089b() && !gVar.mo57084c()) {
            synchronized (this.f11775b) {
                if (this.f11776c != null) {
                    this.f11774a.execute(new RunnableC4049t(this, gVar));
                }
            }
        }
    }
}
