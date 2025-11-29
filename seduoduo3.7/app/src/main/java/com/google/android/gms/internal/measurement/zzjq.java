package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzjq {

    /* renamed from: a */
    public static final zzjo f20739a = m23410c();

    /* renamed from: b */
    public static final zzjo f20740b = new zzjn();

    /* renamed from: a */
    public static zzjo m23412a() {
        return f20739a;
    }

    /* renamed from: b */
    public static zzjo m23411b() {
        return f20740b;
    }

    /* renamed from: c */
    public static zzjo m23410c() {
        try {
            return (zzjo) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
