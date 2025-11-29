package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.C2777g;
import com.google.android.gms.common.internal.AbstractC2852e;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.dx */
/* loaded from: classes.dex */
public final class C3590dx extends AbstractC2852e<AbstractC3581do> {
    public C3590dx(Context context, Looper looper, AbstractC2852e.AbstractC2853a aVar, AbstractC2852e.AbstractC2854b bVar) {
        super(context, looper, 93, aVar, bVar, null);
    }

    @Override // com.google.android.gms.common.internal.AbstractC2852e, com.google.android.gms.common.api.C2554a.AbstractC2566f
    /* renamed from: l */
    public final int mo15637l() {
        return C2777g.f19336e;
    }

    @Override // com.google.android.gms.common.internal.AbstractC2852e
    @NonNull
    /* renamed from: n */
    protected final String mo15636n() {
        return "com.google.android.gms.measurement.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC2852e
    @NonNull
    /* renamed from: p */
    protected final String mo15635p() {
        return "com.google.android.gms.measurement.internal.IMeasurementService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC2852e
    /* renamed from: a */
    public final /* synthetic */ AbstractC3581do mo15642a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
        if (queryLocalInterface instanceof AbstractC3581do) {
            return (AbstractC3581do) queryLocalInterface;
        }
        return new C3583dq(iBinder);
    }
}
