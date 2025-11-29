package p063c.p118i.p119a.p120a.p122c2;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import p063c.p118i.p119a.p120a.p122c2.AbstractC1719q;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.i.a.a.c2.i0 */
/* loaded from: classes.dex */
public final class C1701i0 implements AbstractC1719q {

    /* renamed from: e */
    private AbstractC1719q.C1720a f7466e;

    /* renamed from: f */
    private AbstractC1719q.C1720a f7467f;

    /* renamed from: g */
    private AbstractC1719q.C1720a f7468g;

    /* renamed from: h */
    private AbstractC1719q.C1720a f7469h;

    /* renamed from: i */
    private boolean f7470i;

    /* renamed from: j */
    private C1699h0 f7471j;

    /* renamed from: k */
    private ByteBuffer f7472k;

    /* renamed from: l */
    private ShortBuffer f7473l;

    /* renamed from: m */
    private ByteBuffer f7474m;

    /* renamed from: n */
    private long f7475n;

    /* renamed from: o */
    private long f7476o;

    /* renamed from: p */
    private boolean f7477p;

    /* renamed from: c */
    private float f7464c = 1.0f;

    /* renamed from: d */
    private float f7465d = 1.0f;

    /* renamed from: b */
    private int f7463b = -1;

    public C1701i0() {
        AbstractC1719q.C1720a c1720a = AbstractC1719q.C1720a.f7524a;
        this.f7466e = c1720a;
        this.f7467f = c1720a;
        this.f7468g = c1720a;
        this.f7469h = c1720a;
        ByteBuffer byteBuffer = AbstractC1719q.f7523a;
        this.f7472k = byteBuffer;
        this.f7473l = byteBuffer.asShortBuffer();
        this.f7474m = byteBuffer;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1719q
    /* renamed from: a */
    public ByteBuffer mo20008a() {
        int m20131k;
        C1699h0 c1699h0 = this.f7471j;
        if (c1699h0 != null && (m20131k = c1699h0.m20131k()) > 0) {
            if (this.f7472k.capacity() < m20131k) {
                ByteBuffer order = ByteBuffer.allocateDirect(m20131k).order(ByteOrder.nativeOrder());
                this.f7472k = order;
                this.f7473l = order.asShortBuffer();
            } else {
                this.f7472k.clear();
                this.f7473l.clear();
            }
            c1699h0.m20132j(this.f7473l);
            this.f7476o += m20131k;
            this.f7472k.limit(m20131k);
            this.f7474m = this.f7472k;
        }
        ByteBuffer byteBuffer = this.f7474m;
        this.f7474m = AbstractC1719q.f7523a;
        return byteBuffer;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1719q
    /* renamed from: b */
    public boolean mo20007b() {
        C1699h0 c1699h0;
        return this.f7477p && ((c1699h0 = this.f7471j) == null || c1699h0.m20131k() == 0);
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1719q
    /* renamed from: c */
    public void mo20000c(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasRemaining()) {
            return;
        }
        ShortBuffer asShortBuffer = byteBuffer.asShortBuffer();
        int remaining = byteBuffer.remaining();
        this.f7475n += remaining;
        ((C1699h0) C2445f.m17560e(this.f7471j)).m20122t(asShortBuffer);
        byteBuffer.position(byteBuffer.position() + remaining);
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1719q
    /* renamed from: d */
    public AbstractC1719q.C1720a mo20006d(AbstractC1719q.C1720a c1720a) {
        if (c1720a.f7527d == 2) {
            int i = this.f7463b;
            if (i == -1) {
                i = c1720a.f7525b;
            }
            this.f7466e = c1720a;
            AbstractC1719q.C1720a c1720a2 = new AbstractC1719q.C1720a(i, c1720a.f7526c, 2);
            this.f7467f = c1720a2;
            this.f7470i = true;
            return c1720a2;
        }
        throw new AbstractC1719q.C1721b(c1720a);
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1719q
    /* renamed from: e */
    public void mo20005e() {
        C1699h0 c1699h0 = this.f7471j;
        if (c1699h0 != null) {
            c1699h0.m20123s();
        }
        this.f7477p = true;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1719q
    /* renamed from: f */
    public boolean mo20004f() {
        return this.f7467f.f7525b != -1 && (Math.abs(this.f7464c - 1.0f) >= 1.0E-4f || Math.abs(this.f7465d - 1.0f) >= 1.0E-4f || this.f7467f.f7525b != this.f7466e.f7525b);
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1719q
    public void flush() {
        if (mo20004f()) {
            AbstractC1719q.C1720a c1720a = this.f7466e;
            this.f7468g = c1720a;
            AbstractC1719q.C1720a c1720a2 = this.f7467f;
            this.f7469h = c1720a2;
            if (this.f7470i) {
                this.f7471j = new C1699h0(c1720a.f7525b, c1720a.f7526c, this.f7464c, this.f7465d, c1720a2.f7525b);
            } else {
                C1699h0 c1699h0 = this.f7471j;
                if (c1699h0 != null) {
                    c1699h0.m20133i();
                }
            }
        }
        this.f7474m = AbstractC1719q.f7523a;
        this.f7475n = 0L;
        this.f7476o = 0L;
        this.f7477p = false;
    }

    /* renamed from: g */
    public long m20118g(long j) {
        if (this.f7476o >= IjkMediaMeta.AV_CH_SIDE_RIGHT) {
            long m20130l = this.f7475n - ((C1699h0) C2445f.m17560e(this.f7471j)).m20130l();
            int i = this.f7469h.f7525b;
            int i2 = this.f7468g.f7525b;
            return i == i2 ? C2476p0.m17438I0(j, m20130l, this.f7476o) : C2476p0.m17438I0(j, m20130l * i, this.f7476o * i2);
        }
        return (long) (this.f7464c * j);
    }

    /* renamed from: h */
    public void m20117h(float f) {
        if (this.f7465d != f) {
            this.f7465d = f;
            this.f7470i = true;
        }
    }

    /* renamed from: i */
    public void m20116i(float f) {
        if (this.f7464c != f) {
            this.f7464c = f;
            this.f7470i = true;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1719q
    public void reset() {
        this.f7464c = 1.0f;
        this.f7465d = 1.0f;
        AbstractC1719q.C1720a c1720a = AbstractC1719q.C1720a.f7524a;
        this.f7466e = c1720a;
        this.f7467f = c1720a;
        this.f7468g = c1720a;
        this.f7469h = c1720a;
        ByteBuffer byteBuffer = AbstractC1719q.f7523a;
        this.f7472k = byteBuffer;
        this.f7473l = byteBuffer.asShortBuffer();
        this.f7474m = byteBuffer;
        this.f7463b = -1;
        this.f7470i = false;
        this.f7471j = null;
        this.f7475n = 0L;
        this.f7476o = 0L;
        this.f7477p = false;
    }
}
