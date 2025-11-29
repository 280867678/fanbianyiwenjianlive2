package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;

/* renamed from: com.google.android.gms.tasks.u */
/* loaded from: classes.dex */
final class C3840u<TResult> implements AbstractC3808ae<TResult> {

    /* renamed from: a */
    private final Executor f21660a;

    /* renamed from: b */
    private final Object f21661b = new Object();
    @GuardedBy("mLock")

    /* renamed from: c */
    private AbstractC3819d f21662c;

    public C3840u(@NonNull Executor executor, @NonNull AbstractC3819d dVar) {
        this.f21660a = executor;
        this.f21662c = dVar;
    }

    @Override // com.google.android.gms.tasks.AbstractC3808ae
    /* renamed from: a */
    public final void mo15528a(@NonNull AbstractC3826k kVar) {
        if (kVar.mo15570c()) {
            synchronized (this.f21661b) {
                if (this.f21662c != null) {
                    this.f21660a.execute(new RunnableC3841v(this));
                }
            }
        }
    }

    @Override // com.google.android.gms.tasks.AbstractC3808ae
    /* renamed from: a */
    public final void mo15529a() {
        synchronized (this.f21661b) {
            this.f21662c = null;
        }
    }
}
