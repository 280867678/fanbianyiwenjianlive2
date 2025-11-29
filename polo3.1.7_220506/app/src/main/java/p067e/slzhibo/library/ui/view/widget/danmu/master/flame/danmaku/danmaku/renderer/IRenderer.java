package p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.renderer;

import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.AbstractC5857k;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.DanmakuTimer;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDanmakus;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDisplayer;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.Danmakus;

/* renamed from: e.t.a.h.f.k.n.a.a.a.b.c.a */
/* loaded from: classes2.dex */
public interface IRenderer {

    /* compiled from: IRenderer.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.b.c.a$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5871a {
        /* renamed from: a */
        void mo2276a(BaseDanmaku dVar);
    }

    /* renamed from: a */
    void mo2269a();

    /* renamed from: a */
    void mo2268a(AbstractC5857k kVar);

    /* renamed from: a */
    void mo2267a(IDisplayer mVar, IDanmakus lVar, long j, C5872b bVar);

    /* renamed from: a */
    void mo2265a(boolean z);

    /* renamed from: b */
    void mo2263b(boolean z);

    void clear();

    void release();

    void setOnDanmakuShownListener(AbstractC5871a aVar);

    /* compiled from: IRenderer.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.b.c.a$b */
    /* loaded from: classes2.dex */
    public static class C5872b {

        /* renamed from: a */
        public boolean f19507a;

        /* renamed from: c */
        public int f19509c;

        /* renamed from: d */
        public int f19510d;

        /* renamed from: e */
        public BaseDanmaku f19511e;

        /* renamed from: f */
        public int f19512f;

        /* renamed from: g */
        public int f19513g;

        /* renamed from: h */
        public int f19514h;

        /* renamed from: i */
        public int f19515i;

        /* renamed from: j */
        public int f19516j;

        /* renamed from: k */
        public int f19517k;

        /* renamed from: l */
        public int f19518l;

        /* renamed from: m */
        public long f19519m;

        /* renamed from: n */
        public long f19520n;

        /* renamed from: o */
        public long f19521o;

        /* renamed from: p */
        public boolean f19522p;

        /* renamed from: q */
        public long f19523q;

        /* renamed from: r */
        public long f19524r;

        /* renamed from: s */
        public long f19525s;

        /* renamed from: u */
        public boolean f19527u;

        /* renamed from: b */
        public DanmakuTimer f19508b = new DanmakuTimer();

        /* renamed from: t */
        public IDanmakus f19526t = new Danmakus(4);

        /* renamed from: a */
        public int m2274a(int i) {
            this.f19517k += i;
            return this.f19517k;
        }

        /* renamed from: b */
        public void m2270b() {
            this.f19518l = this.f19517k;
            this.f19517k = 0;
            this.f19516j = 0;
            this.f19515i = 0;
            this.f19514h = 0;
            this.f19513g = 0;
            this.f19512f = 0;
            this.f19519m = 0L;
            this.f19521o = 0L;
            this.f19520n = 0L;
            this.f19523q = 0L;
            this.f19522p = false;
            synchronized (this) {
                this.f19526t.clear();
            }
        }

        /* renamed from: a */
        public int m2273a(int i, int i2) {
            if (i == 1) {
                this.f19512f += i2;
                return this.f19512f;
            } else if (i == 4) {
                this.f19515i += i2;
                return this.f19515i;
            } else if (i == 5) {
                this.f19514h += i2;
                return this.f19514h;
            } else if (i == 6) {
                this.f19513g += i2;
                return this.f19513g;
            } else if (i != 7) {
                return 0;
            } else {
                this.f19516j += i2;
                return this.f19516j;
            }
        }

        /* renamed from: a */
        public void m2271a(C5872b bVar) {
            if (bVar != null) {
                this.f19518l = bVar.f19518l;
                this.f19512f = bVar.f19512f;
                this.f19513g = bVar.f19513g;
                this.f19514h = bVar.f19514h;
                this.f19515i = bVar.f19515i;
                this.f19516j = bVar.f19516j;
                this.f19517k = bVar.f19517k;
                this.f19519m = bVar.f19519m;
                this.f19520n = bVar.f19520n;
                this.f19521o = bVar.f19521o;
                this.f19522p = bVar.f19522p;
                this.f19523q = bVar.f19523q;
                this.f19524r = bVar.f19524r;
                this.f19525s = bVar.f19525s;
            }
        }

        /* renamed from: a */
        public void m2272a(BaseDanmaku dVar) {
            if (!this.f19527u) {
                this.f19526t.mo2327c(dVar);
            }
        }

        /* renamed from: a */
        public IDanmakus m2275a() {
            IDanmakus lVar;
            this.f19527u = true;
            synchronized (this) {
                lVar = this.f19526t;
                this.f19526t = new Danmakus(4);
            }
            this.f19527u = false;
            return lVar;
        }
    }
}
