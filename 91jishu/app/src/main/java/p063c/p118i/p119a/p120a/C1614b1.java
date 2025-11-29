package p063c.p118i.p119a.p120a;

import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.b1 */
/* loaded from: classes.dex */
public final class C1614b1 {

    /* renamed from: a */
    public final String f7206a;

    /* renamed from: c.i.a.a.b1$b */
    /* loaded from: classes.dex */
    public static final class C1616b {

        /* renamed from: a */
        private String f7207a;

        /* renamed from: a */
        public C1614b1 m20338a() {
            return new C1614b1(this.f7207a);
        }
    }

    private C1614b1(String str) {
        this.f7206a = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1614b1.class == obj.getClass()) {
            return C2476p0.m17401b(this.f7206a, ((C1614b1) obj).f7206a);
        }
        return false;
    }

    public int hashCode() {
        String str = this.f7206a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }
}
