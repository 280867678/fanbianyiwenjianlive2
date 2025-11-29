package p426f;

import java.io.Serializable;
import p426f.p440x.p442c.C7603l;

/* renamed from: f.j */
/* loaded from: classes2.dex */
public final class C7477j<A, B> implements Serializable {

    /* renamed from: a */
    private final A f29890a;

    /* renamed from: b */
    private final B f29891b;

    public C7477j(A a, B b) {
        this.f29890a = a;
        this.f29891b = b;
    }

    /* renamed from: a */
    public final A m2204a() {
        return this.f29890a;
    }

    /* renamed from: b */
    public final B m2203b() {
        return this.f29891b;
    }

    /* renamed from: c */
    public final A m2202c() {
        return this.f29890a;
    }

    /* renamed from: d */
    public final B m2201d() {
        return this.f29891b;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof C7477j)) {
                return false;
            }
            C7477j c7477j = (C7477j) obj;
            return C7603l.m1984a(this.f29890a, c7477j.f29890a) && C7603l.m1984a(this.f29891b, c7477j.f29891b);
        }
        return true;
    }

    public int hashCode() {
        A a = this.f29890a;
        int i = 0;
        int hashCode = (a != null ? a.hashCode() : 0) * 31;
        B b = this.f29891b;
        if (b != null) {
            i = b.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        return '(' + this.f29890a + ", " + this.f29891b + ')';
    }
}
