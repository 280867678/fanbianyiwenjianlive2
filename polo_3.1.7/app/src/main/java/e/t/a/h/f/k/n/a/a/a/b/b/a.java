package e.t.a.h.f.k.n.a.a.a.b.b;

import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuContext;
import e.t.a.h.f.k.n.a.a.a.b.a.f;
import e.t.a.h.f.k.n.a.a.a.b.a.l;
import e.t.a.h.f.k.n.a.a.a.b.a.m;

/* compiled from: BaseDanmakuParser.java */
/* loaded from: classes2.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public b<?> f13453a;

    /* renamed from: b  reason: collision with root package name */
    public f f13454b;

    /* renamed from: c  reason: collision with root package name */
    public int f13455c;

    /* renamed from: d  reason: collision with root package name */
    public int f13456d;

    /* renamed from: e  reason: collision with root package name */
    public float f13457e;

    /* renamed from: f  reason: collision with root package name */
    public l f13458f;

    /* renamed from: g  reason: collision with root package name */
    public m f13459g;

    /* renamed from: h  reason: collision with root package name */
    public DanmakuContext f13460h;

    /* compiled from: BaseDanmakuParser.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.b.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface AbstractC0149a {
    }

    public a a(m mVar) {
        this.f13459g = mVar;
        this.f13455c = mVar.getWidth();
        this.f13456d = mVar.getHeight();
        this.f13457e = mVar.a();
        mVar.f();
        this.f13460h.o.a(this.f13455c, this.f13456d, d());
        this.f13460h.o.b();
        return this;
    }

    public a a(AbstractC0149a aVar) {
        return this;
    }

    public m b() {
        return this.f13459g;
    }

    public f c() {
        return this.f13454b;
    }

    public float d() {
        return 1.0f / (this.f13457e - 0.6f);
    }

    public abstract l e();

    public void f() {
        g();
    }

    public void g() {
        b<?> bVar = this.f13453a;
        if (bVar != null) {
            bVar.release();
        }
        this.f13453a = null;
    }

    public a a(f fVar) {
        this.f13454b = fVar;
        return this;
    }

    public l a() {
        l lVar = this.f13458f;
        if (lVar != null) {
            return lVar;
        }
        this.f13460h.o.a();
        this.f13458f = e();
        g();
        this.f13460h.o.b();
        return this.f13458f;
    }

    public a a(DanmakuContext danmakuContext) {
        this.f13460h = danmakuContext;
        return this;
    }
}
