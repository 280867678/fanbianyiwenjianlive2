package p063c.p120j.p121a.p122a.p153m2;

import com.google.android.exoplayer2.upstream.AbstractC4584f;
import com.google.android.exoplayer2.upstream.AbstractC4609k;
import com.google.android.exoplayer2.upstream.C4581e;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import p063c.p120j.p121a.p122a.p126e2.C1784b;
import p063c.p120j.p121a.p122a.p126e2.C1790f;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0;
import p063c.p120j.p121a.p122a.p153m2.C2268m0;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.a.a.m2.l0 */
/* loaded from: classes.dex */
public class C2265l0 {

    /* renamed from: a */
    private final AbstractC4584f f9565a;

    /* renamed from: b */
    private final int f9566b;

    /* renamed from: c */
    private final C2461b0 f9567c = new C2461b0(32);

    /* renamed from: d */
    private C2266a f9568d;

    /* renamed from: e */
    private C2266a f9569e;

    /* renamed from: f */
    private C2266a f9570f;

    /* renamed from: g */
    private long f9571g;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.m2.l0$a */
    /* loaded from: classes.dex */
    public static final class C2266a {

        /* renamed from: a */
        public final long f9572a;

        /* renamed from: b */
        public final long f9573b;

        /* renamed from: c */
        public boolean f9574c;

        /* renamed from: d */
        public C4581e f9575d;

        /* renamed from: e */
        public C2266a f9576e;

        public C2266a(long j, int i) {
            this.f9572a = j;
            this.f9573b = j + i;
        }

        /* renamed from: a */
        public C2266a m19360a() {
            this.f9575d = null;
            C2266a c2266a = this.f9576e;
            this.f9576e = null;
            return c2266a;
        }

        /* renamed from: b */
        public void m19359b(C4581e c4581e, C2266a c2266a) {
            this.f9575d = c4581e;
            this.f9576e = c2266a;
            this.f9574c = true;
        }

        /* renamed from: c */
        public int m19358c(long j) {
            return ((int) (j - this.f9572a)) + this.f9575d.f17528b;
        }
    }

    public C2265l0(AbstractC4584f abstractC4584f) {
        this.f9565a = abstractC4584f;
        int mo11913e = abstractC4584f.mo11913e();
        this.f9566b = mo11913e;
        C2266a c2266a = new C2266a(0L, mo11913e);
        this.f9568d = c2266a;
        this.f9569e = c2266a;
        this.f9570f = c2266a;
    }

    /* renamed from: a */
    private void m19376a(C2266a c2266a) {
        if (!c2266a.f9574c) {
            return;
        }
        C2266a c2266a2 = this.f9570f;
        int i = (c2266a2.f9574c ? 1 : 0) + (((int) (c2266a2.f9572a - c2266a.f9572a)) / this.f9566b);
        C4581e[] c4581eArr = new C4581e[i];
        for (int i2 = 0; i2 < i; i2++) {
            c4581eArr[i2] = c2266a.f9575d;
            c2266a = c2266a.m19360a();
        }
        this.f9565a.mo11914d(c4581eArr);
    }

    /* renamed from: d */
    private static C2266a m19373d(C2266a c2266a, long j) {
        while (j >= c2266a.f9573b) {
            c2266a = c2266a.f9576e;
        }
        return c2266a;
    }

    /* renamed from: f */
    private void m19371f(int i) {
        long j = this.f9571g + i;
        this.f9571g = j;
        C2266a c2266a = this.f9570f;
        if (j == c2266a.f9573b) {
            this.f9570f = c2266a.f9576e;
        }
    }

    /* renamed from: g */
    private int m19370g(int i) {
        C2266a c2266a = this.f9570f;
        if (!c2266a.f9574c) {
            c2266a.m19359b(this.f9565a.mo11916b(), new C2266a(this.f9570f.f9573b, this.f9566b));
        }
        return Math.min(i, (int) (this.f9570f.f9573b - this.f9571g));
    }

