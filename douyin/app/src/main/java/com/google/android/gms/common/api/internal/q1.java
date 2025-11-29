package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.a.d;
import com.google.android.gms.common.api.h;
import com.google.android.gms.common.api.internal.d;
import com.google.android.gms.common.api.p;

/* loaded from: classes.dex */
public final class q1<O extends a.d> extends g0 {
    private final h<O> f;

    public q1(h<O> hVar) {
        super("Method is not supported by connectionless client. APIs supporting connectionless client must not call this method.");
        this.f = hVar;
    }

    @Override // com.google.android.gms.common.api.i
    public final <A extends a.b, R extends p, T extends d.a<R, A>> T a(@NonNull T t) {
        return (T) this.f.b((h<O>) t);
    }

    @Override // com.google.android.gms.common.api.i
    public final void a(n2 n2Var) {
    }

    @Override // com.google.android.gms.common.api.i
    public final <A extends a.b, T extends d.a<? extends p, A>> T b(@NonNull T t) {
        return (T) this.f.c((h<O>) t);
    }

    @Override // com.google.android.gms.common.api.i
    public final void b(n2 n2Var) {
    }

    @Override // com.google.android.gms.common.api.i
    public final Context e() {
        return this.f.f();
    }

    @Override // com.google.android.gms.common.api.i
    public final Looper f() {
        return this.f.h();
    }
}
