package com.coloros.ocs.base.p129b;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.coloros.ocs.base.b.u */
/* loaded from: classes2.dex */
public final class C4050u<TResult> implements AbstractC4042m<TResult> {

    /* renamed from: a */
    private Executor f11779a;

    /* renamed from: b */
    private final Object f11780b = new Object();
    @GuardedBy("mLock")

    /* renamed from: c */
    private volatile AbstractC4030e<? super TResult> f11781c;

    public C4050u(@NonNull Executor executor, @NonNull AbstractC4030e<? super TResult> eVar) {
        this.f11779a = executor;
        this.f11781c = eVar;
    }

    /* renamed from: a */
    public final AbstractC4030e<? super TResult> m57057a() {
        AbstractC4030e<? super TResult> eVar;
        synchronized (this.f11780b) {
            eVar = this.f11781c;
        }
        return eVar;
    }

    @Override // com.coloros.ocs.base.p129b.AbstractC4042m
    /* renamed from: a */
    public final void mo57055a(@NonNull AbstractC4032g<TResult> gVar) {
        if (gVar.mo57089b()) {
            synchronized (this.f11780b) {
                if (this.f11781c != null) {
                    this.f11779a.execute(new RunnableC4051v(this, gVar));
                }
            }
        }
    }
}
