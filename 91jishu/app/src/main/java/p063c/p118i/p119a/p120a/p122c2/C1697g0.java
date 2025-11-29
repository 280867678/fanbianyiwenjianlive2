package p063c.p118i.p119a.p120a.p122c2;

import java.nio.ByteBuffer;
import p063c.p118i.p119a.p120a.p122c2.AbstractC1719q;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.c2.g0 */
/* loaded from: classes.dex */
public final class C1697g0 extends AbstractC1735x {

    /* renamed from: i */
    private final long f7423i;

    /* renamed from: j */
    private final long f7424j;

    /* renamed from: k */
    private final short f7425k;

    /* renamed from: l */
    private int f7426l;

    /* renamed from: m */
    private boolean f7427m;

    /* renamed from: n */
    private byte[] f7428n;

    /* renamed from: o */
    private byte[] f7429o;

    /* renamed from: p */
    private int f7430p;

    /* renamed from: q */
    private int f7431q;

    /* renamed from: r */
    private int f7432r;

    /* renamed from: s */
    private boolean f7433s;

    /* renamed from: t */
    private long f7434t;

    public C1697g0() {
        this(150000L, 20000L, (short) 1024);
    }

    public C1697g0(long j, long j2, short s) {
        C2445f.m17564a(j2 <= j);
        this.f7423i = j;
        this.f7424j = j2;
        this.f7425k = s;
        byte[] bArr = C2476p0.f10477f;
        this.f7428n = bArr;
        this.f7429o = bArr;
    }

    /* renamed from: m */
    private int m20152m(long j) {
        return (int) ((j * this.f7583b.f7525b) / 1000000);
    }

    /* renamed from: n */
    private int m20151n(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        while (true) {
            limit -= 2;
            if (limit >= byteBuffer.position()) {
                if (Math.abs((int) byteBuffer.getShort(limit)) > this.f7425k) {
                    int i = this.f7426l;
                    return ((limit / i) * i) + i;
                }
            } else {
                return byteBuffer.position();
            }
        }
    }

    /* renamed from: o */
    private int m20150o(ByteBuffer byteBuffer) {
        for (int position = byteBuffer.position(); position < byteBuffer.limit(); position += 2) {
            if (Math.abs((int) byteBuffer.getShort(position)) > this.f7425k) {
                int i = this.f7426l;
                return i * (position / i);
            }
        }
        return byteBuffer.limit();
    }

    /* renamed from: q */
    private void m20148q(ByteBuffer byteBuffer) {
        int remaining = byteBuffer.remaining();
        m20001l(remaining).put(byteBuffer).flip();
        if (remaining > 0) {
            this.f7433s = true;
        }
    }

    /* renamed from: r */
    private void m20147r(byte[] bArr, int i) {
        m20001l(i).put(bArr, 0, i).flip();
        if (i > 0) {
            this.f7433s = true;
        }
    }

    /* renamed from: s */
    private void m20146s(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        int m20150o = m20150o(byteBuffer);
        int position = m20150o - byteBuffer.position();
        byte[] bArr = this.f7428n;
        int length = bArr.length;
        int i = this.f7431q;
        int i2 = length - i;
        if (m20150o < limit && position < i2) {
            m20147r(bArr, i);
            this.f7431q = 0;
            this.f7430p = 0;
            return;
        }
        int min = Math.min(position, i2);
        byteBuffer.limit(byteBuffer.position() + min);
        byteBuffer.get(this.f7428n, this.f7431q, min);
        int i3 = this.f7431q + min;
        this.f7431q = i3;
        byte[] bArr2 = this.f7428n;
        if (i3 == bArr2.length) {
            if (this.f7433s) {
                m20147r(bArr2, this.f7432r);
                this.f7434t += (this.f7431q - (this.f7432r * 2)) / this.f7426l;
            } else {
                this.f7434t += (i3 - this.f7432r) / this.f7426l;
            }
            m20142w(byteBuffer, this.f7428n, this.f7431q);
            this.f7431q = 0;
            this.f7430p = 2;
        }
        byteBuffer.limit(limit);
    }

    /* renamed from: t */
    private void m20145t(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        byteBuffer.limit(Math.min(limit, byteBuffer.position() + this.f7428n.length));
        int m20151n = m20151n(byteBuffer);
        if (m20151n == byteBuffer.position()) {
            this.f7430p = 1;
        } else {
            byteBuffer.limit(m20151n);
            m20148q(byteBuffer);
        }
        byteBuffer.limit(limit);
    }

    /* renamed from: u */
    private void m20144u(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        int m20150o = m20150o(byteBuffer);
        byteBuffer.limit(m20150o);
        this.f7434t += byteBuffer.remaining() / this.f7426l;
        m20142w(byteBuffer, this.f7429o, this.f7432r);
        if (m20150o < limit) {
            m20147r(this.f7429o, this.f7432r);
            this.f7430p = 0;
            byteBuffer.limit(limit);
        }
    }

    /* renamed from: w */
    private void m20142w(ByteBuffer byteBuffer, byte[] bArr, int i) {
        int min = Math.min(byteBuffer.remaining(), this.f7432r);
        int i2 = this.f7432r - min;
        System.arraycopy(bArr, i - i2, this.f7429o, 0, i2);
        byteBuffer.position(byteBuffer.limit() - min);
        byteBuffer.get(this.f7429o, i2, min);
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1719q
    /* renamed from: c */
    public void mo20000c(ByteBuffer byteBuffer) {
        while (byteBuffer.hasRemaining() && !m20003g()) {
            int i = this.f7430p;
            if (i == 0) {
                m20145t(byteBuffer);
            } else if (i == 1) {
                m20146s(byteBuffer);
            } else if (i != 2) {
                throw new IllegalStateException();
            } else {
                m20144u(byteBuffer);
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1735x, p063c.p118i.p119a.p120a.p122c2.AbstractC1719q
    /* renamed from: f */
    public boolean mo20004f() {
        return this.f7427m;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1735x
    /* renamed from: h */
    public AbstractC1719q.C1720a mo19999h(AbstractC1719q.C1720a c1720a) {
        if (c1720a.f7527d == 2) {
            return this.f7427m ? c1720a : AbstractC1719q.C1720a.f7524a;
        }
        throw new AbstractC1719q.C1721b(c1720a);
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1735x
    /* renamed from: i */
    protected void mo19998i() {
        if (this.f7427m) {
            this.f7426l = this.f7583b.f7528e;
            int m20152m = m20152m(this.f7423i) * this.f7426l;
            if (this.f7428n.length != m20152m) {
                this.f7428n = new byte[m20152m];
            }
            int m20152m2 = m20152m(this.f7424j) * this.f7426l;
            this.f7432r = m20152m2;
            if (this.f7429o.length != m20152m2) {
                this.f7429o = new byte[m20152m2];
            }
        }
        this.f7430p = 0;
        this.f7434t = 0L;
        this.f7431q = 0;
        this.f7433s = false;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1735x
    /* renamed from: j */
    protected void mo20002j() {
        int i = this.f7431q;
        if (i > 0) {
            m20147r(this.f7428n, i);
        }
        if (!this.f7433s) {
            this.f7434t += this.f7432r / this.f7426l;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1735x
    /* renamed from: k */
    protected void mo19997k() {
        this.f7427m = false;
        this.f7432r = 0;
        byte[] bArr = C2476p0.f10477f;
        this.f7428n = bArr;
        this.f7429o = bArr;
    }

    /* renamed from: p */
    public long m20149p() {
        return this.f7434t;
    }

    /* renamed from: v */
    public void m20143v(boolean z) {
        this.f7427m = z;
    }
}
