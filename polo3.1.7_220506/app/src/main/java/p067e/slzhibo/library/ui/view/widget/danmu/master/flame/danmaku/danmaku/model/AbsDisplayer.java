package p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model;

import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.BaseCacheStuffer;

/* renamed from: e.t.a.h.f.k.n.a.a.a.b.a.b */
/* loaded from: classes2.dex */
public abstract class AbsDisplayer<T, F> implements IDisplayer {
    /* renamed from: a */
    public abstract void mo2409a(int i);

    /* renamed from: a */
    public abstract void mo2400a(BaseDanmaku dVar, T t, float f, float f2, boolean z);

    /* renamed from: a */
    public abstract void mo2398a(BaseCacheStuffer bVar);

    /* renamed from: a */
    public abstract void mo2397a(T t);

    /* renamed from: b */
    public abstract void mo2394b(float f);

    /* renamed from: b */
    public abstract void mo2390b(boolean z);

    /* renamed from: i */
    public abstract void mo2379i();

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDisplayer
    public boolean isHardwareAccelerated() {
        return false;
    }

    /* renamed from: j */
    public abstract BaseCacheStuffer mo2378j();

    /* renamed from: k */
    public abstract T mo2377k();
}
