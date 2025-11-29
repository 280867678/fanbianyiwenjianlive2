package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzjb {

    /* renamed from: a */
    public static final zziz f20713a = m23482c();

    /* renamed from: b */
    public static final zziz f20714b = new zzjc();

    /* renamed from: a */
    public static zziz m23484a() {
        return f20713a;
    }

    /* renamed from: b */
    public static zziz m23483b() {
        return f20714b;
    }

    /* renamed from: c */
    public static zziz m23482c() {
        try {
            return (zziz) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
