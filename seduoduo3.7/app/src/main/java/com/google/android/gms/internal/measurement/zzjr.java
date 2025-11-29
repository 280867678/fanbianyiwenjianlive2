package com.google.android.gms.internal.measurement;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzjr {

    /* renamed from: a */
    public static final zzjr f20741a = new zzjr();

    /* renamed from: c */
    public final ConcurrentMap<Class<?>, zzjv<?>> f20743c = new ConcurrentHashMap();

    /* renamed from: b */
    public final zzjy f20742b = new zzit();

    /* renamed from: a */
    public static zzjr m23409a() {
        return f20741a;
    }

    /* renamed from: a */
    public final <T> zzjv<T> m23408a(Class<T> cls) {
        zzhx.m23541a(cls, "messageType");
        zzjv<T> zzjvVar = (zzjv<T>) this.f20743c.get(cls);
        if (zzjvVar != null) {
            return zzjvVar;
        }
        zzjv<T> a = this.f20742b.mo23292a(cls);
        zzhx.m23541a(cls, "messageType");
        zzhx.m23541a(a, "schema");
        zzjv<T> zzjvVar2 = (zzjv<T>) this.f20743c.putIfAbsent(cls, a);
        return zzjvVar2 != null ? zzjvVar2 : a;
    }

    /* renamed from: a */
    public final <T> zzjv<T> m23407a(T t) {
        return m23408a((Class) t.getClass());
    }
}
