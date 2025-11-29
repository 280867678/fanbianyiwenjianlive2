package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;

/* renamed from: com.google.android.gms.tasks.w */
/* loaded from: classes.dex */
final class C4205w<TResult> implements AbstractC4171ae<TResult> {

    /* renamed from: a */
    private final Executor f23690a;

    /* renamed from: b */
    private final Object f23691b = new Object();
    @GuardedBy("mLock")

    /* renamed from: c */
    private AbstractC4183e<TResult> f23692c;

    public C4205w(@NonNull Executor executor, @NonNull AbstractC4183e<TResult> eVar) {
        this.f23690a = executor;
        this.f23692c = eVar;
    }

    @Override // com.google.android.gms.tasks.AbstractC4171ae
    /* renamed from: a */
    public final void mo18113a(@NonNull AbstractC4189k<TResult> kVar) {
        synchronized (this.f23691b) {
            if (this.f23692c != null) {
                this.f23690a.execute(new RunnableC4206x(this, kVar));
            }
        }
    }

    @Override // com.google.android.gms.tasks.AbstractC4171ae
    /* renamed from: a */
    public final void mo18114a() {
        synchronized (this.f23691b) {
            this.f23692c = null;
        }
    }
}
