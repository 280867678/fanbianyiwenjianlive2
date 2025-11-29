package p063c.p118i.p119a.p120a.p129i2.p140o0;

import android.util.Pair;
import p063c.p118i.p119a.p120a.C1834h1;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1910k;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;

/* renamed from: c.i.a.a.i2.o0.d */
/* loaded from: classes.dex */
final class C2027d {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.i2.o0.d$a */
    /* loaded from: classes.dex */
    public static final class C2028a {

        /* renamed from: a */
        public final int f8987a;

        /* renamed from: b */
        public final long f8988b;

        private C2028a(int i, long j) {
            this.f8987a = i;
            this.f8988b = j;
        }

        /* renamed from: a */
        public static C2028a m9799a(AbstractC1910k abstractC1910k, C2419b0 c2419b0) {
            abstractC1910k.mo7653o(c2419b0.mo8870d(), 0, 8);
            c2419b0.mo8865P(0);
            return new C2028a(c2419b0.mo8880n(), c2419b0.mo8886t());
        }
    }

    /* renamed from: a */
    public static C2026c m9797a(AbstractC1910k abstractC1910k) {
        C2028a m9799a;
        byte[] bArr;
        C2427f.m11766e(abstractC1910k);
        C2419b0 c2419b0 = new C2419b0(16);
        if (C2028a.m9799a(abstractC1910k, c2419b0).f8987a != 1380533830) {
            return null;
        }
        abstractC1910k.mo7653o(c2419b0.mo8870d(), 0, 4);
        c2419b0.mo8865P(0);
        int mo8880n = c2419b0.mo8880n();
        if (mo8880n != 1463899717) {
            StringBuilder sb = new StringBuilder(36);
            sb.append("Unsupported RIFF format: ");
            sb.append(mo8880n);
            C2467u.m12049c("WavHeaderReader", sb.toString());
            return null;
        }
        while (true) {
            m9799a = C2028a.m9799a(abstractC1910k, c2419b0);
            if (m9799a.f8987a == 1718449184) {
                break;
            }
            abstractC1910k.mo7646g((int) m9799a.f8988b);
        }
        C2427f.m11767f(m9799a.f8988b >= 16);
        abstractC1910k.mo7653o(c2419b0.mo8870d(), 0, 16);
        c2419b0.mo8865P(0);
        int mo8888v = c2419b0.mo8888v();
        int mo8888v2 = c2419b0.mo8888v();
        int mo8887u = c2419b0.mo8887u();
        int mo8887u2 = c2419b0.mo8887u();
        int mo8888v3 = c2419b0.mo8888v();
        int mo8888v4 = c2419b0.mo8888v();
        int i = ((int) m9799a.f8988b) - 16;
        if (i > 0) {
            byte[] bArr2 = new byte[i];
            abstractC1910k.mo7653o(bArr2, 0, i);
            bArr = bArr2;
        } else {
            bArr = C2458p0.f10471f;
        }
        return new C2026c(mo8888v, mo8888v2, mo8887u, mo8887u2, mo8888v3, mo8888v4, bArr);
    }

    /* renamed from: b */
    public static Pair<Long, Long> m9798b(AbstractC1910k abstractC1910k) {
        C2427f.m11766e(abstractC1910k);
        abstractC1910k.mo7650k();
        C2419b0 c2419b0 = new C2419b0(8);
        while (true) {
            C2028a m9799a = C2028a.m9799a(abstractC1910k, c2419b0);
            int i = m9799a.f8987a;
            if (i == 1684108385) {
                abstractC1910k.mo7651l(8);
                long position = abstractC1910k.getPosition();
                long j = m9799a.f8988b + position;
                long mo7642b = abstractC1910k.mo7642b();
                if (mo7642b != -1 && j > mo7642b) {
                    StringBuilder sb = new StringBuilder(69);
                    sb.append("Data exceeds input length: ");
                    sb.append(j);
                    sb.append(", ");
                    sb.append(mo7642b);
                    C2467u.m12054h("WavHeaderReader", sb.toString());
                    j = mo7642b;
                }
                return Pair.create(Long.valueOf(position), Long.valueOf(j));
            }
            if (i != 1380533830 && i != 1718449184) {
                StringBuilder sb2 = new StringBuilder(39);
                sb2.append("Ignoring unknown WAV chunk: ");
                sb2.append(i);
                C2467u.m12054h("WavHeaderReader", sb2.toString());
            }
            long j2 = m9799a.f8988b + 8;
            if (m9799a.f8987a == 1380533830) {
                j2 = 12;
            }
            if (j2 > 2147483647L) {
                int i2 = m9799a.f8987a;
                StringBuilder sb3 = new StringBuilder(51);
                sb3.append("Chunk is too large (~2GB+) to skip; id: ");
                sb3.append(i2);
                throw new C1834h1(sb3.toString());
            }
            abstractC1910k.mo7651l((int) j2);
        }
    }
}
