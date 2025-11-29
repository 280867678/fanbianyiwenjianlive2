package com.google.android.gms.common.api.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.AbstractC2726j;
import com.google.android.gms.common.api.AbstractC2727k;
import com.google.android.gms.common.api.AbstractC2736p;
import com.google.android.gms.common.api.AbstractC2737q;
import com.google.android.gms.common.api.AbstractC2739s;
import com.google.android.gms.common.api.AbstractC2740t;
import java.util.concurrent.TimeUnit;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.internal.n */
/* loaded from: classes.dex */
public final class C2710n<R extends AbstractC2736p> extends AbstractC2726j<R> {

    /* renamed from: a */
    private final BasePendingResult<R> f19230a;

    public C2710n(AbstractC2727k<R> kVar) {
        this.f19230a = (BasePendingResult) kVar;
    }

    @Override // com.google.android.gms.common.api.AbstractC2726j
    /* renamed from: b */
    public final boolean mo19343b() {
        return this.f19230a.m19765g();
    }

    @Override // com.google.android.gms.common.api.AbstractC2726j
    /* renamed from: c */
    public final R mo19342c() {
        if (mo19343b()) {
            return mo19340a(0L, TimeUnit.MILLISECONDS);
        }
        throw new IllegalStateException("Result is not available. Check that isDone() returns true before calling get().");
    }

    @Override // com.google.android.gms.common.api.AbstractC2727k
    /* renamed from: d */
    public final R mo19335d() {
        return this.f19230a.mo19335d();
    }

    @Override // com.google.android.gms.common.api.AbstractC2727k
    /* renamed from: a */
    public final R mo19340a(long j, TimeUnit timeUnit) {
        return this.f19230a.mo19340a(j, timeUnit);
    }

    @Override // com.google.android.gms.common.api.AbstractC2727k
    /* renamed from: a */
    public final void mo19341a() {
        this.f19230a.mo19341a();
    }

    @Override // com.google.android.gms.common.api.AbstractC2727k
    /* renamed from: e */
    public final boolean mo19334e() {
        return this.f19230a.mo19334e();
    }

    @Override // com.google.android.gms.common.api.AbstractC2727k
    /* renamed from: a */
    public final void mo19338a(AbstractC2737q<? super R> qVar) {
        this.f19230a.mo19338a(qVar);
    }

    @Override // com.google.android.gms.common.api.AbstractC2727k
    /* renamed from: a */
    public final void mo19337a(AbstractC2737q<? super R> qVar, long j, TimeUnit timeUnit) {
        this.f19230a.mo19337a(qVar, j, timeUnit);
    }

    @Override // com.google.android.gms.common.api.AbstractC2727k
    /* renamed from: a */
    public final void mo19339a(AbstractC2727k.AbstractC2728a aVar) {
        this.f19230a.mo19339a(aVar);
    }

    @Override // com.google.android.gms.common.api.AbstractC2727k
    @NonNull
    /* renamed from: a */
    public final <S extends AbstractC2736p> AbstractC2740t<S> mo19336a(@NonNull AbstractC2739s<? super R, ? extends S> sVar) {
        return this.f19230a.mo19336a(sVar);
    }

    @Override // com.google.android.gms.common.api.AbstractC2727k
    /* renamed from: f */
    public final Integer mo19333f() {
        return this.f19230a.mo19333f();
    }
}
