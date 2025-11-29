package com.google.android.gms.common.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.AbstractC2944i;
import com.google.android.gms.common.api.C2917a;

/* renamed from: com.google.android.gms.common.internal.ae */
/* loaded from: classes.dex */
public class C3163ae<T extends IInterface> extends AbstractC3235k<T> {

    /* renamed from: j */
    private final C2917a.AbstractC2931h<T> f21462j;

    public C3163ae(Context context, Looper looper, int i, AbstractC2944i.AbstractC2946b bVar, AbstractC2944i.AbstractC2947c cVar, C3228f fVar, C2917a.AbstractC2931h<T> hVar) {
        super(context, looper, i, fVar, bVar, cVar);
        this.f21462j = hVar;
    }

    @Override // com.google.android.gms.common.internal.AbstractC3215e
    /* renamed from: n */
    protected String mo18221n() {
        return this.f21462j.m22423a();
    }

    @Override // com.google.android.gms.common.internal.AbstractC3215e
    /* renamed from: p */
    protected String mo18220p() {
        return this.f21462j.m22420b();
    }

    @Override // com.google.android.gms.common.internal.AbstractC3215e
    /* renamed from: a */
    protected T mo18227a(IBinder iBinder) {
        return this.f21462j.m22421a(iBinder);
    }

    @Override // com.google.android.gms.common.internal.AbstractC3215e
    /* renamed from: a */
    protected void mo21570a(int i, T t) {
        this.f21462j.m22422a(i, t);
    }

    /* renamed from: C */
    public C2917a.AbstractC2931h<T> m21620C() {
        return this.f21462j;
    }

    @Override // com.google.android.gms.common.internal.AbstractC3235k, com.google.android.gms.common.internal.AbstractC3215e, com.google.android.gms.common.api.C2917a.AbstractC2929f
    /* renamed from: l */
    public int mo18222l() {
        return super.mo18222l();
    }
}
