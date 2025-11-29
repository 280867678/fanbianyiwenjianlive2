package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;

/* renamed from: com.google.android.gms.tasks.aa */
/* loaded from: classes.dex */
final class C3804aa<TResult> implements AbstractC3808ae<TResult> {

    /* renamed from: a */
    private final Executor f21609a;

    /* renamed from: b */
    private final Object f21610b = new Object();
    @GuardedBy("mLock")

    /* renamed from: c */
    private AbstractC3822g<? super TResult> f21611c;

    public C3804aa(@NonNull Executor executor, @NonNull AbstractC3822g<? super TResult> gVar) {
        this.f21609a = executor;
        this.f21611c = gVar;
    }

    @Override // com.google.android.gms.tasks.AbstractC3808ae
    /* renamed from: a */
    public final void mo15528a(@NonNull AbstractC3826k<TResult> kVar) {
        if (kVar.mo15573b()) {
            synchronized (this.f21610b) {
                if (this.f21611c != null) {
                    this.f21609a.execute(new RunnableC3805ab(this, kVar));
                }
            }
        }
    }

    @Override // com.google.android.gms.tasks.AbstractC3808ae
    /* renamed from: a */
    public final void mo15529a() {
        synchronized (this.f21610b) {
            this.f21611c = null;
        }
    }
}
