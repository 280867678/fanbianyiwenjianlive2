package p426f;

import java.io.Serializable;
import p426f.p440x.p442c.C7603l;

/* renamed from: f.n */
/* loaded from: classes2.dex */
public final class C7483n<A, B, C> implements Serializable {

    /* renamed from: a */
    private final A f29897a;

    /* renamed from: b */
    private final B f29898b;

    /* renamed from: c */
    private final C f29899c;

    public C7483n(A a, B b, C c) {
        this.f29897a = a;
        this.f29898b = b;
        this.f29899c = c;
    }

    /* renamed from: a */
    public final A m2196a() {
        return this.f29897a;
    }

    /* renamed from: b */
    public final B m2195b() {
        return this.f29898b;
    }

    /* renamed from: c */
    public final C m2194c() {
        return this.f29899c;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof C7483n)) {
                return false;
            }
            C7483n c7483n = (C7483n) obj;
            return C7603l.m1984a(this.f29897a, c7483n.f29897a) && C7603l.m1984a(this.f29898b, c7483n.f29898b) && C7603l.m1984a(this.f29899c, c7483n.f29899c);
        }
        return true;
    }

    public int hashCode() {
        A a = this.f29897a;
        int i = 0;
        int hashCode = (a != null ? a.hashCode() : 0) * 31;
        B b = this.f29898b;
        int hashCode2 = (hashCode + (b != null ? b.hashCode() : 0)) * 31;
        C c = this.f29899c;
        if (c != null) {
            i = c.hashCode();
        }
        return hashCode2 + i;
    }

    public String toString() {
        return '(' + this.f29897a + ", " + this.f29898b + ", " + this.f29899c + ')';
    }
}
