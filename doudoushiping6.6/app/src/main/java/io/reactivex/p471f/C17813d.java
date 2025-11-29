package io.reactivex.p471f;

import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.internal.functions.C17871a;
import java.util.concurrent.TimeUnit;

/* renamed from: io.reactivex.f.d */
/* loaded from: classes.dex */
public final class C17813d<T> {

    /* renamed from: a */
    final T f56452a;

    /* renamed from: b */
    final long f56453b;

    /* renamed from: c */
    final TimeUnit f56454c;

    public C17813d(@AbstractC17758e T t, long j, @AbstractC17758e TimeUnit timeUnit) {
        this.f56452a = t;
        this.f56453b = j;
        this.f56454c = (TimeUnit) C17871a.m16931a(timeUnit, "unit is null");
    }

    @AbstractC17758e
    /* renamed from: a */
    public T m17003a() {
        return this.f56452a;
    }

    @AbstractC17758e
    /* renamed from: b */
    public TimeUnit m17001b() {
        return this.f56454c;
    }

    /* renamed from: c */
    public long m17000c() {
        return this.f56453b;
    }

    /* renamed from: a */
    public long m17002a(@AbstractC17758e TimeUnit timeUnit) {
        return timeUnit.convert(this.f56453b, this.f56454c);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C17813d)) {
            return false;
        }
        C17813d dVar = (C17813d) obj;
        return C17871a.m16932a(this.f56452a, dVar.f56452a) && this.f56453b == dVar.f56453b && C17871a.m16932a(this.f56454c, dVar.f56454c);
    }

    public int hashCode() {
        T t = this.f56452a;
        int hashCode = t != null ? t.hashCode() : 0;
        long j = this.f56453b;
        return (((hashCode * 31) + ((int) (j ^ (j >>> 31)))) * 31) + this.f56454c.hashCode();
    }

    public String toString() {
        return "Timed[time=" + this.f56453b + ", unit=" + this.f56454c + ", value=" + this.f56452a + "]";
    }
}
