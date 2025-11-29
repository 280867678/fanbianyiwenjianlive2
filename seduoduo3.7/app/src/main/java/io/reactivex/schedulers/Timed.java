package io.reactivex.schedulers;

import io.reactivex.annotations.NonNull;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class Timed<T> {

    /* renamed from: a */
    public final T f40025a;

    /* renamed from: b */
    public final long f40026b;

    /* renamed from: c */
    public final TimeUnit f40027c;

    public Timed(@NonNull T t, long j, @NonNull TimeUnit timeUnit) {
        this.f40025a = t;
        this.f40026b = j;
        ObjectHelper.m5573a(timeUnit, "unit is null");
        this.f40027c = timeUnit;
    }

    /* renamed from: a */
    public long m4521a() {
        return this.f40026b;
    }

    @NonNull
    /* renamed from: b */
    public T m4520b() {
        return this.f40025a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Timed)) {
            return false;
        }
        Timed timed = (Timed) obj;
        return ObjectHelper.m5574a(this.f40025a, timed.f40025a) && this.f40026b == timed.f40026b && ObjectHelper.m5574a(this.f40027c, timed.f40027c);
    }

    public int hashCode() {
        T t = this.f40025a;
        int hashCode = t != null ? t.hashCode() : 0;
        long j = this.f40026b;
        return (((hashCode * 31) + ((int) (j ^ (j >>> 31)))) * 31) + this.f40027c.hashCode();
    }

    public String toString() {
        return "Timed[time=" + this.f40026b + ", unit=" + this.f40027c + ", value=" + this.f40025a + "]";
    }
}
