package p421f;

import java.io.Serializable;
import p421f.p435x.p437c.C7261l;

/* renamed from: f.n */
/* loaded from: classes2.dex */
public final class C7141n<A, B, C> implements Serializable {

    /* renamed from: a */
    private final A f29139a;

    /* renamed from: b */
    private final B f29140b;

    /* renamed from: c */
    private final C f29141c;

    public C7141n(A a, B b, C c) {
        this.f29139a = a;
        this.f29140b = b;
        this.f29141c = c;
    }

    /* renamed from: a */
    public final A m2072a() {
        return this.f29139a;
    }

    /* renamed from: b */
    public final B m2071b() {
        return this.f29140b;
    }

    /* renamed from: c */
    public final C m2070c() {
        return this.f29141c;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof C7141n)) {
                return false;
            }
            C7141n c7141n = (C7141n) obj;
            return C7261l.m1867a(this.f29139a, c7141n.f29139a) && C7261l.m1867a(this.f29140b, c7141n.f29140b) && C7261l.m1867a(this.f29141c, c7141n.f29141c);
        }
        return true;
    }

    public int hashCode() {
        A a = this.f29139a;
        int i = 0;
        int hashCode = (a != null ? a.hashCode() : 0) * 31;
        B b = this.f29140b;
        int hashCode2 = (hashCode + (b != null ? b.hashCode() : 0)) * 31;
        C c = this.f29141c;
        if (c != null) {
            i = c.hashCode();
        }
        return hashCode2 + i;
    }

    public String toString() {
        return '(' + this.f29139a + ", " + this.f29140b + ", " + this.f29141c + ')';
    }
}
