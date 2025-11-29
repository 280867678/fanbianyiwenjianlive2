package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.dt */
/* loaded from: classes.dex */
final class C3176dt {

    /* renamed from: a */
    private static final AbstractC3175ds<?> f20085a = new C3177du();

    /* renamed from: b */
    private static final AbstractC3175ds<?> f20086b = m18033c();

    /* renamed from: c */
    private static AbstractC3175ds<?> m18033c() {
        try {
            return (AbstractC3175ds) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static AbstractC3175ds<?> m18035a() {
        return f20085a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static AbstractC3175ds<?> m18034b() {
        AbstractC3175ds<?> dsVar = f20086b;
        if (dsVar != null) {
            return dsVar;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }
}
