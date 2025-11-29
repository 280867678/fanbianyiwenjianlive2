package a.b.v.l;

import a.b.a.g0;
import a.b.a.h0;

/* compiled from: Pair.java */
/* loaded from: classes.dex */
public class n<F, S> {
    @h0

    /* renamed from: a  reason: collision with root package name */
    public final F f634a;
    @h0

    /* renamed from: b  reason: collision with root package name */
    public final S f635b;

    public n(@h0 F f2, @h0 S s) {
        this.f634a = f2;
        this.f635b = s;
    }

    @g0
    public static <A, B> n<A, B> a(@h0 A a2, @h0 B b2) {
        return new n<>(a2, b2);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return m.a(nVar.f634a, this.f634a) && m.a(nVar.f635b, this.f635b);
    }

    public int hashCode() {
        F f2 = this.f634a;
        int i2 = 0;
        int hashCode = f2 == null ? 0 : f2.hashCode();
        S s = this.f635b;
        if (s != null) {
            i2 = s.hashCode();
        }
        return hashCode ^ i2;
    }

    public String toString() {
        return "Pair{" + String.valueOf(this.f634a) + " " + String.valueOf(this.f635b) + "}";
    }
}
