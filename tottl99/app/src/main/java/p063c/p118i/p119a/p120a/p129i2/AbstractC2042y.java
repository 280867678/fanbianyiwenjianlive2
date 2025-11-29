package p063c.p118i.p119a.p120a.p129i2;

import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: c.i.a.a.i2.y */
/* loaded from: classes.dex */
public interface AbstractC2042y {

    /* renamed from: c.i.a.a.i2.y$a */
    /* loaded from: classes.dex */
    public static final class C2043a {

        /* renamed from: a */
        public final C2045z f9022a;

        /* renamed from: b */
        public final C2045z f9023b;

        public C2043a(C2045z c2045z) {
            this(c2045z, c2045z);
        }

        public C2043a(C2045z c2045z, C2045z c2045z2) {
            this.f9022a = (C2045z) C2427f.m11766e(c2045z);
            this.f9023b = (C2045z) C2427f.m11766e(c2045z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C2043a.class != obj.getClass()) {
                return false;
            }
            C2043a c2043a = (C2043a) obj;
            return this.f9022a.equals(c2043a.f9022a) && this.f9023b.equals(c2043a.f9023b);
        }

        public int hashCode() {
            return (this.f9022a.hashCode() * 31) + this.f9023b.hashCode();
        }

        public String toString() {
            String sb;
            String valueOf = String.valueOf(this.f9022a);
            if (this.f9022a.equals(this.f9023b)) {
                sb = "";
            } else {
                String valueOf2 = String.valueOf(this.f9023b);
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
    public static class C2044b implements AbstractC2042y {

        /* renamed from: a */
        private final long f9024a;

        /* renamed from: b */
        private final C2043a f9025b;

        public C2044b(long j) {
            this(j, 0L);
        }

        public C2044b(long j, long j2) {
            this.f9024a = j;
            this.f9025b = new C2043a(j2 == 0 ? C2045z.f9026a : new C2045z(0L, j2));
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2042y
        /* renamed from: f */
        public boolean mo7615f() {
            return false;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2042y
        /* renamed from: h */
        public C2043a mo7616h(long j) {
            return this.f9025b;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2042y
        /* renamed from: i */
        public long mo7617i() {
            return this.f9024a;
        }
    }

    /* renamed from: f */
    boolean mo7615f();

    /* renamed from: h */
    C2043a mo7616h(long j);

    /* renamed from: i */
    long mo7617i();
}
