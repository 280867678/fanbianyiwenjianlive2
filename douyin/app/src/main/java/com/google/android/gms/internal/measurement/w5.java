package com.google.android.gms.internal.measurement;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
public final class w5 {

    /* renamed from: c  reason: collision with root package name */
    private static final w5 f6360c = new w5();

    /* renamed from: b  reason: collision with root package name */
    private final ConcurrentMap<Class<?>, b6<?>> f6362b = new ConcurrentHashMap();

    /* renamed from: a  reason: collision with root package name */
    private final e6 f6361a = new z4();

    private w5() {
    }

    public static w5 a() {
        return f6360c;
    }

    public final <T> b6<T> a(Class<T> cls) {
        f4.a(cls, "messageType");
        b6<T> b6Var = (b6<T>) this.f6362b.get(cls);
        if (b6Var != null) {
            return b6Var;
        }
        b6<T> a2 = this.f6361a.a(cls);
        f4.a(cls, "messageType");
        f4.a(a2, "schema");
        b6<T> b6Var2 = (b6<T>) this.f6362b.putIfAbsent(cls, a2);
        return b6Var2 != null ? b6Var2 : a2;
    }

    public final <T> b6<T> a(T t) {
        return a((Class) t.getClass());
    }
}
