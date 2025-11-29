package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public enum zzii {
    VOID(Void.class, Void.class, null),
    INT(Integer.TYPE, Integer.class, 0),
    LONG(Long.TYPE, Long.class, 0L),
    FLOAT(Float.TYPE, Float.class, Float.valueOf(0.0f)),
    DOUBLE(Double.TYPE, Double.class, Double.valueOf(0.0d)),
    BOOLEAN(Boolean.TYPE, Boolean.class, false),
    STRING(String.class, String.class, ""),
    BYTE_STRING(zzgm.class, zzgm.class, zzgm.f20515a),
    ENUM(Integer.TYPE, Integer.class, null),
    MESSAGE(Object.class, Object.class, null);
    

    /* renamed from: l */
    public final Class<?> f20686l;

    /* renamed from: m */
    public final Class<?> f20687m;

    /* renamed from: n */
    public final Object f20688n;

    zzii(Class cls, Class cls2, Object obj) {
        this.f20686l = cls;
        this.f20687m = cls2;
        this.f20688n = obj;
    }

    /* renamed from: b */
    public final Class<?> m23516b() {
        return this.f20687m;
    }
}
