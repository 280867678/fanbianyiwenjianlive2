package com.google.android.gms.tasks;

import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public class l<TResult> {

    /* renamed from: a  reason: collision with root package name */
    private final i0<TResult> f6729a = new i0<>();

    public l() {
    }

    public void a(TResult tresult) {
        this.f6729a.a((i0<TResult>) tresult);
    }

    public boolean b(TResult tresult) {
        return this.f6729a.b((i0<TResult>) tresult);
    }

    public void a(@NonNull Exception exc) {
        this.f6729a.a(exc);
    }

    public boolean b(@NonNull Exception exc) {
        return this.f6729a.b(exc);
    }

    public l(@NonNull a aVar) {
        aVar.a(new g0(this));
    }

    @NonNull
    public k<TResult> a() {
        return this.f6729a;
    }
}
