package com.google.android.gms.internal.measurement;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.fw */
/* loaded from: classes.dex */
public final class C3602fw {

    /* renamed from: a */
    private static final C3602fw f22214a = new C3602fw();

    /* renamed from: c */
    private final ConcurrentMap<Class<?>, AbstractC3608gb<?>> f22216c = new ConcurrentHashMap();

    /* renamed from: b */
    private final AbstractC3611ge f22215b = new C3578ez();

    /* renamed from: a */
    public static C3602fw m20426a() {
        return f22214a;
    }

    /* renamed from: a */
    public final <T> AbstractC3608gb<T> m20425a(Class<T> cls) {
        C3558ef.m20541a(cls, "messageType");
        AbstractC3608gb<T> gbVar = (AbstractC3608gb<T>) this.f22216c.get(cls);
        if (gbVar != null) {
            return gbVar;
        }
        AbstractC3608gb<T> a = this.f22215b.mo20304a(cls);
        C3558ef.m20541a(cls, "messageType");
        C3558ef.m20541a(a, "schema");
        AbstractC3608gb<T> gbVar2 = (AbstractC3608gb<T>) this.f22216c.putIfAbsent(cls, a);
        return gbVar2 != null ? gbVar2 : a;
    }

    /* renamed from: a */
    public final <T> AbstractC3608gb<T> m20424a(T t) {
        return m20425a((Class) t.getClass());
    }

    private C3602fw() {
    }
}
