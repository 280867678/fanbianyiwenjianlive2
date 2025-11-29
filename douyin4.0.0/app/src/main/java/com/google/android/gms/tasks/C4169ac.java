package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* renamed from: com.google.android.gms.tasks.ac */
/* loaded from: classes.dex */
final class C4169ac<TResult, TContinuationResult> implements AbstractC4171ae<TResult>, AbstractC4182d, AbstractC4184f, AbstractC4185g<TContinuationResult> {

    /* renamed from: a */
    private final Executor f23640a;

    /* renamed from: b */
    private final AbstractC4188j<TResult, TContinuationResult> f23641b;

    /* renamed from: c */
    private final C4175ai<TContinuationResult> f23642c;

    public C4169ac(@NonNull Executor executor, @NonNull AbstractC4188j<TResult, TContinuationResult> jVar, @NonNull C4175ai<TContinuationResult> aiVar) {
        this.f23640a = executor;
        this.f23641b = jVar;
        this.f23642c = aiVar;
    }

    @Override // com.google.android.gms.tasks.AbstractC4171ae
    /* renamed from: a */
    public final void mo18113a(@NonNull AbstractC4189k<TResult> kVar) {
        this.f23640a.execute(new RunnableC4170ad(this, kVar));
    }

    @Override // com.google.android.gms.tasks.AbstractC4171ae
    /* renamed from: a */
    public final void mo18114a() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.tasks.AbstractC4185g
    /* renamed from: a */
    public final void mo18120a(TContinuationResult tcontinuationresult) {
        this.f23642c.m18191a((C4175ai<TContinuationResult>) tcontinuationresult);
    }

    @Override // com.google.android.gms.tasks.AbstractC4184f
    /* renamed from: a */
    public final void mo18121a(@NonNull Exception exc) {
        this.f23642c.m18192a(exc);
    }

    @Override // com.google.android.gms.tasks.AbstractC4182d
    /* renamed from: J_ */
    public final void mo18123J_() {
        this.f23642c.m18188f();
    }
}
