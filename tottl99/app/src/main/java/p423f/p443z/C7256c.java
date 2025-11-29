package p423f.p443z;

import p423f.p437x.p439c.C7229g;

/* renamed from: f.z.c */
/* loaded from: classes2.dex */
public final class C7256c extends C7253a {

    /* renamed from: f */
    public static final C7257a f26369f = new C7257a(null);

    /* renamed from: e */
    private static final C7256c f26368e = new C7256c(1, 0);

    /* renamed from: f.z.c$a */
    /* loaded from: classes2.dex */
    public static final class C7257a {
        private C7257a() {
        }

        public /* synthetic */ C7257a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final C7256c mo25059a() {
            return C7256c.f26368e;
        }
    }

    public C7256c(int i, int i2) {
        super(i, i2, 1);
    }

    @Override // p423f.p443z.C7253a
    public boolean equals(Object obj) {
        if (obj instanceof C7256c) {
            if (!isEmpty() || !((C7256c) obj).isEmpty()) {
                C7256c c7256c = (C7256c) obj;
                if (mo25046b() != c7256c.mo25046b() || mo25047c() != c7256c.mo25047c()) {
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: g */
    public Integer mo25057g() {
        return Integer.valueOf(mo25047c());
    }

    /* renamed from: h */
    public Integer mo25058h() {
        return Integer.valueOf(mo25046b());
    }

    @Override // p423f.p443z.C7253a
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (mo25046b() * 31) + mo25047c();
    }

    @Override // p423f.p443z.C7253a
    public boolean isEmpty() {
        return mo25046b() > mo25047c();
    }

    @Override // p423f.p443z.C7253a
    public String toString() {
        return mo25046b() + ".." + mo25047c();
    }
}
