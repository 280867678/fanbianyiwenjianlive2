package p063c.p120j.p121a.p122a.p124c2;

import java.nio.ByteBuffer;
import p063c.p120j.p121a.p122a.p124c2.AbstractC1743q;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.c2.g0 */
/* loaded from: classes.dex */
public final class C1721g0 extends AbstractC1759x {

    /* renamed from: i */
    private final long f7451i;

    /* renamed from: j */
    private final long f7452j;

    /* renamed from: k */
    private final short f7453k;

    /* renamed from: l */
    private int f7454l;

    /* renamed from: m */
    private boolean f7455m;

    /* renamed from: n */
    private byte[] f7456n;

    /* renamed from: o */
    private byte[] f7457o;

    /* renamed from: p */
    private int f7458p;

    /* renamed from: q */
    private int f7459q;

    /* renamed from: r */
    private int f7460r;

    /* renamed from: s */
    private boolean f7461s;

    /* renamed from: t */
    private long f7462t;

    public C1721g0() {
        this(150000L, 20000L, (short) 1024);
    }

    public C1721g0(long j, long j2, short s) {
        C2469f.m18571a(j2 <= j);
        this.f7451i = j;
        this.f7452j = j2;
        this.f7453k = s;
        byte[] bArr = C2500p0.f10505f;
        this.f7456n = bArr;
        this.f7457o = bArr;
    }

    /* renamed from: m */
    private int m21159m(long j) {
        return (int) ((j * this.f7611b.f7553b) / 1000000);
    }

    /* renamed from: n */
    private int m21158n(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        while (true) {
            limit -= 2;
            if (limit >= byteBuffer.position()) {
                if (Math.abs((int) byteBuffer.getShort(limit)) > this.f7453k) {
                    int i = this.f7454l;
                    return ((limit / i) * i) + i;
                }
            } else {
                return byteBuffer.position();
            }
        }
    }

    /* renamed from: o */
    private int m21157o(ByteBuffer byteBuffer) {
        for (int position = byteBuffer.position(); position < byteBuffer.limit(); position += 2) {
            if (Math.abs((int) byteBuffer.getShort(position)) > this.f7453k) {
                int i = this.f7454l;
                return i * (position / i);
            }
        }
        return byteBuffer.limit();
    }

    /* renamed from: q */
    private void m21155q(ByteBuffer byteBuffer) {
        int remaining = byteBuffer.remaining();
        m21008l(remaining).put(byteBuffer).flip();
        if (remaining > 0) {
            this.f7461s = true;
        }
    }

    /* renamed from: r */
    private void m21154r(byte[] bArr, int i) {
        m21008l(i).put(bArr, 0, i).flip();
        if (i > 0) {
            this.f7461s = true;
        }
    }

    /* renamed from: s */
    private void m21153s(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        int m21157o = m21157o(byteBuffer);
        int position = m21157o - byteBuffer.position();
        byte[] bArr = this.f7456n;
        int length = bArr.length;
        int i = this.f7459q;
        int i2 = length - i;
        if (m21157o < limit && position < i2) {
            m21154r(bArr, i);
            this.f7459q = 0;
            this.f7458p = 0;
            return;
        }
        int min = Math.min(position, i2);
        byteBuffer.limit(byteBuffer.position() + min);
        byteBuffer.get(this.f7456n, this.f7459q, min);
        int i3 = this.f7459q + min;
        this.f7459q = i3;
        byte[] bArr2 = this.f7456n;
        if (i3 == bArr2.length) {
            if (this.f7461s) {
                m21154r(bArr2, this.f7460r);
                this.f7462t += (this.f7459q - (this.f7460r * 2)) / this.f7454l;
            } else {
                this.f7462t += (i3 - this.f7460r) / this.f7454l;
            }
            m21149w(byteBuffer, this.f7456n, this.f7459q);
            this.f7459q = 0;
            this.f7458p = 2;
        }
        byteBuffer.limit(limit);
    }

    /* renamed from: t */
    private void m21152t(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        byteBuffer.limit(Math.min(limit, byteBuffer.position() + this.f7456n.length));
        int m21158n = m21158n(byteBuffer);
        if (m21158n == byteBuffer.position()) {
            this.f7458p = 1;
        } else {
            byteBuffer.limit(m21158n);
            m21155q(byteBuffer);
        }
        byteBuffer.limit(limit);
    }

    /* renamed from: u */
    private void m21151u(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        int m21157o = m21157o(byteBuffer);
        byteBuffer.limit(m21157o);
        this.f7462t += byteBuffer.remaining() / this.f7454l;
        m21149w(byteBuffer, this.f7457o, this.f7460r);
        if (m21157o < limit) {
            m21154r(this.f7457o, this.f7460r);
            this.f7458p = 0;
            byteBuffer.limit(limit);
        }
    }

    /* renamed from: w */
    private void m21149w(ByteBuffer byteBuffer, byte[] bArr, int i) {
        int min = Math.min(byteBuffer.remaining(), this.f7460r);
        int i2 = this.f7460r - min;
        System.arraycopy(bArr, i - i2, this.f7457o, 0, i2);
        byteBuffer.position(byteBuffer.limit() - min);
        byteBuffer.get(this.f7457o, i2, min);
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1743q
    /* renamed from: c */
    public void mo21007c(ByteBuffer byteBuffer) {
        while (byteBuffer.hasRemaining() && !m21010g()) {
            int i = this.f7458p;
            if (i == 0) {
                m21152t(byteBuffer);
            } else if (i == 1) {
                m21153s(byteBuffer);
            } else if (i != 2) {
                throw new IllegalStateException();
            } else {
                m21151u(byteBuffer);
            }
        }
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1759x, p063c.p120j.p121a.p122a.p124c2.AbstractC1743q
    /* renamed from: f */
    public boolean mo21011f() {
        return this.f7455m;
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1759x
    /* renamed from: h */
    public AbstractC1743q.C1744a mo21006h(AbstractC1743q.C1744a c1744a) {
        if (c1744a.f7555d == 2) {
            return this.f7455m ? c1744a : AbstractC1743q.C1744a.f7552a;
        }
        throw new AbstractC1743q.C1745b(c1744a);
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1759x
    /* renamed from: i */
    protected void mo21005i() {
        if (this.f7455m) {
            this.f7454l = this.f7611b.f7556e;
            int m21159m = m21159m(this.f7451i) * this.f7454l;
            if (this.f7456n.length != m21159m) {
                this.f7456n = new byte[m21159m];
            }
            int m21159m2 = m21159m(this.f7452j) * this.f7454l;
            this.f7460r = m21159m2;
            if (this.f7457o.length != m21159m2) {
                this.f7457o = new byte[m21159m2];
            }
        }
        this.f7458p = 0;
        this.f7462t = 0L;
        this.f7459q = 0;
        this.f7461s = false;
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1759x
    /* renamed from: j */
    protected void mo21009j() {
        int i = this.f7459q;
        if (i > 0) {
            m21154r(this.f7456n, i);
        }
        if (!this.f7461s) {
            this.f7462t += this.f7460r / this.f7454l;
        }
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1759x
    /* renamed from: k */
    protected void mo21004k() {
        this.f7455m = false;
        this.f7460r = 0;
        byte[] bArr = C2500p0.f10505f;
        this.f7456n = bArr;
        this.f7457o = bArr;
    }

    /* renamed from: p */
    public long m21156p() {
        return this.f7462t;
    }

    /* renamed from: v */
    public void m21150v(boolean z) {
        this.f7455m = z;
    }
}
