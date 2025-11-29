package p063c.p120j.p121a.p122a.p131i2.p142o0;

import android.util.Pair;
import p063c.p120j.p121a.p122a.C1876h1;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1952k;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;

/* renamed from: c.j.a.a.i2.o0.d */
/* loaded from: classes.dex */
final class C2069d {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.i2.o0.d$a */
    /* loaded from: classes.dex */
    public static final class C2070a {

        /* renamed from: a */
        public final int f9021a;

        /* renamed from: b */
        public final long f9022b;

        private C2070a(int i, long j) {
            this.f9021a = i;
            this.f9022b = j;
        }

        /* renamed from: a */
        public static C2070a m19941a(AbstractC1952k abstractC1952k, C2461b0 c2461b0) {
            abstractC1952k.mo19896o(c2461b0.m18611d(), 0, 8);
            c2461b0.m18616P(0);
            return new C2070a(c2461b0.m18601n(), c2461b0.m18595t());
        }
    }

    /* renamed from: a */
    public static C2068c m19943a(AbstractC1952k abstractC1952k) {
        C2070a m19941a;
        byte[] bArr;
        C2469f.m18567e(abstractC1952k);
        C2461b0 c2461b0 = new C2461b0(16);
        if (C2070a.m19941a(abstractC1952k, c2461b0).f9021a != 1380533830) {
            return null;
        }
        abstractC1952k.mo19896o(c2461b0.m18611d(), 0, 4);
        c2461b0.m18616P(0);
        int m18601n = c2461b0.m18601n();
        if (m18601n != 1463899717) {
            StringBuilder sb = new StringBuilder(36);
            sb.append("Unsupported RIFF format: ");
            sb.append(m18601n);
            C2509u.m18308c("WavHeaderReader", sb.toString());
            return null;
        }
        while (true) {
            m19941a = C2070a.m19941a(abstractC1952k, c2461b0);
            if (m19941a.f9021a == 1718449184) {
                break;
            }
            abstractC1952k.mo19902g((int) m19941a.f9022b);
        }
        C2469f.m18566f(m19941a.f9022b >= 16);
        abstractC1952k.mo19896o(c2461b0.m18611d(), 0, 16);
        c2461b0.m18616P(0);
        int m18593v = c2461b0.m18593v();
        int m18593v2 = c2461b0.m18593v();
        int m18594u = c2461b0.m18594u();
        int m18594u2 = c2461b0.m18594u();
        int m18593v3 = c2461b0.m18593v();
        int m18593v4 = c2461b0.m18593v();
        int i = ((int) m19941a.f9022b) - 16;
        if (i > 0) {
            byte[] bArr2 = new byte[i];
            abstractC1952k.mo19896o(bArr2, 0, i);
            bArr = bArr2;
        } else {
            bArr = C2500p0.f10505f;
        }
        return new C2068c(m18593v, m18593v2, m18594u, m18594u2, m18593v3, m18593v4, bArr);
    }

    /* renamed from: b */
    public static Pair<Long, Long> m19942b(AbstractC1952k abstractC1952k) {
        C2469f.m18567e(abstractC1952k);
        abstractC1952k.mo19899k();
        C2461b0 c2461b0 = new C2461b0(8);
        while (true) {
            C2070a m19941a = C2070a.m19941a(abstractC1952k, c2461b0);
            int i = m19941a.f9021a;
            if (i == 1684108385) {
                abstractC1952k.mo19898l(8);
                long position = abstractC1952k.getPosition();
                long j = m19941a.f9022b + position;
                long mo19906b = abstractC1952k.mo19906b();
                if (mo19906b != -1 && j > mo19906b) {
                    StringBuilder sb = new StringBuilder(69);
                    sb.append("Data exceeds input length: ");
                    sb.append(j);
                    sb.append(", ");
                    sb.append(mo19906b);
                    C2509u.m18303h("WavHeaderReader", sb.toString());
                    j = mo19906b;
                }
                return Pair.create(Long.valueOf(position), Long.valueOf(j));
            }
            if (i != 1380533830 && i != 1718449184) {
                StringBuilder sb2 = new StringBuilder(39);
                sb2.append("Ignoring unknown WAV chunk: ");
                sb2.append(i);
                C2509u.m18303h("WavHeaderReader", sb2.toString());
            }
            long j2 = m19941a.f9022b + 8;
            if (m19941a.f9021a == 1380533830) {
                j2 = 12;
            }
            if (j2 > 2147483647L) {
                int i2 = m19941a.f9021a;
                StringBuilder sb3 = new StringBuilder(51);
                sb3.append("Chunk is too large (~2GB+) to skip; id: ");
                sb3.append(i2);
                throw new C1876h1(sb3.toString());
            }
            abstractC1952k.mo19898l((int) j2);
        }
    }
}
