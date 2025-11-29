package com.google.android.gms.tasks;

import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public class TaskCompletionSource<TResult> {

    /* renamed from: a */
    public final zzu<TResult> f22048a = new zzu<>();

    /* renamed from: a */
    public void m21886a(TResult tresult) {
        this.f22048a.m21849a((zzu<TResult>) tresult);
    }

    /* renamed from: b */
    public boolean m21884b(TResult tresult) {
        return this.f22048a.m21841b((zzu<TResult>) tresult);
    }

    /* renamed from: a */
    public void m21887a(@NonNull Exception exc) {
        this.f22048a.m21850a(exc);
    }

    /* renamed from: b */
    public boolean m21885b(@NonNull Exception exc) {
        return this.f22048a.m21842b(exc);
    }

    @NonNull
    /* renamed from: a */
    public Task<TResult> m21889a() {
        return this.f22048a;
    }
}
