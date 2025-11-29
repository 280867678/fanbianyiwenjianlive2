package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.dt */
/* loaded from: classes.dex */
final class C3539dt {

    /* renamed from: a */
    private static final AbstractC3538ds<?> f22111a = new C3540du();

    /* renamed from: b */
    private static final AbstractC3538ds<?> f22112b = m20618c();

    /* renamed from: c */
    private static AbstractC3538ds<?> m20618c() {
        try {
            return (AbstractC3538ds) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static AbstractC3538ds<?> m20620a() {
        return f22111a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static AbstractC3538ds<?> m20619b() {
        AbstractC3538ds<?> dsVar = f22112b;
        if (dsVar != null) {
            return dsVar;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }
}
