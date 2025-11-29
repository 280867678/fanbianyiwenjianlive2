package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* renamed from: com.google.android.gms.tasks.q */
/* loaded from: classes.dex */
final class C3836q<TResult, TContinuationResult> implements AbstractC3808ae<TResult> {

    /* renamed from: a */
    private final Executor f21650a;

    /* renamed from: b */
    private final AbstractC3818c<TResult, TContinuationResult> f21651b;

    /* renamed from: c */
    private final C3812ai<TContinuationResult> f21652c;

    public C3836q(@NonNull Executor executor, @NonNull AbstractC3818c<TResult, TContinuationResult> cVar, @NonNull C3812ai<TContinuationResult> aiVar) {
        this.f21650a = executor;
        this.f21651b = cVar;
        this.f21652c = aiVar;
    }

    @Override // com.google.android.gms.tasks.AbstractC3808ae
    /* renamed from: a */
    public final void mo15528a(@NonNull AbstractC3826k<TResult> kVar) {
        this.f21650a.execute(new RunnableC3837r(this, kVar));
    }

    @Override // com.google.android.gms.tasks.AbstractC3808ae
    /* renamed from: a */
    public final void mo15529a() {
        throw new UnsupportedOperationException();
    }
}
