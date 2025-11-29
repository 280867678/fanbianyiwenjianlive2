package p426f.p446z;

import p426f.p440x.p442c.C7598g;

/* renamed from: f.z.c */
/* loaded from: classes2.dex */
public final class C7626c extends C7623a {

    /* renamed from: f */
    public static final C7627a f29977f = new C7627a(null);

    /* renamed from: e */
    private static final C7626c f29976e = new C7626c(1, 0);

    /* renamed from: f.z.c$a */
    /* loaded from: classes2.dex */
    public static final class C7627a {
        private C7627a() {
        }

        public /* synthetic */ C7627a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final C7626c m1928a() {
            return C7626c.f29976e;
        }
    }

    public C7626c(int i, int i2) {
        super(i, i2, 1);
    }

    @Override // p426f.p446z.C7623a
    public boolean equals(Object obj) {
        if (obj instanceof C7626c) {
            if (!isEmpty() || !((C7626c) obj).isEmpty()) {
                C7626c c7626c = (C7626c) obj;
                if (m1937b() != c7626c.m1937b() || m1936c() != c7626c.m1936c()) {
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: g */
    public Integer m1930g() {
        return Integer.valueOf(m1936c());
    }

    /* renamed from: h */
    public Integer m1929h() {
        return Integer.valueOf(m1937b());
    }

    @Override // p426f.p446z.C7623a
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (m1937b() * 31) + m1936c();
    }

    @Override // p426f.p446z.C7623a
    public boolean isEmpty() {
        return m1937b() > m1936c();
    }

    @Override // p426f.p446z.C7623a
    public String toString() {
        return m1937b() + ".." + m1936c();
    }
}
