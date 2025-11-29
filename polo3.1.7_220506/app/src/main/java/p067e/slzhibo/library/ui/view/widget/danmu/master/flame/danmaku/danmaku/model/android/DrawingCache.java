package p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android;

import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDrawingCache;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.objectpool.Poolable;

/* renamed from: e.t.a.h.f.k.n.a.a.a.b.a.r.f */
/* loaded from: classes2.dex */
public class DrawingCache implements IDrawingCache<DrawingCacheHolder>, Poolable<DrawingCache> {

    /* renamed from: c */
    public DrawingCache f19480c;

    /* renamed from: d */
    public boolean f19481d;

    /* renamed from: b */
    public int f19479b = 0;

    /* renamed from: e */
    public int f19482e = 0;

    /* renamed from: a */
    public final DrawingCacheHolder f19478a = new DrawingCacheHolder();

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDrawingCache
    /* renamed from: b */
    public synchronized void mo2324b() {
        this.f19482e--;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDrawingCache
    /* renamed from: c */
    public int mo2323c() {
        return this.f19478a.f19487e;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDrawingCache
    /* renamed from: d */
    public synchronized boolean mo2322d() {
        return this.f19482e > 0;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDrawingCache
    public void destroy() {
        DrawingCacheHolder gVar = this.f19478a;
        if (gVar != null) {
            gVar.m2319a();
        }
        this.f19479b = 0;
        this.f19482e = 0;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDrawingCache
    /* renamed from: e */
    public int mo2321e() {
        return this.f19478a.f19486d;
    }

    /* renamed from: g */
    public synchronized void m2320g() {
        this.f19482e++;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDrawingCache
    public int size() {
        return this.f19479b;
    }

    /* renamed from: a */
    public void m2326a(int i, int i2, int i3, boolean z, int i4) {
        this.f19478a.m2317a(i, i2, i3, z, i4);
        this.f19479b = this.f19478a.f19484b.getRowBytes() * this.f19478a.f19484b.getHeight();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.p376s.Poolable
    /* renamed from: f */
    public DrawingCache mo2292f() {
        return this.f19480c;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDrawingCache
    public DrawingCacheHolder get() {
        DrawingCacheHolder gVar = this.f19478a;
        if (gVar.f19484b == null) {
            return null;
        }
        return gVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo2294a(DrawingCache fVar) {
        this.f19480c = fVar;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.p376s.Poolable
    /* renamed from: a */
    public boolean mo2295a() {
        return this.f19481d;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.p376s.Poolable
    /* renamed from: a */
    public void mo2293a(boolean z) {
        this.f19481d = z;
    }
}
