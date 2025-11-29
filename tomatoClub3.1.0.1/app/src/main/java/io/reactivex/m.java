package io.reactivex;

import io.reactivex.internal.functions.a;
import io.reactivex.internal.util.NotificationLite;

/* compiled from: Notification.java */
/* loaded from: classes2.dex */
public final class m<T> {
    static final m<Object> b = new m<>(null);
    final Object a;

    private m(Object obj) {
        this.a = obj;
    }

    public static <T> m<T> f() {
        return (m<T>) b;
    }

    public Throwable a() {
        Object obj = this.a;
        if (NotificationLite.isError(obj)) {
            return NotificationLite.getError(obj);
        }
        return null;
    }

    public T b() {
        Object obj = this.a;
        if (obj == null || NotificationLite.isError(obj)) {
            return null;
        }
        return (T) this.a;
    }

    public boolean c() {
        return this.a == null;
    }

    public boolean d() {
        return NotificationLite.isError(this.a);
    }

    public boolean e() {
        Object obj = this.a;
        return obj != null && !NotificationLite.isError(obj);
    }

    public boolean equals(Object obj) {
        if (obj instanceof m) {
            return a.a(this.a, ((m) obj).a);
        }
        return false;
    }

    public int hashCode() {
        Object obj = this.a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public String toString() {
        Object obj = this.a;
        if (obj == null) {
            return "OnCompleteNotification";
        }
        if (NotificationLite.isError(obj)) {
            return "OnErrorNotification[" + NotificationLite.getError(obj) + "]";
        }
        return "OnNextNotification[" + this.a + "]";
    }

    public static <T> m<T> a(T t) {
        a.a((Object) t, "value is null");
        return new m<>(t);
    }

    public static <T> m<T> a(Throwable th) {
        a.a(th, "error is null");
        return new m<>(NotificationLite.error(th));
    }
}
