package io.reactivex;

import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.NotificationLite;

/* loaded from: classes2.dex */
public final class Notification<T> {

    /* renamed from: a */
    public static final Notification<Object> f35519a = new Notification<>(null);

    /* renamed from: b */
    public final Object f35520b;

    public Notification(Object obj) {
        this.f35520b = obj;
    }

    @NonNull
    /* renamed from: a */
    public static <T> Notification<T> m5721a(@NonNull T t) {
        ObjectHelper.m5573a((Object) t, "value is null");
        return new Notification<>(t);
    }

    @Nullable
    /* renamed from: b */
    public Throwable m5719b() {
        Object obj = this.f35520b;
        if (NotificationLite.m4652d(obj)) {
            return NotificationLite.m4662a(obj);
        }
        return null;
    }

    @Nullable
    /* renamed from: c */
    public T m5718c() {
        Object obj = this.f35520b;
        if (obj == null || NotificationLite.m4652d(obj)) {
            return null;
        }
        return (T) this.f35520b;
    }

    /* renamed from: d */
    public boolean m5717d() {
        return this.f35520b == null;
    }

    /* renamed from: e */
    public boolean m5716e() {
        return NotificationLite.m4652d(this.f35520b);
    }

    public boolean equals(Object obj) {
        if (obj instanceof Notification) {
            return ObjectHelper.m5574a(this.f35520b, ((Notification) obj).f35520b);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m5715f() {
        Object obj = this.f35520b;
        return obj != null && !NotificationLite.m4652d(obj);
    }

    public int hashCode() {
        Object obj = this.f35520b;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public String toString() {
        Object obj = this.f35520b;
        if (obj == null) {
            return "OnCompleteNotification";
        }
        if (NotificationLite.m4652d(obj)) {
            return "OnErrorNotification[" + NotificationLite.m4662a(obj) + "]";
        }
        return "OnNextNotification[" + this.f35520b + "]";
    }

    @NonNull
    /* renamed from: a */
    public static <T> Notification<T> m5720a(@NonNull Throwable th) {
        ObjectHelper.m5573a(th, "error is null");
        return new Notification<>(NotificationLite.m4659a(th));
    }

    @NonNull
    /* renamed from: a */
    public static <T> Notification<T> m5722a() {
        return (Notification<T>) f35519a;
    }
}
