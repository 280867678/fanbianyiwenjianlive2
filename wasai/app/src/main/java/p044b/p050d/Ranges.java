package p044b.p050d;

import p044b.p047c.p049b.DefaultConstructorMarker;

/* renamed from: b.d.c */
/* loaded from: classes.dex */
public final class Ranges extends Progressions {

    /* renamed from: b */
    public static final C0814a f4380b = new C0814a(null);

    /* renamed from: c */
    private static final Ranges f4381c = new Ranges(1, 0);

    public Ranges(int i, int i2) {
        super(i, i2, 1);
    }

    @Override // p044b.p050d.Progressions
    /* renamed from: e */
    public boolean mo21608e() {
        return m21614a() > m21613b();
    }

    @Override // p044b.p050d.Progressions
    public boolean equals(Object obj) {
        if (obj instanceof Ranges) {
            if (!mo21608e() || !((Ranges) obj).mo21608e()) {
                Ranges cVar = (Ranges) obj;
                if (!(m21614a() == cVar.m21614a() && m21613b() == cVar.m21613b())) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // p044b.p050d.Progressions
    public int hashCode() {
        if (mo21608e()) {
            return -1;
        }
        return (m21614a() * 31) + m21613b();
    }

    @Override // p044b.p050d.Progressions
    public String toString() {
        return m21614a() + ".." + m21613b();
    }

    /* compiled from: Ranges.kt */
    /* renamed from: b.d.c$a */
    /* loaded from: classes.dex */
    public static final class C0814a {
        private C0814a() {
        }

        public /* synthetic */ C0814a(DefaultConstructorMarker bVar) {
            this();
        }

        /* renamed from: a */
        public final Ranges m21606a() {
            return Ranges.f4381c;
        }
    }
}
