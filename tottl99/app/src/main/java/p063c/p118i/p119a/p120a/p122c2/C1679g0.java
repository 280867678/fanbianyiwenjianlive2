package p063c.p118i.p119a.p120a.p122c2;

import java.nio.ByteBuffer;
import p063c.p118i.p119a.p120a.p122c2.AbstractC1701q;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.c2.g0 */
/* loaded from: classes.dex */
public final class C1679g0 extends AbstractC1717x {

    /* renamed from: i */
    private final long f7417i;

    /* renamed from: j */
    private final long f7418j;

    /* renamed from: k */
    private final short f7419k;

    /* renamed from: l */
    private int f7420l;

    /* renamed from: m */
    private boolean f7421m;

    /* renamed from: n */
    private byte[] f7422n;

    /* renamed from: o */
    private byte[] f7423o;

    /* renamed from: p */
    private int f7424p;

    /* renamed from: q */
    private int f7425q;

    /* renamed from: r */
    private int f7426r;

    /* renamed from: s */
    private boolean f7427s;

    /* renamed from: t */
    private long f7428t;

    public C1679g0() {
        this(150000L, 20000L, (short) 1024);
    }

    public C1679g0(long j, long j2, short s) {
        C2427f.m11762a(j2 <= j);
        this.f7417i = j;
        this.f7418j = j2;
        this.f7419k = s;
        byte[] bArr = C2458p0.f10471f;
        this.f7422n = bArr;
        this.f7423o = bArr;
    }

    /* renamed from: m */
    private int m8063m(long j) {
        return (int) ((j * this.f7577b.f7519b) / 1000000);
    }

    /* renamed from: n */
    private int m8064n(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        while (true) {
            limit -= 2;
            if (limit >= byteBuffer.position()) {
                if (Math.abs((int) byteBuffer.getShort(limit)) > this.f7419k) {
                    int i = this.f7420l;
                    return ((limit / i) * i) + i;
                }
            } else {
                return byteBuffer.position();
            }
        }
    }

    /* renamed from: o */
    private int m8065o(ByteBuffer byteBuffer) {
        for (int position = byteBuffer.position(); position < byteBuffer.limit(); position += 2) {
            if (Math.abs((int) byteBuffer.getShort(position)) > this.f7419k) {
                int i = this.f7420l;
                return i * (position / i);
            }
        }
        return byteBuffer.limit();
    }

    /* renamed from: q */
    private void m8066q(ByteBuffer byteBuffer) {
        int remaining = byteBuffer.remaining();
        mo7311l(remaining).put(byteBuffer).flip();
        if (remaining > 0) {
            this.f7427s = true;
        }
    }

    /* renamed from: r */
    private void m8067r(byte[] bArr, int i) {
        mo7311l(i).put(bArr, 0, i).flip();
        if (i > 0) {
            this.f7427s = true;
        }
    }

    /* renamed from: s */
    private void m8068s(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        int m8065o = m8065o(byteBuffer);
        int position = m8065o - byteBuffer.position();
        byte[] bArr = this.f7422n;
        int length = bArr.length;
        int i = this.f7425q;
        int i2 = length - i;
        if (m8065o < limit && position < i2) {
            m8067r(bArr, i);
            this.f7425q = 0;
            this.f7424p = 0;
            return;
        }
        int min = Math.min(position, i2);
        byteBuffer.limit(byteBuffer.position() + min);
        byteBuffer.get(this.f7422n, this.f7425q, min);
        int i3 = this.f7425q + min;
        this.f7425q = i3;
        byte[] bArr2 = this.f7422n;
        if (i3 == bArr2.length) {
            if (this.f7427s) {
                m8067r(bArr2, this.f7426r);
                this.f7428t += (this.f7425q - (this.f7426r * 2)) / this.f7420l;
            } else {
                this.f7428t += (i3 - this.f7426r) / this.f7420l;
            }
            m8071w(byteBuffer, this.f7422n, this.f7425q);
            this.f7425q = 0;
            this.f7424p = 2;
        }
        byteBuffer.limit(limit);
    }

    /* renamed from: t */
    private void m8069t(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        byteBuffer.limit(Math.min(limit, byteBuffer.position() + this.f7422n.length));
        int m8064n = m8064n(byteBuffer);
        if (m8064n == byteBuffer.position()) {
            this.f7424p = 1;
        } else {
            byteBuffer.limit(m8064n);
            m8066q(byteBuffer);
        }
        byteBuffer.limit(limit);
    }

    /* renamed from: u */
    private void m8070u(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        int m8065o = m8065o(byteBuffer);
        byteBuffer.limit(m8065o);
        this.f7428t += byteBuffer.remaining() / this.f7420l;
        m8071w(byteBuffer, this.f7423o, this.f7426r);
        if (m8065o < limit) {
            m8067r(this.f7423o, this.f7426r);
            this.f7424p = 0;
            byteBuffer.limit(limit);
        }
    }

    /* renamed from: w */
    private void m8071w(ByteBuffer byteBuffer, byte[] bArr, int i) {
        int min = Math.min(byteBuffer.remaining(), this.f7426r);
        int i2 = this.f7426r - min;
        System.arraycopy(bArr, i - i2, this.f7423o, 0, i2);
        byteBuffer.position(byteBuffer.limit() - min);
        byteBuffer.get(this.f7423o, i2, min);
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1701q
    /* renamed from: c */
    public void mo7153c(ByteBuffer byteBuffer) {
        while (byteBuffer.hasRemaining() && !mo7310g()) {
            int i = this.f7424p;
            if (i == 0) {
                m8069t(byteBuffer);
            } else if (i == 1) {
                m8068s(byteBuffer);
            } else if (i != 2) {
                throw new IllegalStateException();
            } else {
                m8070u(byteBuffer);
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1717x, p063c.p118i.p119a.p120a.p122c2.AbstractC1701q
    /* renamed from: f */
    public boolean mo7199f() {
        return this.f7421m;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1717x
    /* renamed from: h */
    public AbstractC1701q.C1702a mo7154h(AbstractC1701q.C1702a c1702a) {
        if (c1702a.f7521d == 2) {
            return this.f7421m ? c1702a : AbstractC1701q.C1702a.f7518a;
        }
        throw new AbstractC1701q.C1703b(c1702a);
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1717x
    /* renamed from: i */
    protected void mo7200i() {
        if (this.f7421m) {
            this.f7420l = this.f7577b.f7522e;
            int m8063m = m8063m(this.f7417i) * this.f7420l;
            if (this.f7422n.length != m8063m) {
                this.f7422n = new byte[m8063m];
            }
            int m8063m2 = m8063m(this.f7418j) * this.f7420l;
            this.f7426r = m8063m2;
            if (this.f7423o.length != m8063m2) {
                this.f7423o = new byte[m8063m2];
            }
        }
        this.f7424p = 0;
        this.f7428t = 0L;
        this.f7425q = 0;
        this.f7427s = false;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1717x
    /* renamed from: j */
    protected void mo7201j() {
        int i = this.f7425q;
        if (i > 0) {
            m8067r(this.f7422n, i);
        }
        if (!this.f7427s) {
            this.f7428t += this.f7426r / this.f7420l;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1717x
    /* renamed from: k */
    protected void mo7202k() {
        this.f7421m = false;
        this.f7426r = 0;
        byte[] bArr = C2458p0.f10471f;
        this.f7422n = bArr;
        this.f7423o = bArr;
    }

    /* renamed from: p */
    public long mo7203p() {
        return this.f7428t;
    }

    /* renamed from: v */
    public void mo7204v(boolean z) {
        this.f7421m = z;
    }
}
