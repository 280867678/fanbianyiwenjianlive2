package com.google.android.gms.common.internal.p192b;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.AbstractC2581i;
import com.google.android.gms.common.internal.AbstractC2872k;
import com.google.android.gms.common.internal.C2865f;

/* renamed from: com.google.android.gms.common.internal.b.j */
/* loaded from: classes.dex */
public final class C2832j extends AbstractC2872k<AbstractC2835m> {
    public C2832j(Context context, Looper looper, C2865f fVar, AbstractC2581i.AbstractC2583b bVar, AbstractC2581i.AbstractC2584c cVar) {
        super(context, looper, 39, fVar, bVar, cVar);
    }

    @Override // com.google.android.gms.common.internal.AbstractC2852e
    /* renamed from: n */
    public final String mo15636n() {
        return "com.google.android.gms.common.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC2852e
    /* renamed from: p */
    protected final String mo15635p() {
        return "com.google.android.gms.common.internal.service.ICommonService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC2852e
    /* renamed from: a */
    protected final /* synthetic */ IInterface mo15642a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.ICommonService");
        if (queryLocalInterface instanceof AbstractC2835m) {
            return (AbstractC2835m) queryLocalInterface;
        }
        return new C2836n(iBinder);
    }
}
