package com.google.android.gms.common.api.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.AbstractC3089j;
import com.google.android.gms.common.api.AbstractC3090k;
import com.google.android.gms.common.api.AbstractC3099p;
import com.google.android.gms.common.api.AbstractC3100q;
import com.google.android.gms.common.api.AbstractC3102s;
import com.google.android.gms.common.api.AbstractC3103t;
import java.util.concurrent.TimeUnit;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.internal.n */
/* loaded from: classes.dex */
public final class C3073n<R extends AbstractC3099p> extends AbstractC3089j<R> {

    /* renamed from: a */
    private final BasePendingResult<R> f21256a;

    public C3073n(AbstractC3090k<R> kVar) {
        this.f21256a = (BasePendingResult) kVar;
    }

    @Override // com.google.android.gms.common.api.AbstractC3089j
    /* renamed from: b */
    public final boolean mo21928b() {
        return this.f21256a.m22350g();
    }

    @Override // com.google.android.gms.common.api.AbstractC3089j
    /* renamed from: c */
    public final R mo21927c() {
        if (mo21928b()) {
            return mo21925a(0L, TimeUnit.MILLISECONDS);
        }
        throw new IllegalStateException("Result is not available. Check that isDone() returns true before calling get().");
    }

    @Override // com.google.android.gms.common.api.AbstractC3090k
    /* renamed from: d */
    public final R mo21920d() {
        return this.f21256a.mo21920d();
    }

    @Override // com.google.android.gms.common.api.AbstractC3090k
    /* renamed from: a */
    public final R mo21925a(long j, TimeUnit timeUnit) {
        return this.f21256a.mo21925a(j, timeUnit);
    }

    @Override // com.google.android.gms.common.api.AbstractC3090k
    /* renamed from: a */
    public final void mo21926a() {
        this.f21256a.mo21926a();
    }

    @Override // com.google.android.gms.common.api.AbstractC3090k
    /* renamed from: e */
    public final boolean mo21919e() {
        return this.f21256a.mo21919e();
    }

    @Override // com.google.android.gms.common.api.AbstractC3090k
    /* renamed from: a */
    public final void mo21923a(AbstractC3100q<? super R> qVar) {
        this.f21256a.mo21923a(qVar);
    }

    @Override // com.google.android.gms.common.api.AbstractC3090k
    /* renamed from: a */
    public final void mo21922a(AbstractC3100q<? super R> qVar, long j, TimeUnit timeUnit) {
        this.f21256a.mo21922a(qVar, j, timeUnit);
    }

    @Override // com.google.android.gms.common.api.AbstractC3090k
    /* renamed from: a */
    public final void mo21924a(AbstractC3090k.AbstractC3091a aVar) {
        this.f21256a.mo21924a(aVar);
    }

    @Override // com.google.android.gms.common.api.AbstractC3090k
    @NonNull
    /* renamed from: a */
    public final <S extends AbstractC3099p> AbstractC3103t<S> mo21921a(@NonNull AbstractC3102s<? super R, ? extends S> sVar) {
        return this.f21256a.mo21921a(sVar);
    }

    @Override // com.google.android.gms.common.api.AbstractC3090k
    /* renamed from: f */
    public final Integer mo21918f() {
        return this.f21256a.mo21918f();
    }
}
