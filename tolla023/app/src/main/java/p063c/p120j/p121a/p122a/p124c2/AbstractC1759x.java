package p063c.p120j.p121a.p122a.p124c2;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p063c.p120j.p121a.p122a.p124c2.AbstractC1743q;

/* renamed from: c.j.a.a.c2.x */
/* loaded from: classes.dex */
public abstract class AbstractC1759x implements AbstractC1743q {

    /* renamed from: b */
    protected AbstractC1743q.C1744a f7611b;

    /* renamed from: c */
    protected AbstractC1743q.C1744a f7612c;

    /* renamed from: d */
    private AbstractC1743q.C1744a f7613d;

    /* renamed from: e */
    private AbstractC1743q.C1744a f7614e;

    /* renamed from: f */
    private ByteBuffer f7615f;

    /* renamed from: g */
    private ByteBuffer f7616g;

    /* renamed from: h */
    private boolean f7617h;

    public AbstractC1759x() {
        ByteBuffer byteBuffer = AbstractC1743q.f7551a;
        this.f7615f = byteBuffer;
        this.f7616g = byteBuffer;
        AbstractC1743q.C1744a c1744a = AbstractC1743q.C1744a.f7552a;
        this.f7613d = c1744a;
        this.f7614e = c1744a;
        this.f7611b = c1744a;
        this.f7612c = c1744a;
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1743q
    /* renamed from: a */
    public ByteBuffer mo21015a() {
        ByteBuffer byteBuffer = this.f7616g;
        this.f7616g = AbstractC1743q.f7551a;
        return byteBuffer;
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1743q
    /* renamed from: b */
    public boolean mo21014b() {
        return this.f7617h && this.f7616g == AbstractC1743q.f7551a;
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1743q
    /* renamed from: d */
    public final AbstractC1743q.C1744a mo21013d(AbstractC1743q.C1744a c1744a) {
        this.f7613d = c1744a;
        this.f7614e = mo21006h(c1744a);
        return mo21011f() ? this.f7614e : AbstractC1743q.C1744a.f7552a;
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1743q
    /* renamed from: e */
    public final void mo21012e() {
        this.f7617h = true;
        mo21009j();
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1743q
    /* renamed from: f */
    public boolean mo21011f() {
        return this.f7614e != AbstractC1743q.C1744a.f7552a;
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1743q
    public final void flush() {
        this.f7616g = AbstractC1743q.f7551a;
        this.f7617h = false;
        this.f7611b = this.f7613d;
        this.f7612c = this.f7614e;
        mo21005i();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: g */
    public final boolean m21010g() {
        return this.f7616g.hasRemaining();
    }

    /* renamed from: h */
    protected abstract AbstractC1743q.C1744a mo21006h(AbstractC1743q.C1744a c1744a);

    /* renamed from: i */
    protected void mo21005i() {
    }

    /* renamed from: j */
    protected void mo21009j() {
    }

    /* renamed from: k */
    protected void mo21004k() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: l */
    public final ByteBuffer m21008l(int i) {
        if (this.f7615f.capacity() < i) {
            this.f7615f = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.f7615f.clear();
        }
        ByteBuffer byteBuffer = this.f7615f;
        this.f7616g = byteBuffer;
        return byteBuffer;
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1743q
    public final void reset() {
        flush();
        this.f7615f = AbstractC1743q.f7551a;
        AbstractC1743q.C1744a c1744a = AbstractC1743q.C1744a.f7552a;
        this.f7613d = c1744a;
        this.f7614e = c1744a;
        this.f7611b = c1744a;
        this.f7612c = c1744a;
        mo21004k();
    }
}
