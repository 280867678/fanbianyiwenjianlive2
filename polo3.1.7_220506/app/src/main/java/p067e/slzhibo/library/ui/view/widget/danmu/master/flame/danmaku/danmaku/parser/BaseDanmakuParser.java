package p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.parser;

import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuContext;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.DanmakuTimer;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDanmakus;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDisplayer;

/* renamed from: e.t.a.h.f.k.n.a.a.a.b.b.a */
/* loaded from: classes2.dex */
public abstract class BaseDanmakuParser {

    /* renamed from: a */
    public IDataSource<?> f19499a;

    /* renamed from: b */
    public DanmakuTimer f19500b;

    /* renamed from: c */
    public int f19501c;

    /* renamed from: d */
    public int f19502d;

    /* renamed from: e */
    public float f19503e;

    /* renamed from: f */
    public IDanmakus f19504f;

    /* renamed from: g */
    public IDisplayer f19505g;

    /* renamed from: h */
    public DanmakuContext f19506h;

    /* compiled from: BaseDanmakuParser.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.b.b.a$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5870a {
    }

    /* renamed from: a */
    public BaseDanmakuParser mo2284a(IDisplayer mVar) {
        this.f19505g = mVar;
        this.f19501c = mVar.getWidth();
        this.f19502d = mVar.getHeight();
        this.f19503e = mVar.mo2412a();
        mVar.mo2382f();
        this.f19506h.f8466o.m2352a(this.f19501c, this.f19502d, mo2280d());
        this.f19506h.f8466o.m2342b();
        return this;
    }

    /* renamed from: a */
    public BaseDanmakuParser m2283a(AbstractC5870a aVar) {
        return this;
    }

    /* renamed from: b */
    public IDisplayer m2282b() {
        return this.f19505g;
    }

    /* renamed from: c */
    public DanmakuTimer m2281c() {
        return this.f19500b;
    }

    /* renamed from: d */
    public float mo2280d() {
        return 1.0f / (this.f19503e - 0.6f);
    }

    /* renamed from: e */
    public abstract IDanmakus mo2279e();

    /* renamed from: f */
    public void m2278f() {
        m2277g();
    }

    /* renamed from: g */
    public void m2277g() {
        IDataSource<?> bVar = this.f19499a;
        if (bVar != null) {
            bVar.release();
        }
        this.f19499a = null;
    }

    /* renamed from: a */
    public BaseDanmakuParser m2285a(DanmakuTimer fVar) {
        this.f19500b = fVar;
        return this;
    }

    /* renamed from: a */
    public IDanmakus m2287a() {
        IDanmakus lVar = this.f19504f;
        if (lVar != null) {
            return lVar;
        }
        this.f19506h.f8466o.m2354a();
        this.f19504f = mo2279e();
        m2277g();
        this.f19506h.f8466o.m2342b();
        return this.f19504f;
    }

    /* renamed from: a */
    public BaseDanmakuParser m2286a(DanmakuContext danmakuContext) {
        this.f19506h = danmakuContext;
        return this;
    }
}
