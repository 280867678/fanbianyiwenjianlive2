package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.fv */
/* loaded from: classes.dex */
final class C3238fv {

    /* renamed from: a */
    private static final AbstractC3236ft f20186a = m17842c();

    /* renamed from: b */
    private static final AbstractC3236ft f20187b = new C3235fs();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static AbstractC3236ft m17844a() {
        return f20186a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static AbstractC3236ft m17843b() {
        return f20187b;
    }

    /* renamed from: c */
    private static AbstractC3236ft m17842c() {
        try {
            return (AbstractC3236ft) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
