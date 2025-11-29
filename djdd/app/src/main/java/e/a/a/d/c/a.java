package e.a.a.d.c;

import e.a.a.d.b.f;
import e.a.a.d.b.m;
import e.a.a.d.b.n;
import e.a.a.d.b.s.d;

/* compiled from: BaseDanmakuParser.java */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    protected b<?> f11337a;

    /* renamed from: b  reason: collision with root package name */
    protected f f11338b;

    /* renamed from: c  reason: collision with root package name */
    protected int f11339c;

    /* renamed from: d  reason: collision with root package name */
    protected int f11340d;

    /* renamed from: e  reason: collision with root package name */
    protected float f11341e;

    /* renamed from: f  reason: collision with root package name */
    protected float f11342f;

    /* renamed from: g  reason: collision with root package name */
    private m f11343g;

    /* renamed from: h  reason: collision with root package name */
    protected n f11344h;

    /* renamed from: i  reason: collision with root package name */
    protected d f11345i;

    /* renamed from: j  reason: collision with root package name */
    protected AbstractC0319a f11346j;

    /* compiled from: BaseDanmakuParser.java */
    /* renamed from: e.a.a.d.c.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0319a {
        void b(e.a.a.d.b.d dVar);
    }

    public a a(n nVar) {
        this.f11344h = nVar;
        this.f11339c = nVar.getWidth();
        this.f11340d = nVar.getHeight();
        this.f11341e = nVar.a();
        this.f11342f = nVar.f();
        this.f11345i.A.a(this.f11339c, this.f11340d, d());
        this.f11345i.A.b();
        return this;
    }

    public n b() {
        return this.f11344h;
    }

    public f c() {
        return this.f11338b;
    }

    protected float d() {
        return 1.0f / (this.f11341e - 0.6f);
    }

    protected abstract m e();

    public void f() {
        g();
    }

    protected void g() {
        b<?> bVar = this.f11337a;
        if (bVar != null) {
            bVar.a();
        }
        this.f11337a = null;
    }

    public a a(AbstractC0319a aVar) {
        this.f11346j = aVar;
        return this;
    }

    public a a(b<?> bVar) {
        this.f11337a = bVar;
        return this;
    }

    public a a(f fVar) {
        this.f11338b = fVar;
        return this;
    }

    public m a() {
        m mVar = this.f11343g;
        if (mVar != null) {
            return mVar;
        }
        this.f11345i.A.a();
        this.f11343g = e();
        g();
        this.f11345i.A.b();
        return this.f11343g;
    }

    public a a(d dVar) {
        this.f11345i = dVar;
        return this;
    }
}
