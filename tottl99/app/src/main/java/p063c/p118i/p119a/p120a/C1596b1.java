package p063c.p118i.p119a.p120a;

import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.b1 */
/* loaded from: classes.dex */
public final class C1596b1 {

    /* renamed from: a */
    public final String f7200a;

    /* renamed from: c.i.a.a.b1$b */
    /* loaded from: classes.dex */
    public static final class C1598b {

        /* renamed from: a */
        private String f7201a;

        /* renamed from: a */
        public C1596b1 mo6989a() {
            return new C1596b1(this.f7201a);
        }
    }

    private C1596b1(String str) {
        this.f7200a = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1596b1.class == obj.getClass()) {
            return C2458p0.m11948b(this.f7200a, ((C1596b1) obj).f7200a);
        }
        return false;
    }

    public int hashCode() {
        String str = this.f7200a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }
}
