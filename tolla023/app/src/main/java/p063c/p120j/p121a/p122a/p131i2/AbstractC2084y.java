package p063c.p120j.p121a.p122a.p131i2;

import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: c.j.a.a.i2.y */
/* loaded from: classes.dex */
public interface AbstractC2084y {

    /* renamed from: c.j.a.a.i2.y$a */
    /* loaded from: classes.dex */
    public static final class C2085a {

        /* renamed from: a */
        public final C2087z f9056a;

        /* renamed from: b */
        public final C2087z f9057b;

        public C2085a(C2087z c2087z) {
            this(c2087z, c2087z);
        }

        public C2085a(C2087z c2087z, C2087z c2087z2) {
            this.f9056a = (C2087z) C2469f.m18567e(c2087z);
            this.f9057b = (C2087z) C2469f.m18567e(c2087z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C2085a.class != obj.getClass()) {
                return false;
            }
            C2085a c2085a = (C2085a) obj;
            return this.f9056a.equals(c2085a.f9056a) && this.f9057b.equals(c2085a.f9057b);
        }

        public int hashCode() {
            return (this.f9056a.hashCode() * 31) + this.f9057b.hashCode();
        }

        public String toString() {
            String sb;
            String valueOf = String.valueOf(this.f9056a);
            if (this.f9056a.equals(this.f9057b)) {
                sb = "";
            } else {
                String valueOf2 = String.valueOf(this.f9057b);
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

    /* renamed from: c.j.a.a.i2.y$b */
    /* loaded from: classes.dex */
    public static class C2086b implements AbstractC2084y {

        /* renamed from: a */
        private final long f9058a;

        /* renamed from: b */
        private final C2085a f9059b;

        public C2086b(long j) {
            this(j, 0L);
        }

        public C2086b(long j, long j2) {
            this.f9058a = j;
            this.f9059b = new C2085a(j2 == 0 ? C2087z.f9060a : new C2087z(0L, j2));
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC2084y
        /* renamed from: f */
        public boolean mo19890f() {
            return false;
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC2084y
        /* renamed from: h */
        public C2085a mo19889h(long j) {
            return this.f9059b;
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC2084y
        /* renamed from: i */
        public long mo19888i() {
            return this.f9058a;
        }
    }

    /* renamed from: f */
    boolean mo19890f();

    /* renamed from: h */
    C2085a mo19889h(long j);

    /* renamed from: i */
    long mo19888i();
}
