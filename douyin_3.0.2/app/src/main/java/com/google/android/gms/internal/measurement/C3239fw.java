package com.google.android.gms.internal.measurement;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.fw */
/* loaded from: classes.dex */
public final class C3239fw {

    /* renamed from: a */
    private static final C3239fw f20188a = new C3239fw();

    /* renamed from: c */
    private final ConcurrentMap<Class<?>, AbstractC3245gb<?>> f20190c = new ConcurrentHashMap();

    /* renamed from: b */
    private final AbstractC3248ge f20189b = new C3215ez();

    /* renamed from: a */
    public static C3239fw m17841a() {
        return f20188a;
    }

    /* renamed from: a */
    public final <T> AbstractC3245gb<T> m17840a(Class<T> cls) {
        C3195ef.m17956a(cls, "messageType");
        AbstractC3245gb<T> gbVar = (AbstractC3245gb<T>) this.f20190c.get(cls);
        if (gbVar != null) {
            return gbVar;
        }
        AbstractC3245gb<T> a = this.f20189b.mo17719a(cls);
        C3195ef.m17956a(cls, "messageType");
        C3195ef.m17956a(a, "schema");
        AbstractC3245gb<T> gbVar2 = (AbstractC3245gb<T>) this.f20190c.putIfAbsent(cls, a);
        return gbVar2 != null ? gbVar2 : a;
    }

    /* renamed from: a */
    public final <T> AbstractC3245gb<T> m17839a(T t) {
        return m17840a((Class) t.getClass());
    }

    private C3239fw() {
    }
}
