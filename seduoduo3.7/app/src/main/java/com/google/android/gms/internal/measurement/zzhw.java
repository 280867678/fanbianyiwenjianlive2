package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzhv;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzhw implements zzjd {

    /* renamed from: a */
    public static final zzhw f20663a = new zzhw();

    /* renamed from: a */
    public static zzhw m23547a() {
        return f20663a;
    }

    @Override // com.google.android.gms.internal.measurement.zzjd
    /* renamed from: b */
    public final zzje mo23472b(Class<?> cls) {
        if (!zzhv.class.isAssignableFrom(cls)) {
            String valueOf = String.valueOf(cls.getName());
            throw new IllegalArgumentException(valueOf.length() != 0 ? "Unsupported message type: ".concat(valueOf) : new String("Unsupported message type: "));
        }
        try {
            return (zzje) zzhv.m23577a((Class<zzhv>) cls.asSubclass(zzhv.class)).mo23582a(zzhv.zze.f20651c, (Object) null, (Object) null);
        } catch (Exception e) {
            String valueOf2 = String.valueOf(cls.getName());
            throw new RuntimeException(valueOf2.length() != 0 ? "Unable to get message info for ".concat(valueOf2) : new String("Unable to get message info for "), e);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzjd
    /* renamed from: a */
    public final boolean mo23473a(Class<?> cls) {
        return zzhv.class.isAssignableFrom(cls);
    }
}
