package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* renamed from: com.google.android.gms.tasks.s */
/* loaded from: classes.dex */
final class C4201s<TResult, TContinuationResult> implements AbstractC4171ae<TResult>, AbstractC4182d, AbstractC4184f, AbstractC4185g<TContinuationResult> {

    /* renamed from: a */
    private final Executor f23681a;

    /* renamed from: b */
    private final AbstractC4181c<TResult, AbstractC4189k<TContinuationResult>> f23682b;

    /* renamed from: c */
    private final C4175ai<TContinuationResult> f23683c;

    public C4201s(@NonNull Executor executor, @NonNull AbstractC4181c<TResult, AbstractC4189k<TContinuationResult>> cVar, @NonNull C4175ai<TContinuationResult> aiVar) {
        this.f23681a = executor;
        this.f23682b = cVar;
        this.f23683c = aiVar;
    }

    @Override // com.google.android.gms.tasks.AbstractC4171ae
    /* renamed from: a */
    public final void mo18113a(@NonNull AbstractC4189k<TResult> kVar) {
        this.f23681a.execute(new RunnableC4202t(this, kVar));
    }

    @Override // com.google.android.gms.tasks.AbstractC4185g
    /* renamed from: a */
    public final void mo18120a(TContinuationResult tcontinuationresult) {
        this.f23683c.m18191a((C4175ai<TContinuationResult>) tcontinuationresult);
    }

    @Override // com.google.android.gms.tasks.AbstractC4184f
    /* renamed from: a */
    public final void mo18121a(@NonNull Exception exc) {
        this.f23683c.m18192a(exc);
    }

    @Override // com.google.android.gms.tasks.AbstractC4182d
    /* renamed from: J_ */
    public final void mo18123J_() {
        this.f23683c.m18188f();
    }

    @Override // com.google.android.gms.tasks.AbstractC4171ae
    /* renamed from: a */
    public final void mo18114a() {
        throw new UnsupportedOperationException();
    }
}
