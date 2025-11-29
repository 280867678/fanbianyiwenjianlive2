package p421f.p441z;

import p421f.p435x.p437c.C7256g;

/* renamed from: f.z.c */
/* loaded from: classes2.dex */
public final class C7283c extends C7280a {

    /* renamed from: f */
    public static final C7284a f29218f = new C7284a(null);

    /* renamed from: e */
    private static final C7283c f29217e = new C7283c(1, 0);

    /* renamed from: f.z.c$a */
    /* loaded from: classes2.dex */
    public static final class C7284a {
        private C7284a() {
        }

        public /* synthetic */ C7284a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final C7283c m1811a() {
            return C7283c.f29217e;
        }
    }

    public C7283c(int i, int i2) {
        super(i, i2, 1);
    }

    @Override // p421f.p441z.C7280a
    public boolean equals(Object obj) {
        if (obj instanceof C7283c) {
            if (!isEmpty() || !((C7283c) obj).isEmpty()) {
                C7283c c7283c = (C7283c) obj;
                if (m1820b() != c7283c.m1820b() || m1819c() != c7283c.m1819c()) {
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: g */
    public Integer m1813g() {
        return Integer.valueOf(m1819c());
    }

    /* renamed from: h */
    public Integer m1812h() {
        return Integer.valueOf(m1820b());
    }

    @Override // p421f.p441z.C7280a
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (m1820b() * 31) + m1819c();
    }

    @Override // p421f.p441z.C7280a
    public boolean isEmpty() {
        return m1820b() > m1819c();
    }

    @Override // p421f.p441z.C7280a
    public String toString() {
        return m1820b() + ".." + m1819c();
    }
}
