package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzhl {

    /* renamed from: a */
    public static final zzhk<?> f20565a = new zzhm();

    /* renamed from: b */
    public static final zzhk<?> f20566b = m23619c();

    /* renamed from: a */
    public static zzhk<?> m23621a() {
        return f20565a;
    }

    /* renamed from: b */
    public static zzhk<?> m23620b() {
        zzhk<?> zzhkVar = f20566b;
        if (zzhkVar != null) {
            return zzhkVar;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    /* renamed from: c */
    public static zzhk<?> m23619c() {
        try {
            return (zzhk) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
