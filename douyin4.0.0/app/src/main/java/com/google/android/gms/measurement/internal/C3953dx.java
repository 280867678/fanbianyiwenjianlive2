package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.C3140g;
import com.google.android.gms.common.internal.AbstractC3215e;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.dx */
/* loaded from: classes.dex */
public final class C3953dx extends AbstractC3215e<AbstractC3944do> {
    public C3953dx(Context context, Looper looper, AbstractC3215e.AbstractC3216a aVar, AbstractC3215e.AbstractC3217b bVar) {
        super(context, looper, 93, aVar, bVar, null);
    }

    @Override // com.google.android.gms.common.internal.AbstractC3215e, com.google.android.gms.common.api.C2917a.AbstractC2929f
    /* renamed from: l */
    public final int mo18222l() {
        return C3140g.f21362e;
    }

    @Override // com.google.android.gms.common.internal.AbstractC3215e
    @NonNull
    /* renamed from: n */
    protected final String mo18221n() {
        return "com.google.android.gms.measurement.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC3215e
    @NonNull
    /* renamed from: p */
    protected final String mo18220p() {
        return "com.google.android.gms.measurement.internal.IMeasurementService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC3215e
    /* renamed from: a */
    public final /* synthetic */ AbstractC3944do mo18227a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
        if (queryLocalInterface instanceof AbstractC3944do) {
            return (AbstractC3944do) queryLocalInterface;
        }
        return new C3946dq(iBinder);
    }
}
