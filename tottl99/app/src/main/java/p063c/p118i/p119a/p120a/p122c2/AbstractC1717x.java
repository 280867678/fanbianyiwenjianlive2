package p063c.p118i.p119a.p120a.p122c2;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p063c.p118i.p119a.p120a.p122c2.AbstractC1701q;

/* renamed from: c.i.a.a.c2.x */
/* loaded from: classes.dex */
public abstract class AbstractC1717x implements AbstractC1701q {

    /* renamed from: b */
    protected AbstractC1701q.C1702a f7577b;

    /* renamed from: c */
    protected AbstractC1701q.C1702a f7578c;

    /* renamed from: d */
    private AbstractC1701q.C1702a f7579d;

    /* renamed from: e */
    private AbstractC1701q.C1702a f7580e;

    /* renamed from: f */
    private ByteBuffer f7581f;

    /* renamed from: g */
    private ByteBuffer f7582g;

    /* renamed from: h */
    private boolean f7583h;

    public AbstractC1717x() {
        ByteBuffer byteBuffer = AbstractC1701q.f7517a;
        this.f7581f = byteBuffer;
        this.f7582g = byteBuffer;
        AbstractC1701q.C1702a c1702a = AbstractC1701q.C1702a.f7518a;
        this.f7579d = c1702a;
        this.f7580e = c1702a;
        this.f7577b = c1702a;
        this.f7578c = c1702a;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1701q
    /* renamed from: a */
    public ByteBuffer mo7213a() {
        ByteBuffer byteBuffer = this.f7582g;
        this.f7582g = AbstractC1701q.f7517a;
        return byteBuffer;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1701q
    /* renamed from: b */
    public boolean mo7214b() {
        return this.f7583h && this.f7582g == AbstractC1701q.f7517a;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1701q
    /* renamed from: d */
    public final AbstractC1701q.C1702a mo7215d(AbstractC1701q.C1702a c1702a) {
        this.f7579d = c1702a;
        this.f7580e = mo7154h(c1702a);
        return mo7199f() ? this.f7580e : AbstractC1701q.C1702a.f7518a;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1701q
    /* renamed from: e */
    public final void mo7216e() {
        this.f7583h = true;
        mo7201j();
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1701q
    /* renamed from: f */
    public boolean mo7199f() {
        return this.f7580e != AbstractC1701q.C1702a.f7518a;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1701q
    public final void flush() {
        this.f7582g = AbstractC1701q.f7517a;
        this.f7583h = false;
        this.f7577b = this.f7579d;
        this.f7578c = this.f7580e;
        mo7200i();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: g */
    public final boolean mo7310g() {
        return this.f7582g.hasRemaining();
    }

    /* renamed from: h */
    protected abstract AbstractC1701q.C1702a mo7154h(AbstractC1701q.C1702a c1702a);

    /* renamed from: i */
    protected void mo7200i() {
    }

    /* renamed from: j */
    protected void mo7201j() {
    }

    /* renamed from: k */
    protected void mo7202k() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: l */
    public final ByteBuffer mo7311l(int i) {
        if (this.f7581f.capacity() < i) {
            this.f7581f = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.f7581f.clear();
        }
        ByteBuffer byteBuffer = this.f7581f;
        this.f7582g = byteBuffer;
        return byteBuffer;
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1701q
    public final void reset() {
        flush();
        this.f7581f = AbstractC1701q.f7517a;
        AbstractC1701q.C1702a c1702a = AbstractC1701q.C1702a.f7518a;
        this.f7579d = c1702a;
        this.f7580e = c1702a;
        this.f7577b = c1702a;
        this.f7578c = c1702a;
        mo7202k();
    }
}
