package com.google.android.gms.common.api.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.j;
import com.google.android.gms.common.api.k;
import com.google.android.gms.common.api.p;
import com.google.android.gms.common.api.q;
import com.google.android.gms.common.api.s;
import com.google.android.gms.common.api.t;
import java.util.concurrent.TimeUnit;

@KeepForSdk
/* loaded from: classes.dex */
public final class n<R extends p> extends j<R> {

    /* renamed from: a  reason: collision with root package name */
    private final BasePendingResult<R> f5854a;

    public n(k<R> kVar) {
        this.f5854a = (BasePendingResult) kVar;
    }

    @Override // com.google.android.gms.common.api.k
    public final R a() {
        return this.f5854a.a();
    }

    @Override // com.google.android.gms.common.api.k
    public final void b() {
        this.f5854a.b();
    }

    @Override // com.google.android.gms.common.api.k
    public final boolean c() {
        return this.f5854a.c();
    }

    @Override // com.google.android.gms.common.api.k
    public final Integer d() {
        return this.f5854a.d();
    }

    @Override // com.google.android.gms.common.api.j
    public final R e() {
        if (f()) {
            return a(0L, TimeUnit.MILLISECONDS);
        }
        throw new IllegalStateException("Result is not available. Check that isDone() returns true before calling get().");
    }

    @Override // com.google.android.gms.common.api.j
    public final boolean f() {
        return this.f5854a.e();
    }

    @Override // com.google.android.gms.common.api.k
    public final R a(long j, TimeUnit timeUnit) {
        return this.f5854a.a(j, timeUnit);
    }

    @Override // com.google.android.gms.common.api.k
    public final void a(q<? super R> qVar) {
        this.f5854a.a(qVar);
    }

    @Override // com.google.android.gms.common.api.k
    public final void a(q<? super R> qVar, long j, TimeUnit timeUnit) {
        this.f5854a.a(qVar, j, timeUnit);
    }

    @Override // com.google.android.gms.common.api.k
    public final void a(k.a aVar) {
        this.f5854a.a(aVar);
    }

    @Override // com.google.android.gms.common.api.k
    @NonNull
    public final <S extends p> t<S> a(@NonNull s<? super R, ? extends S> sVar) {
        return this.f5854a.a(sVar);
    }
}
