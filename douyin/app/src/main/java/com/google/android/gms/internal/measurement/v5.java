package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
final class v5 {

    /* renamed from: a  reason: collision with root package name */
    private static final t5 f6345a = c();

    /* renamed from: b  reason: collision with root package name */
    private static final t5 f6346b = new s5();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static t5 a() {
        return f6345a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static t5 b() {
        return f6346b;
    }

    private static t5 c() {
        try {
            return (t5) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