    /* renamed from: h */
    private static C2266a m19369h(C2266a c2266a, long j, ByteBuffer byteBuffer, int i) {
        C2266a m19373d = m19373d(c2266a, j);
        while (i > 0) {
            int min = Math.min(i, (int) (m19373d.f9573b - j));
            byteBuffer.put(m19373d.f9575d.f17527a, m19373d.m19358c(j), min);
            i -= min;
            j += min;
            if (j == m19373d.f9573b) {
                m19373d = m19373d.f9576e;
            }
        }
        return m19373d;
    }

    /* renamed from: i */
    private static C2266a m19368i(C2266a c2266a, long j, byte[] bArr, int i) {
        C2266a m19373d = m19373d(c2266a, j);
        int i2 = i;
        while (i2 > 0) {
            int min = Math.min(i2, (int) (m19373d.f9573b - j));
            System.arraycopy(m19373d.f9575d.f17527a, m19373d.m19358c(j), bArr, i - i2, min);
            i2 -= min;
            j += min;
            if (j == m19373d.f9573b) {
                m19373d = m19373d.f9576e;
            }
        }
        return m19373d;
    }

    /* renamed from: j */
    private static C2266a m19367j(C2266a c2266a, C1790f c1790f, C2268m0.C2269a c2269a, C2461b0 c2461b0) {
        int i;
        long j = c2269a.f9616b;
        c2461b0.m18620L(1);
        C2266a m19368i = m19368i(c2266a, j, c2461b0.m18611d(), 1);
        long j2 = j + 1;
        byte b = c2461b0.m18611d()[0];
        boolean z = (b & 128) != 0;
        int i2 = b & Byte.MAX_VALUE;
        C1784b c1784b = c1790f.f7756b;
        byte[] bArr = c1784b.f7733a;
        if (bArr == null) {
            c1784b.f7733a = new byte[16];
        } else {
            Arrays.fill(bArr, (byte) 0);
        }
        C2266a m19368i2 = m19368i(m19368i, j2, c1784b.f7733a, i2);
        long j3 = j2 + i2;
        if (z) {
            c2461b0.m18620L(2);
            m19368i2 = m19368i(m19368i2, j3, c2461b0.m18611d(), 2);
            j3 += 2;
            i = c2461b0.m18622J();
        } else {
            i = 1;
        }
        int[] iArr = c1784b.f7736d;
        if (iArr == null || iArr.length < i) {
            iArr = new int[i];
        }
        int[] iArr2 = iArr;
        int[] iArr3 = c1784b.f7737e;
        if (iArr3 == null || iArr3.length < i) {
            iArr3 = new int[i];
        }
        int[] iArr4 = iArr3;
        if (z) {
            int i3 = i * 6;
            c2461b0.m18620L(i3);
            m19368i2 = m19368i(m19368i2, j3, c2461b0.m18611d(), i3);
            j3 += i3;
            c2461b0.m18616P(0);
            for (int i4 = 0; i4 < i; i4++) {
                iArr2[i4] = c2461b0.m18622J();
                iArr4[i4] = c2461b0.m18624H();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = c2269a.f9615a - ((int) (j3 - c2269a.f9616b));
        }
        AbstractC1891b0.C1892a c1892a = (AbstractC1891b0.C1892a) C2500p0.m18394i(c2269a.f9617c);
        c1784b.m20845c(i, iArr2, iArr4, c1892a.f8026b, c1784b.f7733a, c1892a.f8025a, c1892a.f8027c, c1892a.f8028d);
        long j4 = c2269a.f9616b;
        int i5 = (int) (j3 - j4);
        c2269a.f9616b = j4 + i5;
        c2269a.f9615a -= i5;
        return m19368i2;
    }

    /* renamed from: k */
    private static C2266a m19366k(C2266a c2266a, C1790f c1790f, C2268m0.C2269a c2269a, C2461b0 c2461b0) {
        long j;
        ByteBuffer byteBuffer;
        if (c1790f.m20836q()) {
            c2266a = m19367j(c2266a, c1790f, c2269a, c2461b0);
        }
        if (c1790f.m20852i()) {
            c2461b0.m18620L(4);
            C2266a m19368i = m19368i(c2266a, c2269a.f9616b, c2461b0.m18611d(), 4);
            int m18624H = c2461b0.m18624H();
            c2269a.f9616b += 4;
            c2269a.f9615a -= 4;
            c1790f.m20838o(m18624H);
            c2266a = m19369h(m19368i, c2269a.f9616b, c1790f.f7757c, m18624H);
            c2269a.f9616b += m18624H;
            int i = c2269a.f9615a - m18624H;
            c2269a.f9615a = i;
            c1790f.m20833t(i);
            j = c2269a.f9616b;
            byteBuffer = c1790f.f7760f;
        } else {
            c1790f.m20838o(c2269a.f9615a);
            j = c2269a.f9616b;
            byteBuffer = c1790f.f7757c;
        }
        return m19369h(c2266a, j, byteBuffer, c2269a.f9615a);
    }

    /* renamed from: b */
    public void m19375b(long j) {
        C2266a c2266a;
        if (j == -1) {
            return;
        }
        while (true) {
            c2266a = this.f9568d;
            if (j < c2266a.f9573b) {
                break;
            }
            this.f9565a.mo11917a(c2266a.f9575d);
            this.f9568d = this.f9568d.m19360a();
        }
        if (this.f9569e.f9572a >= c2266a.f9572a) {
            return;
        }
        this.f9569e = c2266a;
    }

    /* renamed from: c */
    public void m19374c(long j) {
        this.f9571g = j;
        if (j != 0) {
            C2266a c2266a = this.f9568d;
            if (j != c2266a.f9572a) {
                while (this.f9571g > c2266a.f9573b) {
                    c2266a = c2266a.f9576e;
                }
                C2266a c2266a2 = c2266a.f9576e;
                m19376a(c2266a2);
                C2266a c2266a3 = new C2266a(c2266a.f9573b, this.f9566b);
                c2266a.f9576e = c2266a3;
                if (this.f9571g == c2266a.f9573b) {
                    c2266a = c2266a3;
                }
                this.f9570f = c2266a;
                if (this.f9569e != c2266a2) {
                    return;
                }
                this.f9569e = c2266a3;
                return;
            }
        }
        m19376a(this.f9568d);
        C2266a c2266a4 = new C2266a(this.f9571g, this.f9566b);
        this.f9568d = c2266a4;
        this.f9569e = c2266a4;
        this.f9570f = c2266a4;
    }

    /* renamed from: e */
    public long m19372e() {
        return this.f9571g;
    }

    /* renamed from: l */
    public void m19365l(C1790f c1790f, C2268m0.C2269a c2269a) {
        this.f9569e = m19366k(this.f9569e, c1790f, c2269a, this.f9567c);
    }

    /* renamed from: m */
    public void m19364m() {
        m19376a(this.f9568d);
        C2266a c2266a = new C2266a(0L, this.f9566b);
        this.f9568d = c2266a;
        this.f9569e = c2266a;
        this.f9570f = c2266a;
        this.f9571g = 0L;
        this.f9565a.mo11915c();
    }

    /* renamed from: n */
    public void m19363n() {
        this.f9569e = this.f9568d;
    }

    /* renamed from: o */
    public int m19362o(AbstractC4609k abstractC4609k, int i, boolean z) {
        int m19370g = m19370g(i);
        C2266a c2266a = this.f9570f;
        int read = abstractC4609k.read(c2266a.f9575d.f17527a, c2266a.m19358c(this.f9571g), m19370g);
        if (read != -1) {
            m19371f(read);
            return read;
        } else if (!z) {
            throw new EOFException();
        } else {
            return -1;
        }
    }

    /* renamed from: p */
    public void m19361p(C2461b0 c2461b0, int i) {
        while (i > 0) {
            int m19370g = m19370g(i);
            C2266a c2266a = this.f9570f;
            c2461b0.m18605j(c2266a.f9575d.f17527a, c2266a.m19358c(this.f9571g), m19370g);
            i -= m19370g;
            m19371f(m19370g);
        }
    }
}
