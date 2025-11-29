package com.google.android.gms.common.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.AbstractC2581i;
import com.google.android.gms.common.api.C2554a;

/* renamed from: com.google.android.gms.common.internal.ae */
/* loaded from: classes.dex */
public class C2800ae<T extends IInterface> extends AbstractC2872k<T> {

    /* renamed from: j */
    private final C2554a.AbstractC2568h<T> f19436j;

    public C2800ae(Context context, Looper looper, int i, AbstractC2581i.AbstractC2583b bVar, AbstractC2581i.AbstractC2584c cVar, C2865f fVar, C2554a.AbstractC2568h<T> hVar) {
        super(context, looper, i, fVar, bVar, cVar);
        this.f19436j = hVar;
    }

    @Override // com.google.android.gms.common.internal.AbstractC2852e
    /* renamed from: n */
    protected String mo15636n() {
        return this.f19436j.m19838a();
    }

    @Override // com.google.android.gms.common.internal.AbstractC2852e
    /* renamed from: p */
    protected String mo15635p() {
        return this.f19436j.m19835b();
    }

    @Override // com.google.android.gms.common.internal.AbstractC2852e
    /* renamed from: a */
    protected T mo15642a(IBinder iBinder) {
        return this.f19436j.m19836a(iBinder);
    }

    @Override // com.google.android.gms.common.internal.AbstractC2852e
    /* renamed from: a */
    protected void mo18985a(int i, T t) {
        this.f19436j.m19837a(i, t);
    }

    /* renamed from: C */
    public C2554a.AbstractC2568h<T> m19035C() {
        return this.f19436j;
    }

    @Override // com.google.android.gms.common.internal.AbstractC2872k, com.google.android.gms.common.internal.AbstractC2852e, com.google.android.gms.common.api.C2554a.AbstractC2566f
    /* renamed from: l */
    public int mo15637l() {
        return super.mo15637l();
    }
}
