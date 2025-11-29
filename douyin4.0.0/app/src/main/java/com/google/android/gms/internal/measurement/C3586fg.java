package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.fg */
/* loaded from: classes.dex */
final class C3586fg {

    /* renamed from: a */
    private static final AbstractC3585ff f22186a = m20499c();

    /* renamed from: b */
    private static final AbstractC3585ff f22187b = new C3587fh();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static AbstractC3585ff m20501a() {
        return f22186a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static AbstractC3585ff m20500b() {
        return f22187b;
    }

    /* renamed from: c */
    private static AbstractC3585ff m20499c() {
        try {
            return (AbstractC3585ff) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
