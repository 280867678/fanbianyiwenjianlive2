package p063c.p120j.p121a.p122a.p124c2;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import p063c.p120j.p121a.p122a.p124c2.AbstractC1743q;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.j.a.a.c2.i0 */
/* loaded from: classes.dex */
public final class C1725i0 implements AbstractC1743q {

    /* renamed from: e */
    private AbstractC1743q.C1744a f7494e;

    /* renamed from: f */
    private AbstractC1743q.C1744a f7495f;

    /* renamed from: g */
    private AbstractC1743q.C1744a f7496g;

    /* renamed from: h */
    private AbstractC1743q.C1744a f7497h;

    /* renamed from: i */
    private boolean f7498i;

    /* renamed from: j */
    private C1723h0 f7499j;

    /* renamed from: k */
    private ByteBuffer f7500k;

    /* renamed from: l */
    private ShortBuffer f7501l;

    /* renamed from: m */
    private ByteBuffer f7502m;

    /* renamed from: n */
    private long f7503n;

    /* renamed from: o */
    private long f7504o;

    /* renamed from: p */
    private boolean f7505p;

    /* renamed from: c */
    private float f7492c = 1.0f;

    /* renamed from: d */
    private float f7493d = 1.0f;

    /* renamed from: b */
    private int f7491b = -1;

    public C1725i0() {
        AbstractC1743q.C1744a c1744a = AbstractC1743q.C1744a.f7552a;
        this.f7494e = c1744a;
        this.f7495f = c1744a;
        this.f7496g = c1744a;
        this.f7497h = c1744a;
        ByteBuffer byteBuffer = AbstractC1743q.f7551a;
        this.f7500k = byteBuffer;
        this.f7501l = byteBuffer.asShortBuffer();
        this.f7502m = byteBuffer;
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1743q
    /* renamed from: a */
    public ByteBuffer mo21015a() {
        int m21138k;
        C1723h0 c1723h0 = this.f7499j;
        if (c1723h0 != null && (m21138k = c1723h0.m21138k()) > 0) {
            if (this.f7500k.capacity() < m21138k) {
                ByteBuffer order = ByteBuffer.allocateDirect(m21138k).order(ByteOrder.nativeOrder());
                this.f7500k = order;
                this.f7501l = order.asShortBuffer();
            } else {
                this.f7500k.clear();
                this.f7501l.clear();
            }
            c1723h0.m21139j(this.f7501l);
            this.f7504o += m21138k;
            this.f7500k.limit(m21138k);
            this.f7502m = this.f7500k;
        }
        ByteBuffer byteBuffer = this.f7502m;
        this.f7502m = AbstractC1743q.f7551a;
        return byteBuffer;
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1743q
    /* renamed from: b */
    public boolean mo21014b() {
        C1723h0 c1723h0;
        return this.f7505p && ((c1723h0 = this.f7499j) == null || c1723h0.m21138k() == 0);
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1743q
    /* renamed from: c */
    public void mo21007c(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasRemaining()) {
            return;
        }
        ShortBuffer asShortBuffer = byteBuffer.asShortBuffer();
        int remaining = byteBuffer.remaining();
        this.f7503n += remaining;
        ((C1723h0) C2469f.m18567e(this.f7499j)).m21129t(asShortBuffer);
        byteBuffer.position(byteBuffer.position() + remaining);
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1743q
    /* renamed from: d */
    public AbstractC1743q.C1744a mo21013d(AbstractC1743q.C1744a c1744a) {
        if (c1744a.f7555d == 2) {
            int i = this.f7491b;
            if (i == -1) {
                i = c1744a.f7553b;
            }
            this.f7494e = c1744a;
            AbstractC1743q.C1744a c1744a2 = new AbstractC1743q.C1744a(i, c1744a.f7554c, 2);
            this.f7495f = c1744a2;
            this.f7498i = true;
            return c1744a2;
        }
        throw new AbstractC1743q.C1745b(c1744a);
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1743q
    /* renamed from: e */
    public void mo21012e() {
        C1723h0 c1723h0 = this.f7499j;
        if (c1723h0 != null) {
            c1723h0.m21130s();
        }
        this.f7505p = true;
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1743q
    /* renamed from: f */
    public boolean mo21011f() {
        return this.f7495f.f7553b != -1 && (Math.abs(this.f7492c - 1.0f) >= 1.0E-4f || Math.abs(this.f7493d - 1.0f) >= 1.0E-4f || this.f7495f.f7553b != this.f7494e.f7553b);
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1743q
    public void flush() {
        if (mo21011f()) {
            AbstractC1743q.C1744a c1744a = this.f7494e;
            this.f7496g = c1744a;
            AbstractC1743q.C1744a c1744a2 = this.f7495f;
            this.f7497h = c1744a2;
            if (this.f7498i) {
                this.f7499j = new C1723h0(c1744a.f7553b, c1744a.f7554c, this.f7492c, this.f7493d, c1744a2.f7553b);
            } else {
                C1723h0 c1723h0 = this.f7499j;
                if (c1723h0 != null) {
                    c1723h0.m21140i();
                }
            }
        }
        this.f7502m = AbstractC1743q.f7551a;
        this.f7503n = 0L;
        this.f7504o = 0L;
        this.f7505p = false;
    }

    /* renamed from: g */
    public long m21125g(long j) {
        if (this.f7504o >= IjkMediaMeta.AV_CH_SIDE_RIGHT) {
            long m21137l = this.f7503n - ((C1723h0) C2469f.m18567e(this.f7499j)).m21137l();
            int i = this.f7497h.f7553b;
            int i2 = this.f7496g.f7553b;
            return i == i2 ? C2500p0.m18445I0(j, m21137l, this.f7504o) : C2500p0.m18445I0(j, m21137l * i, this.f7504o * i2);
        }
        return (long) (this.f7492c * j);
    }

    /* renamed from: h */
    public void m21124h(float f) {
        if (this.f7493d != f) {
            this.f7493d = f;
            this.f7498i = true;
        }
    }

    /* renamed from: i */
    public void m21123i(float f) {
        if (this.f7492c != f) {
            this.f7492c = f;
            this.f7498i = true;
        }
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1743q
    public void reset() {
        this.f7492c = 1.0f;
        this.f7493d = 1.0f;
        AbstractC1743q.C1744a c1744a = AbstractC1743q.C1744a.f7552a;
        this.f7494e = c1744a;
        this.f7495f = c1744a;
        this.f7496g = c1744a;
        this.f7497h = c1744a;
        ByteBuffer byteBuffer = AbstractC1743q.f7551a;
        this.f7500k = byteBuffer;
        this.f7501l = byteBuffer.asShortBuffer();
        this.f7502m = byteBuffer;
        this.f7491b = -1;
        this.f7498i = false;
        this.f7499j = null;
        this.f7503n = 0L;
        this.f7504o = 0L;
        this.f7505p = false;
    }
}
