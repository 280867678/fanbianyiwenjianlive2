package p063c.p118i.p119a.p120a.p129i2.p140o0;

import android.util.Pair;
import p063c.p118i.p119a.p120a.C1852h1;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1928k;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;

/* renamed from: c.i.a.a.i2.o0.d */
/* loaded from: classes.dex */
final class C2045d {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.i2.o0.d$a */
    /* loaded from: classes.dex */
    public static final class C2046a {

        /* renamed from: a */
        public final int f8993a;

        /* renamed from: b */
        public final long f8994b;

        private C2046a(int i, long j) {
            this.f8993a = i;
            this.f8994b = j;
        }

        /* renamed from: a */
        public static C2046a m18934a(AbstractC1928k abstractC1928k, C2437b0 c2437b0) {
            abstractC1928k.mo18889o(c2437b0.m17604d(), 0, 8);
            c2437b0.m17609P(0);
            return new C2046a(c2437b0.m17594n(), c2437b0.m17588t());
        }
    }

    /* renamed from: a */
    public static C2044c m18936a(AbstractC1928k abstractC1928k) {
        C2046a m18934a;
        byte[] bArr;
        C2445f.m17560e(abstractC1928k);
        C2437b0 c2437b0 = new C2437b0(16);
        if (C2046a.m18934a(abstractC1928k, c2437b0).f8993a != 1380533830) {
            return null;
        }
        abstractC1928k.mo18889o(c2437b0.m17604d(), 0, 4);
        c2437b0.m17609P(0);
        int m17594n = c2437b0.m17594n();
        if (m17594n != 1463899717) {
            StringBuilder sb = new StringBuilder(36);
            sb.append("Unsupported RIFF format: ");
            sb.append(m17594n);
            C2485u.m17301c("WavHeaderReader", sb.toString());
            return null;
        }
        while (true) {
            m18934a = C2046a.m18934a(abstractC1928k, c2437b0);
            if (m18934a.f8993a == 1718449184) {
                break;
            }
            abstractC1928k.mo18895g((int) m18934a.f8994b);
        }
        C2445f.m17559f(m18934a.f8994b >= 16);
        abstractC1928k.mo18889o(c2437b0.m17604d(), 0, 16);
        c2437b0.m17609P(0);
        int m17586v = c2437b0.m17586v();
        int m17586v2 = c2437b0.m17586v();
        int m17587u = c2437b0.m17587u();
        int m17587u2 = c2437b0.m17587u();
        int m17586v3 = c2437b0.m17586v();
        int m17586v4 = c2437b0.m17586v();
        int i = ((int) m18934a.f8994b) - 16;
        if (i > 0) {
            byte[] bArr2 = new byte[i];
            abstractC1928k.mo18889o(bArr2, 0, i);
            bArr = bArr2;
        } else {
            bArr = C2476p0.f10477f;
        }
        return new C2044c(m17586v, m17586v2, m17587u, m17587u2, m17586v3, m17586v4, bArr);
    }

    /* renamed from: b */
    public static Pair<Long, Long> m18935b(AbstractC1928k abstractC1928k) {
        C2445f.m17560e(abstractC1928k);
        abstractC1928k.mo18892k();
        C2437b0 c2437b0 = new C2437b0(8);
        while (true) {
            C2046a m18934a = C2046a.m18934a(abstractC1928k, c2437b0);
            int i = m18934a.f8993a;
            if (i == 1684108385) {
                abstractC1928k.mo18891l(8);
                long position = abstractC1928k.getPosition();
                long j = m18934a.f8994b + position;
                long mo18899b = abstractC1928k.mo18899b();
                if (mo18899b != -1 && j > mo18899b) {
                    StringBuilder sb = new StringBuilder(69);
                    sb.append("Data exceeds input length: ");
                    sb.append(j);
                    sb.append(", ");
                    sb.append(mo18899b);
                    C2485u.m17296h("WavHeaderReader", sb.toString());
                    j = mo18899b;
                }
                return Pair.create(Long.valueOf(position), Long.valueOf(j));
            }
            if (i != 1380533830 && i != 1718449184) {
                StringBuilder sb2 = new StringBuilder(39);
                sb2.append("Ignoring unknown WAV chunk: ");
                sb2.append(i);
                C2485u.m17296h("WavHeaderReader", sb2.toString());
            }
            long j2 = m18934a.f8994b + 8;
            if (m18934a.f8993a == 1380533830) {
                j2 = 12;
            }
            if (j2 > 2147483647L) {
                int i2 = m18934a.f8993a;
                StringBuilder sb3 = new StringBuilder(51);
                sb3.append("Chunk is too large (~2GB+) to skip; id: ");
                sb3.append(i2);
                throw new C1852h1(sb3.toString());
            }
            abstractC1928k.mo18891l((int) j2);
        }
    }
}
