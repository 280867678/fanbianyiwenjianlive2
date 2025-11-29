package p063c.p118i.p119a.p120a.p151m2;

import com.google.android.exoplayer2.upstream.AbstractC4489f;
import com.google.android.exoplayer2.upstream.AbstractC4514k;
import com.google.android.exoplayer2.upstream.C4486e;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.p124e2.C1742b;
import p063c.p118i.p119a.p120a.p124e2.C1748f;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0;
import p063c.p118i.p119a.p120a.p151m2.C2226m0;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.m2.l0 */
/* loaded from: classes.dex */
public class C2223l0 {

    /* renamed from: a */
    private final AbstractC4489f f9531a;

    /* renamed from: b */
    private final int f9532b;

    /* renamed from: c */
    private final C2419b0 f9533c = new C2419b0(32);

    /* renamed from: d */
    private C2224a f9534d;

    /* renamed from: e */
    private C2224a f9535e;

    /* renamed from: f */
    private C2224a f9536f;

    /* renamed from: g */
    private long f9537g;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.m2.l0$a */
    /* loaded from: classes.dex */
    public static final class C2224a {

        /* renamed from: a */
        public final long f9538a;

        /* renamed from: b */
        public final long f9539b;

        /* renamed from: c */
        public boolean f9540c;

        /* renamed from: d */
        public C4486e f9541d;

        /* renamed from: e */
        public C2224a f9542e;

        public C2224a(long j, int i) {
            this.f9538a = j;
            this.f9539b = j + i;
        }

        /* renamed from: a */
        public C2224a mo8397a() {
            this.f9541d = null;
            C2224a c2224a = this.f9542e;
            this.f9542e = null;
            return c2224a;
        }

        /* renamed from: b */
        public void mo8398b(C4486e c4486e, C2224a c2224a) {
            this.f9541d = c4486e;
            this.f9542e = c2224a;
            this.f9540c = true;
        }

        /* renamed from: c */
        public int mo8399c(long j) {
            return ((int) (j - this.f9538a)) + this.f9541d.f17342b;
        }
    }

    public C2223l0(AbstractC4489f abstractC4489f) {
        this.f9531a = abstractC4489f;
        int mo15725e = abstractC4489f.mo15725e();
        this.f9532b = mo15725e;
        C2224a c2224a = new C2224a(0L, mo15725e);
        this.f9534d = c2224a;
        this.f9535e = c2224a;
        this.f9536f = c2224a;
    }

    /* renamed from: a */
    private void m10648a(C2224a c2224a) {
        if (!c2224a.f9540c) {
            return;
        }
        C2224a c2224a2 = this.f9536f;
        int i = (c2224a2.f9540c ? 1 : 0) + (((int) (c2224a2.f9538a - c2224a.f9538a)) / this.f9532b);
        C4486e[] c4486eArr = new C4486e[i];
        for (int i2 = 0; i2 < i; i2++) {
            c4486eArr[i2] = c2224a.f9541d;
            c2224a = c2224a.mo8397a();
        }
        this.f9531a.mo15724d(c4486eArr);
    }

    /* renamed from: d */
    private static C2224a m10649d(C2224a c2224a, long j) {
        while (j >= c2224a.f9539b) {
            c2224a = c2224a.f9542e;
        }
        return c2224a;
    }

    /* renamed from: f */
    private void m10650f(int i) {
        long j = this.f9537g + i;
        this.f9537g = j;
        C2224a c2224a = this.f9536f;
        if (j == c2224a.f9539b) {
            this.f9536f = c2224a.f9542e;
        }
    }

    /* renamed from: g */
    private int m10651g(int i) {
        C2224a c2224a = this.f9536f;
        if (!c2224a.f9540c) {
            c2224a.mo8398b(this.f9531a.mo15722b(), new C2224a(this.f9536f.f9539b, this.f9532b));
        }
        return Math.min(i, (int) (this.f9536f.f9539b - this.f9537g));
    }

