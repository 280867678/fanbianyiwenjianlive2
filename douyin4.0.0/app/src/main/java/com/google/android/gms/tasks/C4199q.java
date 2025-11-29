package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* renamed from: com.google.android.gms.tasks.q */
/* loaded from: classes.dex */
final class C4199q<TResult, TContinuationResult> implements AbstractC4171ae<TResult> {

    /* renamed from: a */
    private final Executor f23676a;

    /* renamed from: b */
    private final AbstractC4181c<TResult, TContinuationResult> f23677b;

    /* renamed from: c */
    private final C4175ai<TContinuationResult> f23678c;

    public C4199q(@NonNull Executor executor, @NonNull AbstractC4181c<TResult, TContinuationResult> cVar, @NonNull C4175ai<TContinuationResult> aiVar) {
        this.f23676a = executor;
        this.f23677b = cVar;
        this.f23678c = aiVar;
    }

    @Override // com.google.android.gms.tasks.AbstractC4171ae
    /* renamed from: a */
    public final void mo18113a(@NonNull AbstractC4189k<TResult> kVar) {
        this.f23676a.execute(new RunnableC4200r(this, kVar));
    }

    @Override // com.google.android.gms.tasks.AbstractC4171ae
    /* renamed from: a */
    public final void mo18114a() {
        throw new UnsupportedOperationException();
    }
}
