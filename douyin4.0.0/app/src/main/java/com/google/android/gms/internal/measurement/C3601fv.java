package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.fv */
/* loaded from: classes.dex */
final class C3601fv {

    /* renamed from: a */
    private static final AbstractC3599ft f22212a = m20427c();

    /* renamed from: b */
    private static final AbstractC3599ft f22213b = new C3598fs();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static AbstractC3599ft m20429a() {
        return f22212a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static AbstractC3599ft m20428b() {
        return f22213b;
    }

    /* renamed from: c */
    private static AbstractC3599ft m20427c() {
        try {
            return (AbstractC3599ft) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
