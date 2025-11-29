package com.coloros.ocs.base.p129b;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.coloros.ocs.base.b.q */
/* loaded from: classes2.dex */
public final class C4046q<TResult> implements AbstractC4042m<TResult> {

    /* renamed from: a */
    final Object f11769a = new Object();

    /* renamed from: b */
    private Executor f11770b;
    @GuardedBy("mLock")

    /* renamed from: c */
    private volatile AbstractC4028c<TResult> f11771c;

    public C4046q(@NonNull Executor executor, @NonNull AbstractC4028c<TResult> cVar) {
        this.f11770b = executor;
        this.f11771c = cVar;
    }

    /* renamed from: a */
    public final AbstractC4028c<TResult> m57059a() {
        AbstractC4028c<TResult> cVar;
        synchronized (this.f11769a) {
            cVar = this.f11771c;
        }
        return cVar;
    }

    @Override // com.coloros.ocs.base.p129b.AbstractC4042m
    /* renamed from: a */
    public final void mo57055a(@NonNull AbstractC4032g<TResult> gVar) {
        synchronized (this.f11769a) {
            if (this.f11771c != null) {
                this.f11770b.execute(new RunnableC4047r(this, gVar));
            }
        }
    }
}
