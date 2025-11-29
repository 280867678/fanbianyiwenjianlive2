package p063c.p120j.p121a.p122a;

import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.b1 */
/* loaded from: classes.dex */
public final class C1638b1 {

    /* renamed from: a */
    public final String f7234a;

    /* renamed from: c.j.a.a.b1$b */
    /* loaded from: classes.dex */
    public static final class C1640b {

        /* renamed from: a */
        private String f7235a;

        /* renamed from: a */
        public C1638b1 m21345a() {
            return new C1638b1(this.f7235a);
        }
    }

    private C1638b1(String str) {
        this.f7234a = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1638b1.class == obj.getClass()) {
            return C2500p0.m18408b(this.f7234a, ((C1638b1) obj).f7234a);
        }
        return false;
    }

    public int hashCode() {
        String str = this.f7234a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }
}
