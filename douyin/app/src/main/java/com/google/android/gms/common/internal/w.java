package com.google.android.gms.common.internal;

import android.content.Context;
import android.os.IInterface;
import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.i;

@Deprecated
/* loaded from: classes.dex */
public abstract class w<T extends IInterface> extends k<T> {
    private final l L;

    public w(Context context, int i, f fVar, i.b bVar, i.c cVar) {
        super(context, context.getMainLooper(), i, fVar);
        this.L = new l(context.getMainLooper(), this);
        this.L.b(bVar);
        this.L.b(cVar);
    }

    @Override // com.google.android.gms.common.internal.e
    public void a(@NonNull T t) {
        super.a((w<T>) t);
        this.L.a(m());
    }

    public void b(i.b bVar) {
        this.L.b(bVar);
    }

    public void c(i.b bVar) {
        this.L.c(bVar);
    }

    @Override // com.google.android.gms.common.internal.e, com.google.android.gms.common.api.a.f
    public void disconnect() {
        this.L.b();
        super.disconnect();
    }

    @Override // com.google.android.gms.common.internal.k, com.google.android.gms.common.internal.e, com.google.android.gms.common.api.a.f
    public int h() {
        return super.h();
    }

    @Override // com.google.android.gms.common.internal.e
    public void n() {
        this.L.c();
        super.n();
    }

    public void b(i.c cVar) {
        this.L.b(cVar);
    }

    public void c(i.c cVar) {
        this.L.c(cVar);
    }

    @Override // com.google.android.gms.common.internal.e
    public void a(int i) {
        super.a(i);
        this.L.a(i);
    }

    @Override // com.google.android.gms.common.internal.e
    public void a(ConnectionResult connectionResult) {
        super.a(connectionResult);
        this.L.a(connectionResult);
    }

    public boolean a(i.b bVar) {
        return this.L.a(bVar);
    }

    public boolean a(i.c cVar) {
        return this.L.a(cVar);
    }
}
