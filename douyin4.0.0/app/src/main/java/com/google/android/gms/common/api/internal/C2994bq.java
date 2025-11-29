package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.AbstractC3099p;
import com.google.android.gms.common.api.C2917a;
import com.google.android.gms.common.api.C2917a.AbstractC2921d;
import com.google.android.gms.common.api.C2941h;
import com.google.android.gms.common.api.internal.C3032d;

/* renamed from: com.google.android.gms.common.api.internal.bq */
/* loaded from: classes.dex */
public final class C2994bq<O extends C2917a.AbstractC2921d> extends C2957ag {

    /* renamed from: d */
    private final C2941h<O> f21062d;

    public C2994bq(C2941h<O> hVar) {
        super("Method is not supported by connectionless client. APIs supporting connectionless client must not call this method.");
        this.f21062d = hVar;
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i
    /* renamed from: a */
    public final void mo22234a(C3019cn cnVar) {
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i
    /* renamed from: b */
    public final void mo22231b(C3019cn cnVar) {
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i
    /* renamed from: a */
    public final <A extends C2917a.AbstractC2919b, R extends AbstractC3099p, T extends C3032d.AbstractC3033a<R, A>> T mo22233a(@NonNull T t) {
        return (T) this.f21062d.m22400a((C2941h<O>) t);
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i
    /* renamed from: b */
    public final <A extends C2917a.AbstractC2919b, T extends C3032d.AbstractC3033a<? extends AbstractC3099p, A>> T mo22230b(@NonNull T t) {
        return (T) this.f21062d.m22393b((C2941h<O>) t);
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i
    /* renamed from: c */
    public final Looper mo22229c() {
        return this.f21062d.m22385g();
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i
    /* renamed from: b */
    public final Context mo22232b() {
        return this.f21062d.m22384h();
    }
}
