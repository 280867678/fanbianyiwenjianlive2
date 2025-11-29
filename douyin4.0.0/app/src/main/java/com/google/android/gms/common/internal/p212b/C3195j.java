package com.google.android.gms.common.internal.p212b;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.AbstractC2944i;
import com.google.android.gms.common.internal.AbstractC3235k;
import com.google.android.gms.common.internal.C3228f;

/* renamed from: com.google.android.gms.common.internal.b.j */
/* loaded from: classes.dex */
public final class C3195j extends AbstractC3235k<AbstractC3198m> {
    public C3195j(Context context, Looper looper, C3228f fVar, AbstractC2944i.AbstractC2946b bVar, AbstractC2944i.AbstractC2947c cVar) {
        super(context, looper, 39, fVar, bVar, cVar);
    }

    @Override // com.google.android.gms.common.internal.AbstractC3215e
    /* renamed from: n */
    public final String mo18221n() {
        return "com.google.android.gms.common.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC3215e
    /* renamed from: p */
    protected final String mo18220p() {
        return "com.google.android.gms.common.internal.service.ICommonService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC3215e
    /* renamed from: a */
    protected final /* synthetic */ IInterface mo18227a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.ICommonService");
        if (queryLocalInterface instanceof AbstractC3198m) {
            return (AbstractC3198m) queryLocalInterface;
        }
        return new C3199n(iBinder);
    }
}
