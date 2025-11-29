package com.coloros.ocs.base.p129b;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.coloros.ocs.base.b.o */
/* loaded from: classes2.dex */
public final class C4044o<TResult> implements AbstractC4042m<TResult> {

    /* renamed from: a */
    private Executor f11765a;

    /* renamed from: b */
    private final Object f11766b = new Object();
    @GuardedBy("mLock")

    /* renamed from: c */
    private volatile AbstractC4027b f11767c;

    public C4044o(@NonNull Executor executor, @NonNull AbstractC4027b bVar) {
        this.f11765a = executor;
        this.f11767c = bVar;
    }

    /* renamed from: a */
    public final AbstractC4027b m57060a() {
        AbstractC4027b bVar;
        synchronized (this.f11766b) {
            bVar = this.f11767c;
        }
        return bVar;
    }

    @Override // com.coloros.ocs.base.p129b.AbstractC4042m
    /* renamed from: a */
    public final void mo57055a(@NonNull AbstractC4032g gVar) {
        if (gVar.mo57084c()) {
            synchronized (this.f11766b) {
                if (this.f11767c != null) {
                    this.f11765a.execute(new RunnableC4045p(this));
                }
            }
        }
    }
}
