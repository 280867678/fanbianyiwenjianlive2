package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import c.c.a.a.g.e;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.a.d;
import com.google.android.gms.common.api.h;
import com.google.android.gms.common.api.internal.g;
import com.google.android.gms.common.internal.f;

/* loaded from: classes.dex */
public final class n3<O extends a.d> extends h<O> {
    private final a.f j;
    private final h3 k;
    private final f l;
    private final a.AbstractC0213a<? extends e, c.c.a.a.g.a> m;

    public n3(@NonNull Context context, a<O> aVar, Looper looper, @NonNull a.f fVar, @NonNull h3 h3Var, f fVar2, a.AbstractC0213a<? extends e, c.c.a.a.g.a> aVar2) {
        super(context, aVar, looper);
        this.j = fVar;
        this.k = h3Var;
        this.l = fVar2;
        this.m = aVar2;
        this.i.a(this);
    }

    @Override // com.google.android.gms.common.api.h
    public final a.f a(Looper looper, g.a<O> aVar) {
        this.k.a(aVar);
        return this.j;
    }

    public final a.f j() {
        return this.j;
    }

    @Override // com.google.android.gms.common.api.h
    public final f2 a(Context context, Handler handler) {
        return new f2(context, handler, this.l, this.m);
    }
}
