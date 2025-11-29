package defpackage;

import io.reactivex.internal.functions.a;
import java.util.concurrent.TimeUnit;

/* compiled from: Timed.java */
/* renamed from: kt  reason: default package */
/* loaded from: classes2.dex */
public final class kt<T> {
    final T a;
    final long b;
    final TimeUnit c;

    public kt(T t, long j, TimeUnit timeUnit) {
        this.a = t;
        this.b = j;
        a.a(timeUnit, "unit is null");
        this.c = timeUnit;
    }

    public long a() {
        return this.b;
    }

    public T b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof kt)) {
            return false;
        }
        kt ktVar = (kt) obj;
        return a.a(this.a, ktVar.a) && this.b == ktVar.b && a.a(this.c, ktVar.c);
    }

    public int hashCode() {
        T t = this.a;
        int hashCode = t != null ? t.hashCode() : 0;
        long j = this.b;
        return (((hashCode * 31) + ((int) (j ^ (j >>> 31)))) * 31) + this.c.hashCode();
    }

    public String toString() {
        return "Timed[time=" + this.b + ", unit=" + this.c + ", value=" + this.a + "]";
    }
}
