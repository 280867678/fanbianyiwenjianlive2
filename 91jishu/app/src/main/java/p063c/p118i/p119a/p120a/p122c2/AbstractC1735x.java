package p063c.p118i.p119a.p120a.p122c2;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p063c.p118i.p119a.p120a.p122c2.AbstractC1719q;

/* renamed from: c.i.a.a.c2.x */
/* loaded from: classes.dex */
public abstract class AbstractC1735x implements AbstractC1719q {

    /* renamed from: b */
    protected AbstractC1719q.C1720a f7583b;

    /* renamed from: c */
    protected AbstractC1719q.C1720a f7584c;

    /* renamed from: d */
    private AbstractC1719q.C1720a f7585d;

    /* renamed from: e */
    private AbstractC1719q.C1720a f7586e;

    /* renamed from: f */
    private ByteBuffer f7587f;

    /* renamed from: g */
    private ByteBuffer f7588g;

    /* renamed from: h */
    private boolean f7589h;

    public AbstractC1735x() {
        ByteBuffer byteBuffer = AbstractC1719q.f7523a;
        this.f7587f = byteBuffer;
        this.f7588g = byteBuffer;
        AbstractC1719q.C1720a c1720a = AbstractC1719q.C1720a.f7524a;
        this.f7585d = c1720a;
        this.f7586e = c1720a;
        this.f7583b = c1720a;
        this.f7584c = c1720a;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1719q
    /* renamed from: a */
    public ByteBuffer mo20008a() {
        ByteBuffer byteBuffer = this.f7588g;
        this.f7588g = AbstractC1719q.f7523a;
        return byteBuffer;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1719q
    /* renamed from: b */
    public boolean mo20007b() {
        return this.f7589h && this.f7588g == AbstractC1719q.f7523a;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1719q
    /* renamed from: d */
    public final AbstractC1719q.C1720a mo20006d(AbstractC1719q.C1720a c1720a) {
        this.f7585d = c1720a;
        this.f7586e = mo19999h(c1720a);
        return mo20004f() ? this.f7586e : AbstractC1719q.C1720a.f7524a;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1719q
    /* renamed from: e */
    public final void mo20005e() {
        this.f7589h = true;
        mo20002j();
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1719q
    /* renamed from: f */
    public boolean mo20004f() {
        return this.f7586e != AbstractC1719q.C1720a.f7524a;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1719q
    public final void flush() {
        this.f7588g = AbstractC1719q.f7523a;
        this.f7589h = false;
        this.f7583b = this.f7585d;
        this.f7584c = this.f7586e;
        mo19998i();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: g */
    public final boolean m20003g() {
        return this.f7588g.hasRemaining();
    }

    /* renamed from: h */
    protected abstract AbstractC1719q.C1720a mo19999h(AbstractC1719q.C1720a c1720a);

    /* renamed from: i */
    protected void mo19998i() {
    }

    /* renamed from: j */
    protected void mo20002j() {
    }

    /* renamed from: k */
    protected void mo19997k() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: l */
    public final ByteBuffer m20001l(int i) {
        if (this.f7587f.capacity() < i) {
            this.f7587f = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.f7587f.clear();
        }
        ByteBuffer byteBuffer = this.f7587f;
        this.f7588g = byteBuffer;
        return byteBuffer;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1719q
    public final void reset() {
        flush();
        this.f7587f = AbstractC1719q.f7523a;
        AbstractC1719q.C1720a c1720a = AbstractC1719q.C1720a.f7524a;
        this.f7585d = c1720a;
        this.f7586e = c1720a;
        this.f7583b = c1720a;
        this.f7584c = c1720a;
        mo19997k();
    }
}
