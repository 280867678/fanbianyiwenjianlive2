package p063c.p118i.p119a.p120a.p151m2;

import com.google.android.exoplayer2.upstream.AbstractC4511f;
import com.google.android.exoplayer2.upstream.AbstractC4536k;
import com.google.android.exoplayer2.upstream.C4508e;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.p124e2.C1760b;
import p063c.p118i.p119a.p120a.p124e2.C1766f;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0;
import p063c.p118i.p119a.p120a.p151m2.C2244m0;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.m2.l0 */
/* loaded from: classes.dex */
public class C2241l0 {

    /* renamed from: a */
    private final AbstractC4511f f9537a;

    /* renamed from: b */
    private final int f9538b;

    /* renamed from: c */
    private final C2437b0 f9539c = new C2437b0(32);

    /* renamed from: d */
    private C2242a f9540d;

    /* renamed from: e */
    private C2242a f9541e;

    /* renamed from: f */
    private C2242a f9542f;

    /* renamed from: g */
    private long f9543g;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.m2.l0$a */
    /* loaded from: classes.dex */
    public static final class C2242a {

        /* renamed from: a */
        public final long f9544a;

        /* renamed from: b */
        public final long f9545b;

        /* renamed from: c */
        public boolean f9546c;

        /* renamed from: d */
        public C4508e f9547d;

        /* renamed from: e */
        public C2242a f9548e;

        public C2242a(long j, int i) {
            this.f9544a = j;
            this.f9545b = j + i;
        }

        /* renamed from: a */
        public C2242a m18353a() {
            this.f9547d = null;
            C2242a c2242a = this.f9548e;
            this.f9548e = null;
            return c2242a;
        }

        /* renamed from: b */
        public void m18352b(C4508e c4508e, C2242a c2242a) {
            this.f9547d = c4508e;
            this.f9548e = c2242a;
            this.f9546c = true;
        }

        /* renamed from: c */
        public int m18351c(long j) {
            return ((int) (j - this.f9544a)) + this.f9547d.f17355b;
        }
    }

    public C2241l0(AbstractC4511f abstractC4511f) {
        this.f9537a = abstractC4511f;
        int mo11003e = abstractC4511f.mo11003e();
        this.f9538b = mo11003e;
        C2242a c2242a = new C2242a(0L, mo11003e);
        this.f9540d = c2242a;
        this.f9541e = c2242a;
        this.f9542f = c2242a;
    }

    /* renamed from: a */
    private void m18369a(C2242a c2242a) {
        if (!c2242a.f9546c) {
            return;
        }
        C2242a c2242a2 = this.f9542f;
        int i = (c2242a2.f9546c ? 1 : 0) + (((int) (c2242a2.f9544a - c2242a.f9544a)) / this.f9538b);
        C4508e[] c4508eArr = new C4508e[i];
        for (int i2 = 0; i2 < i; i2++) {
            c4508eArr[i2] = c2242a.f9547d;
            c2242a = c2242a.m18353a();
        }
        this.f9537a.mo11004d(c4508eArr);
    }

    /* renamed from: d */
    private static C2242a m18366d(C2242a c2242a, long j) {
        while (j >= c2242a.f9545b) {
            c2242a = c2242a.f9548e;
        }
        return c2242a;
    }

    /* renamed from: f */
    private void m18364f(int i) {
        long j = this.f9543g + i;
        this.f9543g = j;
        C2242a c2242a = this.f9542f;
        if (j == c2242a.f9545b) {
            this.f9542f = c2242a.f9548e;
        }
    }

    /* renamed from: g */
    private int m18363g(int i) {
        C2242a c2242a = this.f9542f;
        if (!c2242a.f9546c) {
            c2242a.m18352b(this.f9537a.mo11006b(), new C2242a(this.f9542f.f9545b, this.f9538b));
        }
        return Math.min(i, (int) (this.f9542f.f9545b - this.f9543g));
    }