    /* renamed from: h */
    private static C2224a m10652h(C2224a c2224a, long j, ByteBuffer byteBuffer, int i) {
        C2224a m10649d = m10649d(c2224a, j);
        while (i > 0) {
            int min = Math.min(i, (int) (m10649d.f9539b - j));
            byteBuffer.put(m10649d.f9541d.f17341a, m10649d.mo8399c(j), min);
            i -= min;
            j += min;
            if (j == m10649d.f9539b) {
                m10649d = m10649d.f9542e;
            }
        }
        return m10649d;
    }

    /* renamed from: i */
    private static C2224a m10653i(C2224a c2224a, long j, byte[] bArr, int i) {
        C2224a m10649d = m10649d(c2224a, j);
        int i2 = i;
        while (i2 > 0) {
            int min = Math.min(i2, (int) (m10649d.f9539b - j));
            System.arraycopy(m10649d.f9541d.f17341a, m10649d.mo8399c(j), bArr, i - i2, min);
            i2 -= min;
            j += min;
            if (j == m10649d.f9539b) {
                m10649d = m10649d.f9542e;
            }
        }
        return m10649d;
    }

    /* renamed from: j */
    private static C2224a m10654j(C2224a c2224a, C1748f c1748f, C2226m0.C2227a c2227a, C2419b0 c2419b0) {
        int i;
        long j = c2227a.f9582b;
        c2419b0.mo8861L(1);
        C2224a m10653i = m10653i(c2224a, j, c2419b0.mo8870d(), 1);
        long j2 = j + 1;
        byte b = c2419b0.mo8870d()[0];
        boolean z = (b & 128) != 0;
        int i2 = b & Byte.MAX_VALUE;
        C1742b c1742b = c1748f.f7722b;
        byte[] bArr = c1742b.f7699a;
        if (bArr == null) {
            c1742b.f7699a = new byte[16];
        } else {
            Arrays.fill(bArr, (byte) 0);
        }
        C2224a m10653i2 = m10653i(m10653i, j2, c1742b.f7699a, i2);
        long j3 = j2 + i2;
        if (z) {
            c2419b0.mo8861L(2);
            m10653i2 = m10653i(m10653i2, j3, c2419b0.mo8870d(), 2);
            j3 += 2;
            i = c2419b0.mo8859J();
        } else {
            i = 1;
        }
        int[] iArr = c1742b.f7702d;
        if (iArr == null || iArr.length < i) {
            iArr = new int[i];
        }
        int[] iArr2 = iArr;
        int[] iArr3 = c1742b.f7703e;
        if (iArr3 == null || iArr3.length < i) {
            iArr3 = new int[i];
        }
        int[] iArr4 = iArr3;
        if (z) {
            int i3 = i * 6;
            c2419b0.mo8861L(i3);
            m10653i2 = m10653i(m10653i2, j3, c2419b0.mo8870d(), i3);
            j3 += i3;
            c2419b0.mo8865P(0);
            for (int i4 = 0; i4 < i; i4++) {
                iArr2[i4] = c2419b0.mo8859J();
                iArr4[i4] = c2419b0.mo8857H();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = c2227a.f9581a - ((int) (j3 - c2227a.f9582b));
        }
        AbstractC1849b0.C1850a c1850a = (AbstractC1849b0.C1850a) C2458p0.m11962i(c2227a.f9583c);
        c1742b.mo7387c(i, iArr2, iArr4, c1850a.f7992b, c1742b.f7699a, c1850a.f7991a, c1850a.f7993c, c1850a.f7994d);
        long j4 = c2227a.f9582b;
        int i5 = (int) (j3 - j4);
        c2227a.f9582b = j4 + i5;
        c2227a.f9581a -= i5;
        return m10653i2;
    }

    /* renamed from: k */
    private static C2224a m10655k(C2224a c2224a, C1748f c1748f, C2226m0.C2227a c2227a, C2419b0 c2419b0) {
        long j;
        ByteBuffer byteBuffer;
        if (c1748f.mo7397q()) {
            c2224a = m10654j(c2224a, c1748f, c2227a, c2419b0);
        }
        if (c1748f.mo7380i()) {
            c2419b0.mo8861L(4);
            C2224a m10653i = m10653i(c2224a, c2227a.f9582b, c2419b0.mo8870d(), 4);
            int mo8857H = c2419b0.mo8857H();
            c2227a.f9582b += 4;
            c2227a.f9581a -= 4;
            c1748f.mo7395o(mo8857H);
            c2224a = m10652h(m10653i, c2227a.f9582b, c1748f.f7723c, mo8857H);
            c2227a.f9582b += mo8857H;
            int i = c2227a.f9581a - mo8857H;
            c2227a.f9581a = i;
            c1748f.mo7399t(i);
            j = c2227a.f9582b;
            byteBuffer = c1748f.f7726f;
        } else {
            c1748f.mo7395o(c2227a.f9581a);
            j = c2227a.f9582b;
            byteBuffer = c1748f.f7723c;
        }
        return m10652h(c2224a, j, byteBuffer, c2227a.f9581a);
    }

    /* renamed from: b */
    public void mo8389b(long j) {
        C2224a c2224a;
        if (j == -1) {
            return;
        }
        while (true) {
            c2224a = this.f9534d;
            if (j < c2224a.f9539b) {
                break;
            }
            this.f9531a.mo15721a(c2224a.f9541d);
            this.f9534d = this.f9534d.mo8397a();
        }
        if (this.f9535e.f9538a >= c2224a.f9538a) {
            return;
        }
        this.f9535e = c2224a;
    }

    /* renamed from: c */
    public void mo8390c(long j) {
        this.f9537g = j;
        if (j != 0) {
            C2224a c2224a = this.f9534d;
            if (j != c2224a.f9538a) {
                while (this.f9537g > c2224a.f9539b) {
                    c2224a = c2224a.f9542e;
                }
                C2224a c2224a2 = c2224a.f9542e;
                m10648a(c2224a2);
                C2224a c2224a3 = new C2224a(c2224a.f9539b, this.f9532b);
                c2224a.f9542e = c2224a3;
                if (this.f9537g == c2224a.f9539b) {
                    c2224a = c2224a3;
                }
                this.f9536f = c2224a;
                if (this.f9535e != c2224a2) {
                    return;
                }
                this.f9535e = c2224a3;
                return;
            }
        }
        m10648a(this.f9534d);
        C2224a c2224a4 = new C2224a(this.f9537g, this.f9532b);
        this.f9534d = c2224a4;
        this.f9535e = c2224a4;
        this.f9536f = c2224a4;
    }

    /* renamed from: e */
    public long mo8391e() {
        return this.f9537g;
    }

    /* renamed from: l */
    public void mo8392l(C1748f c1748f, C2226m0.C2227a c2227a) {
        this.f9535e = m10655k(this.f9535e, c1748f, c2227a, this.f9533c);
    }

    /* renamed from: m */
    public void mo8393m() {
        m10648a(this.f9534d);
        C2224a c2224a = new C2224a(0L, this.f9532b);
        this.f9534d = c2224a;
        this.f9535e = c2224a;
        this.f9536f = c2224a;
        this.f9537g = 0L;
        this.f9531a.mo15723c();
    }

    /* renamed from: n */
    public void mo8394n() {
        this.f9535e = this.f9534d;
    }

    /* renamed from: o */
    public int mo8395o(AbstractC4514k abstractC4514k, int i, boolean z) {
        int m10651g = m10651g(i);
        C2224a c2224a = this.f9536f;
        int read = abstractC4514k.read(c2224a.f9541d.f17341a, c2224a.mo8399c(this.f9537g), m10651g);
        if (read != -1) {
            m10650f(read);
            return read;
        } else if (!z) {
            throw new EOFException();
        } else {
            return -1;
        }
    }

    /* renamed from: p */
    public void mo8396p(C2419b0 c2419b0, int i) {
        while (i > 0) {
            int m10651g = m10651g(i);
            C2224a c2224a = this.f9536f;
            c2419b0.mo8876j(c2224a.f9541d.f17341a, c2224a.mo8399c(this.f9537g), m10651g);
            i -= m10651g;
            m10650f(m10651g);
        }
    }
}
