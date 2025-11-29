package p063c.p118i.p119a.p120a.p122c2;

import java.nio.ByteBuffer;
import p063c.p118i.p119a.p120a.p122c2.AbstractC1701q;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.c2.j0 */
/* loaded from: classes.dex */
final class C1685j0 extends AbstractC1717x {

    /* renamed from: i */
    private int f7473i;

    /* renamed from: j */
    private int f7474j;

    /* renamed from: k */
    private boolean f7475k;

    /* renamed from: l */
    private int f7476l;

    /* renamed from: m */
    private byte[] f7477m = C2458p0.f10471f;

    /* renamed from: n */
    private int f7478n;

    /* renamed from: o */
    private long f7479o;

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1717x, p063c.p118i.p119a.p120a.p122c2.AbstractC1701q
    /* renamed from: a */
    public ByteBuffer mo7213a() {
        int i;
        if (super.mo7214b() && (i = this.f7478n) > 0) {
            mo7311l(i).put(this.f7477m, 0, this.f7478n).flip();
            this.f7478n = 0;
        }
        return super.mo7213a();
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1717x, p063c.p118i.p119a.p120a.p122c2.AbstractC1701q
    /* renamed from: b */
    public boolean mo7214b() {
        return super.mo7214b() && this.f7478n == 0;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1701q
    /* renamed from: c */
    public void mo7153c(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i = limit - position;
        if (i == 0) {
            return;
        }
        int min = Math.min(i, this.f7476l);
        this.f7479o += min / this.f7577b.f7522e;
        this.f7476l -= min;
        byteBuffer.position(position + min);
        if (this.f7476l > 0) {
            return;
        }
        int i2 = i - min;
        int length = (this.f7478n + i2) - this.f7477m.length;
        ByteBuffer mo7311l = mo7311l(length);
        int m11978q = C2458p0.m11978q(length, 0, this.f7478n);
        mo7311l.put(this.f7477m, 0, m11978q);
        int m11978q2 = C2458p0.m11978q(length - m11978q, 0, i2);
        byteBuffer.limit(byteBuffer.position() + m11978q2);
        mo7311l.put(byteBuffer);
        byteBuffer.limit(limit);
        int i3 = i2 - m11978q2;
        int i4 = this.f7478n - m11978q;
        this.f7478n = i4;
        byte[] bArr = this.f7477m;
        System.arraycopy(bArr, m11978q, bArr, 0, i4);
        byteBuffer.get(this.f7477m, this.f7478n, i3);
        this.f7478n += i3;
        mo7311l.flip();
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1717x
    /* renamed from: h */
    public AbstractC1701q.C1702a mo7154h(AbstractC1701q.C1702a c1702a) {
        if (c1702a.f7521d == 2) {
            this.f7475k = true;
            return (this.f7473i == 0 && this.f7474j == 0) ? AbstractC1701q.C1702a.f7518a : c1702a;
        }
        throw new AbstractC1701q.C1703b(c1702a);
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1717x
    /* renamed from: i */
    protected void mo7200i() {
        if (this.f7475k) {
            this.f7475k = false;
            int i = this.f7474j;
            int i2 = this.f7577b.f7522e;
            this.f7477m = new byte[i * i2];
            this.f7476l = this.f7473i * i2;
        }
        this.f7478n = 0;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1717x
    /* renamed from: j */
    protected void mo7201j() {
        int i;
        if (this.f7475k) {
            if (this.f7478n > 0) {
                this.f7479o += i / this.f7577b.f7522e;
            }
            this.f7478n = 0;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1717x
    /* renamed from: k */
    protected void mo7202k() {
        this.f7477m = C2458p0.f10471f;
    }

    /* renamed from: m */
    public long mo7223m() {
        return this.f7479o;
    }

    /* renamed from: n */
    public void mo7224n() {
        this.f7479o = 0L;
    }

    /* renamed from: o */
    public void mo7225o(int i, int i2) {
        this.f7473i = i;
        this.f7474j = i2;
    }
}
