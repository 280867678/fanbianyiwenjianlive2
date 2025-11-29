package p509g.p518j;

import p509g.p514i.p516b.DefaultConstructorMarker;

/* compiled from: Ranges.kt */
/* renamed from: g.j.j */
/* loaded from: classes2.dex */
public final class C6248j extends C6245h implements Range<Integer> {

    /* renamed from: g */
    public static final C6249a f20898g = new C6249a(null);

    /* renamed from: f */
    public static final C6248j f20897f = new C6248j(1, 0);

    /* compiled from: Ranges.kt */
    /* renamed from: g.j.j$a */
    /* loaded from: classes2.dex */
    public static final class C6249a {
        public C6249a() {
        }

        /* renamed from: a */
        public final C6248j m356a() {
            return C6248j.f20897f;
        }

        public /* synthetic */ C6249a(DefaultConstructorMarker bVar) {
            this();
        }
    }

    public C6248j(int i, int i2) {
        super(i, i2, 1);
    }

    /* renamed from: d */
    public Integer m359d() {
        return Integer.valueOf(m363b());
    }

    /* renamed from: e */
    public Integer m358e() {
        return Integer.valueOf(m364a());
    }

    @Override // p509g.p518j.C6245h
    public boolean equals(Object obj) {
        if (obj instanceof C6248j) {
            if (!isEmpty() || !((C6248j) obj).isEmpty()) {
                C6248j jVar = (C6248j) obj;
                if (!(m364a() == jVar.m364a() && m363b() == jVar.m363b())) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // p509g.p518j.C6245h
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (m364a() * 31) + m363b();
    }

    @Override // p509g.p518j.C6245h
    public boolean isEmpty() {
        return m364a() > m363b();
    }

    @Override // p509g.p518j.C6245h
    public String toString() {
        return m364a() + ".." + m363b();
    }
}
