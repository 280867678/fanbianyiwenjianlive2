package p421f.p435x.p437c;

import p421f.p422a0.AbstractC7084a;
import p421f.p422a0.AbstractC7087d;

/* renamed from: f.x.c.i */
/* loaded from: classes2.dex */
public class C7258i extends AbstractC7250c implements AbstractC7257h, AbstractC7087d {

    /* renamed from: h */
    private final int f29195h;

    /* renamed from: i */
    private final int f29196i;

    public C7258i(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.f29195h = i;
        this.f29196i = i2 >> 1;
    }

    @Override // p421f.p435x.p437c.AbstractC7250c
    /* renamed from: b */
    protected AbstractC7084a mo1870b() {
        return C7268r.m1849a(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C7258i) {
            C7258i c7258i = (C7258i) obj;
            return C7261l.m1867a(m1875f(), c7258i.m1875f()) && m1876e().equals(c7258i.m1876e()) && m1874g().equals(c7258i.m1874g()) && this.f29196i == c7258i.f29196i && this.f29195h == c7258i.f29195h && C7261l.m1867a(m1877d(), c7258i.m1877d());
        } else if (!(obj instanceof AbstractC7087d)) {
            return false;
        } else {
            return obj.equals(m1878a());
        }
    }

    public int hashCode() {
        return (((m1875f() == null ? 0 : m1875f().hashCode() * 31) + m1876e().hashCode()) * 31) + m1874g().hashCode();
    }

    public String toString() {
        AbstractC7084a m1878a = m1878a();
        if (m1878a != this) {
            return m1878a.toString();
        }
        if ("<init>".equals(m1876e())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + m1876e() + " (Kotlin reflection is not available)";
    }
}
