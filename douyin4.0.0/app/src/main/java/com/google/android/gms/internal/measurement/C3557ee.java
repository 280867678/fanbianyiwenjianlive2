package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.AbstractC3550ed;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ee */
/* loaded from: classes.dex */
final class C3557ee implements AbstractC3588fi {

    /* renamed from: a */
    private static final C3557ee f22151a = new C3557ee();

    private C3557ee() {
    }

    /* renamed from: a */
    public static C3557ee m20547a() {
        return f22151a;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3588fi
    /* renamed from: a */
    public final boolean mo20490a(Class<?> cls) {
        return AbstractC3550ed.class.isAssignableFrom(cls);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3588fi
    /* renamed from: b */
    public final AbstractC3589fj mo20489b(Class<?> cls) {
        if (!AbstractC3550ed.class.isAssignableFrom(cls)) {
            String valueOf = String.valueOf(cls.getName());
            throw new IllegalArgumentException(valueOf.length() != 0 ? "Unsupported message type: ".concat(valueOf) : new String("Unsupported message type: "));
        }
        try {
            return (AbstractC3589fj) AbstractC3550ed.m20578a((Class<AbstractC3550ed>) cls.asSubclass(AbstractC3550ed.class)).mo19291a(AbstractC3550ed.C3555e.f22139c, (Object) null, (Object) null);
        } catch (Exception e) {
            String valueOf2 = String.valueOf(cls.getName());
            throw new RuntimeException(valueOf2.length() != 0 ? "Unable to get message info for ".concat(valueOf2) : new String("Unable to get message info for "), e);
        }
    }
}
