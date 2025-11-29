package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
final class g5 {

    /* renamed from: a  reason: collision with root package name */
    private static final f5 f6214a = c();

    /* renamed from: b  reason: collision with root package name */
    private static final f5 f6215b = new h5();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static f5 a() {
        return f6214a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static f5 b() {
        return f6215b;
    }

    private static f5 c() {
        try {
            return (f5) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
