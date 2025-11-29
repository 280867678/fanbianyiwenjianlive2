package p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller;

import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.AbsDisplayer;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDanmakus;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.parser.BaseDanmakuParser;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.renderer.IRenderer;

/* renamed from: e.t.a.h.f.k.n.a.a.a.a.h */
/* loaded from: classes2.dex */
public interface IDrawTask {

    /* compiled from: IDrawTask.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.a.h$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5856a {
        /* renamed from: a */
        void mo2485a();

        /* renamed from: a */
        void mo2484a(BaseDanmaku dVar);

        /* renamed from: b */
        void mo2483b();

        /* renamed from: b */
        void mo2482b(BaseDanmaku dVar);

        /* renamed from: c */
        void mo2481c();
    }

    /* renamed from: a */
    IRenderer.C5872b mo2494a(AbsDisplayer bVar);

    /* renamed from: a */
    void mo2498a();

    /* renamed from: a */
    void mo2497a(int i);

    /* renamed from: a */
    void mo2496a(long j);

    /* renamed from: a */
    void mo2495a(long j, long j2, long j3);

    /* renamed from: a */
    void mo2493a(BaseDanmaku dVar);

    /* renamed from: a */
    void mo2492a(BaseDanmakuParser aVar);

    /* renamed from: b */
    void mo2491b();

    /* renamed from: b */
    void mo2490b(long j);

    /* renamed from: c */
    IDanmakus mo2488c(long j);

    /* renamed from: c */
    void mo2489c();

    /* renamed from: d */
    void mo2487d();

    /* renamed from: e */
    void mo2486e();

    void prepare();

    void start();
}
