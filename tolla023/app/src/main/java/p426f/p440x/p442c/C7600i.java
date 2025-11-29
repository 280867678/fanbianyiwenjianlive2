package p426f.p440x.p442c;

import p426f.p427a0.AbstractC7426a;
import p426f.p427a0.AbstractC7429d;

/* renamed from: f.x.c.i */
/* loaded from: classes2.dex */
public class C7600i extends AbstractC7592c implements AbstractC7599h, AbstractC7429d {

    /* renamed from: h */
    private final int f29953h;

    /* renamed from: i */
    private final int f29954i;

    public C7600i(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.f29953h = i;
        this.f29954i = i2 >> 1;
    }

    @Override // p426f.p440x.p442c.AbstractC7592c
    /* renamed from: b */
    protected AbstractC7426a mo1987b() {
        return C7611s.m1966a(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C7600i) {
            C7600i c7600i = (C7600i) obj;
            return C7603l.m1984a(m1992f(), c7600i.m1992f()) && m1993e().equals(c7600i.m1993e()) && m1991g().equals(c7600i.m1991g()) && this.f29954i == c7600i.f29954i && this.f29953h == c7600i.f29953h && C7603l.m1984a(m1994d(), c7600i.m1994d());
        } else if (!(obj instanceof AbstractC7429d)) {
            return false;
        } else {
            return obj.equals(m1995a());
        }
    }

    public int hashCode() {
        return (((m1992f() == null ? 0 : m1992f().hashCode() * 31) + m1993e().hashCode()) * 31) + m1991g().hashCode();
    }

    public String toString() {
        AbstractC7426a m1995a = m1995a();
        if (m1995a != this) {
            return m1995a.toString();
        }
        if ("<init>".equals(m1993e())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + m1993e() + " (Kotlin reflection is not available)";
    }
}
