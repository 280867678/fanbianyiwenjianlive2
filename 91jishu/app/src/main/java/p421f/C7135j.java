package p421f;

import java.io.Serializable;
import p421f.p435x.p437c.C7261l;

/* renamed from: f.j */
/* loaded from: classes2.dex */
public final class C7135j<A, B> implements Serializable {

    /* renamed from: a */
    private final A f29132a;

    /* renamed from: b */
    private final B f29133b;

    public C7135j(A a, B b) {
        this.f29132a = a;
        this.f29133b = b;
    }

    /* renamed from: a */
    public final A m2080a() {
        return this.f29132a;
    }

    /* renamed from: b */
    public final B m2079b() {
        return this.f29133b;
    }

    /* renamed from: c */
    public final A m2078c() {
        return this.f29132a;
    }

    /* renamed from: d */
    public final B m2077d() {
        return this.f29133b;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof C7135j)) {
                return false;
            }
            C7135j c7135j = (C7135j) obj;
            return C7261l.m1867a(this.f29132a, c7135j.f29132a) && C7261l.m1867a(this.f29133b, c7135j.f29133b);
        }
        return true;
    }

    public int hashCode() {
        A a = this.f29132a;
        int i = 0;
        int hashCode = (a != null ? a.hashCode() : 0) * 31;
        B b = this.f29133b;
        if (b != null) {
            i = b.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        return '(' + this.f29132a + ", " + this.f29133b + ')';
    }
}
