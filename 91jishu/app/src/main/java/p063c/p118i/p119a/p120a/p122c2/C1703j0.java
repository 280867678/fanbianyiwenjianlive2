package p063c.p118i.p119a.p120a.p122c2;

import java.nio.ByteBuffer;
import p063c.p118i.p119a.p120a.p122c2.AbstractC1719q;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.c2.j0 */
/* loaded from: classes.dex */
final class C1703j0 extends AbstractC1735x {

    /* renamed from: i */
    private int f7479i;

    /* renamed from: j */
    private int f7480j;

    /* renamed from: k */
    private boolean f7481k;

    /* renamed from: l */
    private int f7482l;

    /* renamed from: m */
    private byte[] f7483m = C2476p0.f10477f;

    /* renamed from: n */
    private int f7484n;

    /* renamed from: o */
    private long f7485o;

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1735x, p063c.p118i.p119a.p120a.p122c2.AbstractC1719q
    /* renamed from: a */
    public ByteBuffer mo20008a() {
        int i;
        if (super.mo20007b() && (i = this.f7484n) > 0) {
            m20001l(i).put(this.f7483m, 0, this.f7484n).flip();
            this.f7484n = 0;
        }
        return super.mo20008a();
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1735x, p063c.p118i.p119a.p120a.p122c2.AbstractC1719q
    /* renamed from: b */
    public boolean mo20007b() {
        return super.mo20007b() && this.f7484n == 0;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1719q
    /* renamed from: c */
    public void mo20000c(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i = limit - position;
        if (i == 0) {
            return;
        }
        int min = Math.min(i, this.f7482l);
        this.f7485o += min / this.f7583b.f7528e;
        this.f7482l -= min;
        byteBuffer.position(position + min);
        if (this.f7482l > 0) {
            return;
        }
        int i2 = i - min;
        int length = (this.f7484n + i2) - this.f7483m.length;
        ByteBuffer m20001l = m20001l(length);
        int m17371q = C2476p0.m17371q(length, 0, this.f7484n);
        m20001l.put(this.f7483m, 0, m17371q);
        int m17371q2 = C2476p0.m17371q(length - m17371q, 0, i2);
        byteBuffer.limit(byteBuffer.position() + m17371q2);
        m20001l.put(byteBuffer);
        byteBuffer.limit(limit);
        int i3 = i2 - m17371q2;
        int i4 = this.f7484n - m17371q;
        this.f7484n = i4;
        byte[] bArr = this.f7483m;
        System.arraycopy(bArr, m17371q, bArr, 0, i4);
        byteBuffer.get(this.f7483m, this.f7484n, i3);
        this.f7484n += i3;
        m20001l.flip();
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1735x
    /* renamed from: h */
    public AbstractC1719q.C1720a mo19999h(AbstractC1719q.C1720a c1720a) {
        if (c1720a.f7527d == 2) {
            this.f7481k = true;
            return (this.f7479i == 0 && this.f7480j == 0) ? AbstractC1719q.C1720a.f7524a : c1720a;
        }
        throw new AbstractC1719q.C1721b(c1720a);
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1735x
    /* renamed from: i */
    protected void mo19998i() {
        if (this.f7481k) {
            this.f7481k = false;
            int i = this.f7480j;
            int i2 = this.f7583b.f7528e;
            this.f7483m = new byte[i * i2];
            this.f7482l = this.f7479i * i2;
        }
        this.f7484n = 0;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1735x
    /* renamed from: j */
    protected void mo20002j() {
        int i;
        if (this.f7481k) {
            if (this.f7484n > 0) {
                this.f7485o += i / this.f7583b.f7528e;
            }
            this.f7484n = 0;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1735x
    /* renamed from: k */
    protected void mo19997k() {
        this.f7483m = C2476p0.f10477f;
    }

    /* renamed from: m */
    public long m20115m() {
        return this.f7485o;
    }

    /* renamed from: n */
    public void m20114n() {
        this.f7485o = 0L;
    }

    /* renamed from: o */
    public void m20113o(int i, int i2) {
        this.f7479i = i;
        this.f7480j = i2;
    }
}
