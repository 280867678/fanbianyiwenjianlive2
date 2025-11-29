package p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p372a;

import p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDanmakus;

/* renamed from: e.t.a.h.f.k.n.a.a.a.a.f */
/* loaded from: classes2.dex */
public interface IDanmakuView {

    /* compiled from: IDanmakuView.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.a.f$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5855a {
        /* renamed from: a */
        boolean mo2504a(IDanmakuView fVar);

        /* renamed from: a */
        boolean mo2503a(IDanmakus lVar);

        /* renamed from: b */
        boolean mo2502b(IDanmakus lVar);
    }

    IDanmakus getCurrentVisibleDanmakus();

    AbstractC5855a getOnDanmakuClickListener();

    float getXOff();

    float getYOff();

    void setOnDanmakuClickListener(AbstractC5855a aVar);
}
