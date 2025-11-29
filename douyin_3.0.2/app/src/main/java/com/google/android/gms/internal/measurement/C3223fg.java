package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.fg */
/* loaded from: classes.dex */
final class C3223fg {

    /* renamed from: a */
    private static final AbstractC3222ff f20160a = m17914c();

    /* renamed from: b */
    private static final AbstractC3222ff f20161b = new C3224fh();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static AbstractC3222ff m17916a() {
        return f20160a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static AbstractC3222ff m17915b() {
        return f20161b;
    }

    /* renamed from: c */
    private static AbstractC3222ff m17914c() {
        try {
            return (AbstractC3222ff) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
