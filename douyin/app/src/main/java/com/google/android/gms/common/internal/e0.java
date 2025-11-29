package com.google.android.gms.common.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.i;

/* loaded from: classes.dex */
public class e0<T extends IInterface> extends k<T> {
    private final a.h<T> L;

    public e0(Context context, Looper looper, int i, i.b bVar, i.c cVar, f fVar, a.h<T> hVar) {
        super(context, looper, i, fVar, bVar, cVar);
        this.L = hVar;
    }

    public a.h<T> C() {
        return this.L;
    }

    @Override // com.google.android.gms.common.internal.e
    protected T a(IBinder iBinder) {
        return this.L.a(iBinder);
    }

    @Override // com.google.android.gms.common.internal.k, com.google.android.gms.common.internal.e, com.google.android.gms.common.api.a.f
    public int h() {
        return super.h();
    }

    @Override // com.google.android.gms.common.internal.e
    protected String y() {
        return this.L.m();
    }

    @Override // com.google.android.gms.common.internal.e
    protected String z() {
        return this.L.n();
    }

    @Override // com.google.android.gms.common.internal.e
    protected void a(int i, T t) {
        this.L.a(i, t);
    }
}