    /* renamed from: h */
    private static C2242a m18362h(C2242a c2242a, long j, ByteBuffer byteBuffer, int i) {
        C2242a m18366d = m18366d(c2242a, j);
        while (i > 0) {
            int min = Math.min(i, (int) (m18366d.f9545b - j));
            byteBuffer.put(m18366d.f9547d.f17354a, m18366d.m18351c(j), min);
            i -= min;
            j += min;
            if (j == m18366d.f9545b) {
                m18366d = m18366d.f9548e;
            }
        }
        return m18366d;
    }

    /* renamed from: i */
    private static C2242a m18361i(C2242a c2242a, long j, byte[] bArr, int i) {
        C2242a m18366d = m18366d(c2242a, j);
        int i2 = i;
        while (i2 > 0) {
            int min = Math.min(i2, (int) (m18366d.f9545b - j));
            System.arraycopy(m18366d.f9547d.f17354a, m18366d.m18351c(j), bArr, i - i2, min);
            i2 -= min;
            j += min;
            if (j == m18366d.f9545b) {
                m18366d = m18366d.f9548e;
            }
        }
        return m18366d;
    }

    /* renamed from: j */
    private static C2242a m18360j(C2242a c2242a, C1766f c1766f, C2244m0.C2245a c2245a, C2437b0 c2437b0) {
        int i;
        long j = c2245a.f9588b;
        c2437b0.m17613L(1);
        C2242a m18361i = m18361i(c2242a, j, c2437b0.m17604d(), 1);
        long j2 = j + 1;
        byte b = c2437b0.m17604d()[0];
        boolean z = (b & 128) != 0;
        int i2 = b & Byte.MAX_VALUE;
        C1760b c1760b = c1766f.f7728b;
        byte[] bArr = c1760b.f7705a;
        if (bArr == null) {
            c1760b.f7705a = new byte[16];
        } else {
            Arrays.fill(bArr, (byte) 0);
        }
        C2242a m18361i2 = m18361i(m18361i, j2, c1760b.f7705a, i2);
        long j3 = j2 + i2;
        if (z) {
            c2437b0.m17613L(2);
            m18361i2 = m18361i(m18361i2, j3, c2437b0.m17604d(), 2);
            j3 += 2;
            i = c2437b0.m17615J();
        } else {
            i = 1;
        }
        int[] iArr = c1760b.f7708d;
        if (iArr == null || iArr.length < i) {
            iArr = new int[i];
        }
        int[] iArr2 = iArr;
        int[] iArr3 = c1760b.f7709e;
        if (iArr3 == null || iArr3.length < i) {
            iArr3 = new int[i];
        }
        int[] iArr4 = iArr3;
        if (z) {
            int i3 = i * 6;
            c2437b0.m17613L(i3);
            m18361i2 = m18361i(m18361i2, j3, c2437b0.m17604d(), i3);
            j3 += i3;
            c2437b0.m17609P(0);
            for (int i4 = 0; i4 < i; i4++) {
                iArr2[i4] = c2437b0.m17615J();
                iArr4[i4] = c2437b0.m17617H();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = c2245a.f9587a - ((int) (j3 - c2245a.f9588b));
        }
        AbstractC1867b0.C1868a c1868a = (AbstractC1867b0.C1868a) C2476p0.m17387i(c2245a.f9589c);
        c1760b.m19838c(i, iArr2, iArr4, c1868a.f7998b, c1760b.f7705a, c1868a.f7997a, c1868a.f7999c, c1868a.f8000d);
        long j4 = c2245a.f9588b;
        int i5 = (int) (j3 - j4);
        c2245a.f9588b = j4 + i5;
        c2245a.f9587a -= i5;
        return m18361i2;
    }

    /* renamed from: k */
    private static C2242a m18359k(C2242a c2242a, C1766f c1766f, C2244m0.C2245a c2245a, C2437b0 c2437b0) {
        long j;
        ByteBuffer byteBuffer;
        if (c1766f.m19829q()) {
            c2242a = m18360j(c2242a, c1766f, c2245a, c2437b0);
        }
        if (c1766f.m19845i()) {
            c2437b0.m17613L(4);
            C2242a m18361i = m18361i(c2242a, c2245a.f9588b, c2437b0.m17604d(), 4);
            int m17617H = c2437b0.m17617H();
            c2245a.f9588b += 4;
            c2245a.f9587a -= 4;
            c1766f.m19831o(m17617H);
            c2242a = m18362h(m18361i, c2245a.f9588b, c1766f.f7729c, m17617H);
            c2245a.f9588b += m17617H;
            int i = c2245a.f9587a - m17617H;
            c2245a.f9587a = i;
            c1766f.m19826t(i);
            j = c2245a.f9588b;
            byteBuffer = c1766f.f7732f;
        } else {
            c1766f.m19831o(c2245a.f9587a);
            j = c2245a.f9588b;
            byteBuffer = c1766f.f7729c;
        }
        return m18362h(c2242a, j, byteBuffer, c2245a.f9587a);
    }

    /* renamed from: b */
    public void m18368b(long j) {
        C2242a c2242a;
        if (j == -1) {
            return;
        }
        while (true) {
            c2242a = this.f9540d;
            if (j < c2242a.f9545b) {
                break;
            }
            this.f9537a.mo11007a(c2242a.f9547d);
            this.f9540d = this.f9540d.m18353a();
        }
        if (this.f9541e.f9544a >= c2242a.f9544a) {
            return;
        }
        this.f9541e = c2242a;
    }

    /* renamed from: c */
    public void m18367c(long j) {
        this.f9543g = j;
        if (j != 0) {
            C2242a c2242a = this.f9540d;
            if (j != c2242a.f9544a) {
                while (this.f9543g > c2242a.f9545b) {
                    c2242a = c2242a.f9548e;
                }
                C2242a c2242a2 = c2242a.f9548e;
                m18369a(c2242a2);
                C2242a c2242a3 = new C2242a(c2242a.f9545b, this.f9538b);
                c2242a.f9548e = c2242a3;
                if (this.f9543g == c2242a.f9545b) {
                    c2242a = c2242a3;
                }
                this.f9542f = c2242a;
                if (this.f9541e != c2242a2) {
                    return;
                }
                this.f9541e = c2242a3;
                return;
            }
        }
        m18369a(this.f9540d);
        C2242a c2242a4 = new C2242a(this.f9543g, this.f9538b);
        this.f9540d = c2242a4;
        this.f9541e = c2242a4;
        this.f9542f = c2242a4;
    }

    /* renamed from: e */
    public long m18365e() {
        return this.f9543g;
    }

    /* renamed from: l */
    public void m18358l(C1766f c1766f, C2244m0.C2245a c2245a) {
        this.f9541e = m18359k(this.f9541e, c1766f, c2245a, this.f9539c);
    }

    /* renamed from: m */
    public void m18357m() {
        m18369a(this.f9540d);
        C2242a c2242a = new C2242a(0L, this.f9538b);
        this.f9540d = c2242a;
        this.f9541e = c2242a;
        this.f9542f = c2242a;
        this.f9543g = 0L;
        this.f9537a.mo11005c();
    }

    /* renamed from: n */
    public void m18356n() {
        this.f9541e = this.f9540d;
    }

    /* renamed from: o */
    public int m18355o(AbstractC4536k abstractC4536k, int i, boolean z) {
        int m18363g = m18363g(i);
        C2242a c2242a = this.f9542f;
        int read = abstractC4536k.read(c2242a.f9547d.f17354a, c2242a.m18351c(this.f9543g), m18363g);
        if (read != -1) {
            m18364f(read);
            return read;
        } else if (!z) {
            throw new EOFException();
        } else {
            return -1;
        }
    }

    /* renamed from: p */
    public void m18354p(C2437b0 c2437b0, int i) {
        while (i > 0) {
            int m18363g = m18363g(i);
            C2242a c2242a = this.f9542f;
            c2437b0.m17598j(c2242a.f9547d.f17354a, c2242a.m18351c(this.f9543g), m18363g);
            i -= m18363g;
            m18364f(m18363g);
        }
    }
}
