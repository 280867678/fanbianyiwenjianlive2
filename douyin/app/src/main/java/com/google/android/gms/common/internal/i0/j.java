package com.google.android.gms.common.internal.i0;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.internal.f;
import com.google.android.gms.common.internal.k;

/* loaded from: classes.dex */
public final class j extends k<m> {
    public j(Context context, Looper looper, f fVar, i.b bVar, i.c cVar) {
        super(context, looper, 39, fVar, bVar, cVar);
    }

    @Override // com.google.android.gms.common.internal.e
    protected final /* synthetic */ IInterface a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.ICommonService");
        if (queryLocalInterface instanceof m) {
            return (m) queryLocalInterface;
        }
        return new n(iBinder);
    }

    @Override // com.google.android.gms.common.internal.e
    protected final String y() {
        return "com.google.android.gms.common.internal.service.ICommonService";
    }

    @Override // com.google.android.gms.common.internal.e
    public final String z() {
        return "com.google.android.gms.common.service.START";
    }
}
