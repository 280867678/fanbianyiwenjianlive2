package p063c.p118i.p119a.p120a.p129i2;

import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: c.i.a.a.i2.y */
/* loaded from: classes.dex */
public interface AbstractC2060y {

    /* renamed from: c.i.a.a.i2.y$a */
    /* loaded from: classes.dex */
    public static final class C2061a {

        /* renamed from: a */
        public final C2063z f9028a;

        /* renamed from: b */
        public final C2063z f9029b;

        public C2061a(C2063z c2063z) {
            this(c2063z, c2063z);
        }

        public C2061a(C2063z c2063z, C2063z c2063z2) {
            this.f9028a = (C2063z) C2445f.m17560e(c2063z);
            this.f9029b = (C2063z) C2445f.m17560e(c2063z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C2061a.class != obj.getClass()) {
                return false;
            }
            C2061a c2061a = (C2061a) obj;
            return this.f9028a.equals(c2061a.f9028a) && this.f9029b.equals(c2061a.f9029b);
        }

        public int hashCode() {
            return (this.f9028a.hashCode() * 31) + this.f9029b.hashCode();
        }

        public String toString() {
            String sb;
            String valueOf = String.valueOf(this.f9028a);
            if (this.f9028a.equals(this.f9029b)) {
                sb = "";
            } else {
                String valueOf2 = String.valueOf(this.f9029b);
                StringBuilder sb2 = new StringBuilder(valueOf2.length() + 2);
                sb2.append(", ");
                sb2.append(valueOf2);
                sb = sb2.toString();
            }
            StringBuilder sb3 = new StringBuilder(valueOf.length() + 2 + String.valueOf(sb).length());
            sb3.append("[");
            sb3.append(valueOf);
            sb3.append(sb);
            sb3.append("]");
            return sb3.toString();
        }
    }

    /* renamed from: c.i.a.a.i2.y$b */
    /* loaded from: classes.dex */
    public static class C2062b implements AbstractC2060y {

        /* renamed from: a */
        private final long f9030a;

        /* renamed from: b */
        private final C2061a f9031b;

        public C2062b(long j) {
            this(j, 0L);
        }

        public C2062b(long j, long j2) {
            this.f9030a = j;
            this.f9031b = new C2061a(j2 == 0 ? C2063z.f9032a : new C2063z(0L, j2));
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2060y
        /* renamed from: f */
        public boolean mo18883f() {
            return false;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2060y
        /* renamed from: h */
        public C2061a mo18882h(long j) {
            return this.f9031b;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2060y
        /* renamed from: i */
        public long mo18881i() {
            return this.f9030a;
        }
    }

    /* renamed from: f */
    boolean mo18883f();

    /* renamed from: h */
    C2061a mo18882h(long j);

    /* renamed from: i */
    long mo18881i();
}
