package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.AbstractC2736p;
import com.google.android.gms.common.api.C2554a;
import com.google.android.gms.common.api.C2554a.AbstractC2558d;
import com.google.android.gms.common.api.C2578h;
import com.google.android.gms.common.api.internal.C2669d;

/* renamed from: com.google.android.gms.common.api.internal.bq */
/* loaded from: classes.dex */
public final class C2631bq<O extends C2554a.AbstractC2558d> extends C2594ag {

    /* renamed from: d */
    private final C2578h<O> f19036d;

    public C2631bq(C2578h<O> hVar) {
        super("Method is not supported by connectionless client. APIs supporting connectionless client must not call this method.");
        this.f19036d = hVar;
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i
    /* renamed from: a */
    public final void mo19649a(C2656cn cnVar) {
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i
    /* renamed from: b */
    public final void mo19646b(C2656cn cnVar) {
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i
    /* renamed from: a */
    public final <A extends C2554a.AbstractC2556b, R extends AbstractC2736p, T extends C2669d.AbstractC2670a<R, A>> T mo19648a(@NonNull T t) {
        return (T) this.f19036d.m19815a((C2578h<O>) t);
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i
    /* renamed from: b */
    public final <A extends C2554a.AbstractC2556b, T extends C2669d.AbstractC2670a<? extends AbstractC2736p, A>> T mo19645b(@NonNull T t) {
        return (T) this.f19036d.m19808b((C2578h<O>) t);
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i
    /* renamed from: c */
    public final Looper mo19644c() {
        return this.f19036d.m19800g();
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i
    /* renamed from: b */
    public final Context mo19647b() {
        return this.f19036d.m19799h();
    }
}
