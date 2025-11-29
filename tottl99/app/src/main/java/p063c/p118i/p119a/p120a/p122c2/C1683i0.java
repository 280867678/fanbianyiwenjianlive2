package p063c.p118i.p119a.p120a.p122c2;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import p063c.p118i.p119a.p120a.p122c2.AbstractC1701q;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.i.a.a.c2.i0 */
/* loaded from: classes.dex */
public final class C1683i0 implements AbstractC1701q {

    /* renamed from: e */
    private AbstractC1701q.C1702a f7460e;

    /* renamed from: f */
    private AbstractC1701q.C1702a f7461f;

    /* renamed from: g */
    private AbstractC1701q.C1702a f7462g;

    /* renamed from: h */
    private AbstractC1701q.C1702a f7463h;

    /* renamed from: i */
    private boolean f7464i;

    /* renamed from: j */
    private C1681h0 f7465j;

    /* renamed from: k */
    private ByteBuffer f7466k;

    /* renamed from: l */
    private ShortBuffer f7467l;

    /* renamed from: m */
    private ByteBuffer f7468m;

    /* renamed from: n */
    private long f7469n;

    /* renamed from: o */
    private long f7470o;

    /* renamed from: p */
    private boolean f7471p;

    /* renamed from: c */
    private float f7458c = 1.0f;

    /* renamed from: d */
    private float f7459d = 1.0f;

    /* renamed from: b */
    private int f7457b = -1;

    public C1683i0() {
        AbstractC1701q.C1702a c1702a = AbstractC1701q.C1702a.f7518a;
        this.f7460e = c1702a;
        this.f7461f = c1702a;
        this.f7462g = c1702a;
        this.f7463h = c1702a;
        ByteBuffer byteBuffer = AbstractC1701q.f7517a;
        this.f7466k = byteBuffer;
        this.f7467l = byteBuffer.asShortBuffer();
        this.f7468m = byteBuffer;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1701q
    /* renamed from: a */
    public ByteBuffer mo7213a() {
        int mo7208k;
        C1681h0 c1681h0 = this.f7465j;
        if (c1681h0 != null && (mo7208k = c1681h0.mo7208k()) > 0) {
            if (this.f7466k.capacity() < mo7208k) {
                ByteBuffer order = ByteBuffer.allocateDirect(mo7208k).order(ByteOrder.nativeOrder());
                this.f7466k = order;
                this.f7467l = order.asShortBuffer();
            } else {
                this.f7466k.clear();
                this.f7467l.clear();
            }
            c1681h0.mo7207j(this.f7467l);
            this.f7470o += mo7208k;
            this.f7466k.limit(mo7208k);
            this.f7468m = this.f7466k;
        }
        ByteBuffer byteBuffer = this.f7468m;
        this.f7468m = AbstractC1701q.f7517a;
        return byteBuffer;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1701q
    /* renamed from: b */
    public boolean mo7214b() {
        C1681h0 c1681h0;
        return this.f7471p && ((c1681h0 = this.f7465j) == null || c1681h0.mo7208k() == 0);
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1701q
    /* renamed from: c */
    public void mo7153c(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasRemaining()) {
            return;
        }
        ShortBuffer asShortBuffer = byteBuffer.asShortBuffer();
        int remaining = byteBuffer.remaining();
        this.f7469n += remaining;
        ((C1681h0) C2427f.m11766e(this.f7465j)).mo7211t(asShortBuffer);
        byteBuffer.position(byteBuffer.position() + remaining);
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1701q
    /* renamed from: d */
    public AbstractC1701q.C1702a mo7215d(AbstractC1701q.C1702a c1702a) {
        if (c1702a.f7521d == 2) {
            int i = this.f7457b;
            if (i == -1) {
                i = c1702a.f7519b;
            }
            this.f7460e = c1702a;
            AbstractC1701q.C1702a c1702a2 = new AbstractC1701q.C1702a(i, c1702a.f7520c, 2);
            this.f7461f = c1702a2;
            this.f7464i = true;
            return c1702a2;
        }
        throw new AbstractC1701q.C1703b(c1702a);
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1701q
    /* renamed from: e */
    public void mo7216e() {
        C1681h0 c1681h0 = this.f7465j;
        if (c1681h0 != null) {
            c1681h0.mo7210s();
        }
        this.f7471p = true;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1701q
    /* renamed from: f */
    public boolean mo7199f() {
        return this.f7461f.f7519b != -1 && (Math.abs(this.f7458c - 1.0f) >= 1.0E-4f || Math.abs(this.f7459d - 1.0f) >= 1.0E-4f || this.f7461f.f7519b != this.f7460e.f7519b);
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1701q
    public void flush() {
        if (mo7199f()) {
            AbstractC1701q.C1702a c1702a = this.f7460e;
            this.f7462g = c1702a;
            AbstractC1701q.C1702a c1702a2 = this.f7461f;
            this.f7463h = c1702a2;
            if (this.f7464i) {
                this.f7465j = new C1681h0(c1702a.f7519b, c1702a.f7520c, this.f7458c, this.f7459d, c1702a2.f7519b);
            } else {
                C1681h0 c1681h0 = this.f7465j;
                if (c1681h0 != null) {
                    c1681h0.mo7206i();
                }
            }
        }
        this.f7468m = AbstractC1701q.f7517a;
        this.f7469n = 0L;
        this.f7470o = 0L;
        this.f7471p = false;
    }

    /* renamed from: g */
    public long mo7218g(long j) {
        if (this.f7470o >= IjkMediaMeta.AV_CH_SIDE_RIGHT) {
            long mo7209l = this.f7469n - ((C1681h0) C2427f.m11766e(this.f7465j)).mo7209l();
            int i = this.f7463h.f7519b;
            int i2 = this.f7462g.f7519b;
            return i == i2 ? C2458p0.m11911I0(j, mo7209l, this.f7470o) : C2458p0.m11911I0(j, mo7209l * i, this.f7470o * i2);
        }
        return (long) (this.f7458c * j);
    }

    /* renamed from: h */
    public void mo7219h(float f) {
        if (this.f7459d != f) {
            this.f7459d = f;
            this.f7464i = true;
        }
    }

    /* renamed from: i */
    public void mo7220i(float f) {
        if (this.f7458c != f) {
            this.f7458c = f;
            this.f7464i = true;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1701q
    public void reset() {
        this.f7458c = 1.0f;
        this.f7459d = 1.0f;
        AbstractC1701q.C1702a c1702a = AbstractC1701q.C1702a.f7518a;
        this.f7460e = c1702a;
        this.f7461f = c1702a;
        this.f7462g = c1702a;
        this.f7463h = c1702a;
        ByteBuffer byteBuffer = AbstractC1701q.f7517a;
        this.f7466k = byteBuffer;
        this.f7467l = byteBuffer.asShortBuffer();
        this.f7468m = byteBuffer;
        this.f7457b = -1;
        this.f7464i = false;
        this.f7465j = null;
        this.f7469n = 0L;
        this.f7470o = 0L;
        this.f7471p = false;
    }
}
