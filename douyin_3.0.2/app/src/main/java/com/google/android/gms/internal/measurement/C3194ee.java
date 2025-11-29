package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.AbstractC3187ed;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ee */
/* loaded from: classes.dex */
final class C3194ee implements AbstractC3225fi {

    /* renamed from: a */
    private static final C3194ee f20125a = new C3194ee();

    private C3194ee() {
    }

    /* renamed from: a */
    public static C3194ee m17962a() {
        return f20125a;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3225fi
    /* renamed from: a */
    public final boolean mo17905a(Class<?> cls) {
        return AbstractC3187ed.class.isAssignableFrom(cls);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3225fi
    /* renamed from: b */
    public final AbstractC3226fj mo17904b(Class<?> cls) {
        if (!AbstractC3187ed.class.isAssignableFrom(cls)) {
            String valueOf = String.valueOf(cls.getName());
            throw new IllegalArgumentException(valueOf.length() != 0 ? "Unsupported message type: ".concat(valueOf) : new String("Unsupported message type: "));
        }
        try {
            return (AbstractC3226fj) AbstractC3187ed.m17993a((Class<AbstractC3187ed>) cls.asSubclass(AbstractC3187ed.class)).mo16706a(AbstractC3187ed.C3192e.f20113c, (Object) null, (Object) null);
        } catch (Exception e) {
            String valueOf2 = String.valueOf(cls.getName());
            throw new RuntimeException(valueOf2.length() != 0 ? "Unable to get message info for ".concat(valueOf2) : new String("Unable to get message info for "), e);
        }
    }
}
