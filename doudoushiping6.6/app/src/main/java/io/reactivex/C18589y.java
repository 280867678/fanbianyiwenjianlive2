package io.reactivex;

import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.util.NotificationLite;

/* renamed from: io.reactivex.y */
/* loaded from: classes.dex */
public final class C18589y<T> {

    /* renamed from: b */
    static final C18589y<Object> f59210b = new C18589y<>(null);

    /* renamed from: a */
    final Object f59211a;

    private C18589y(Object obj) {
        this.f59211a = obj;
    }

    /* renamed from: a */
    public boolean m15537a() {
        return this.f59211a == null;
    }

    /* renamed from: b */
    public boolean m15534b() {
        return NotificationLite.isError(this.f59211a);
    }

    /* renamed from: c */
    public boolean m15533c() {
        Object obj = this.f59211a;
        return obj != null && !NotificationLite.isError(obj);
    }

    @AbstractC17759f
    /* renamed from: d */
    public T m15532d() {
        Object obj = this.f59211a;
        if (obj == null || NotificationLite.isError(obj)) {
            return null;
        }
        return (T) this.f59211a;
    }

    @AbstractC17759f
    /* renamed from: e */
    public Throwable m15531e() {
        Object obj = this.f59211a;
        if (NotificationLite.isError(obj)) {
            return NotificationLite.getError(obj);
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C18589y) {
            return C17871a.m16932a(this.f59211a, ((C18589y) obj).f59211a);
        }
        return false;
    }

    public int hashCode() {
        Object obj = this.f59211a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public String toString() {
        Object obj = this.f59211a;
        if (obj == null) {
            return "OnCompleteNotification";
        }
        if (NotificationLite.isError(obj)) {
            return "OnErrorNotification[" + NotificationLite.getError(obj) + "]";
        }
        return "OnNextNotification[" + this.f59211a + "]";
    }

    @AbstractC17758e
    /* renamed from: a */
    public static <T> C18589y<T> m15536a(@AbstractC17758e T t) {
        C17871a.m16931a((Object) t, "value is null");
        return new C18589y<>(t);
    }

    @AbstractC17758e
    /* renamed from: a */
    public static <T> C18589y<T> m15535a(@AbstractC17758e Throwable th) {
        C17871a.m16931a(th, "error is null");
        return new C18589y<>(NotificationLite.error(th));
    }

    @AbstractC17758e
    /* renamed from: f */
    public static <T> C18589y<T> m15530f() {
        return (C18589y<T>) f59210b;
    }
}
