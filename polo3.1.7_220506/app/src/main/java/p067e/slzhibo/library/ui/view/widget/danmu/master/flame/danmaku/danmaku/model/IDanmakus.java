package p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model;

import java.util.Comparator;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.util.DanmakuUtils;

/* renamed from: e.t.a.h.f.k.n.a.a.a.b.a.l */
/* loaded from: classes2.dex */
public interface IDanmakus {

    /* compiled from: IDanmakus.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.b.a.l$a */
    /* loaded from: classes2.dex */
    public static class C5858a implements Comparator<BaseDanmaku> {

        /* renamed from: b */
        public boolean f19365b;

        public C5858a(boolean z) {
            m2435a(z);
        }

        /* renamed from: a */
        public void m2435a(boolean z) {
            this.f19365b = z;
        }

        /* renamed from: a */
        public int mo2434a(BaseDanmaku dVar, BaseDanmaku dVar2) {
            if (!this.f19365b || !DanmakuUtils.m2237b(dVar, dVar2)) {
                return DanmakuUtils.m2242a(dVar, dVar2);
            }
            return 0;
        }
    }

    /* compiled from: IDanmakus.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.b.a.l$b */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC5859b<Progress, Result> {
        /* renamed from: a */
        public abstract int mo2219a(Progress progress);

        /* renamed from: a */
        public void mo2258a() {
        }

        /* renamed from: b */
        public void mo2249b() {
        }
    }

    /* compiled from: IDanmakus.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.b.a.l$c */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC5860c<Progress> extends AbstractC5859b<Progress, Void> {
    }

    /* compiled from: IDanmakus.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.b.a.l$d */
    /* loaded from: classes2.dex */
    public static class C5861d extends C5858a {
        public C5861d(boolean z) {
            super(z);
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDanmakus.C5858a
        /* renamed from: a */
        public int compare(BaseDanmaku dVar, BaseDanmaku dVar2) {
            return super.mo2434a(dVar, dVar2);
        }
    }

    /* compiled from: IDanmakus.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.b.a.l$e */
    /* loaded from: classes2.dex */
    public static class C5862e extends C5858a {
        public C5862e(boolean z) {
            super(z);
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDanmakus.C5858a
        /* renamed from: a */
        public int compare(BaseDanmaku dVar, BaseDanmaku dVar2) {
            if (!this.f19365b || !DanmakuUtils.m2237b(dVar, dVar2)) {
                return Float.compare(dVar.mo2421j(), dVar2.mo2421j());
            }
            return 0;
        }
    }

    /* compiled from: IDanmakus.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.b.a.l$f */
    /* loaded from: classes2.dex */
    public static class C5863f extends C5858a {
        public C5863f(boolean z) {
            super(z);
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDanmakus.C5858a
        /* renamed from: a */
        public int compare(BaseDanmaku dVar, BaseDanmaku dVar2) {
            if (!this.f19365b || !DanmakuUtils.m2237b(dVar, dVar2)) {
                return Float.compare(dVar2.mo2421j(), dVar.mo2421j());
            }
            return 0;
        }
    }

    /* renamed from: a */
    BaseDanmaku mo2339a();

    /* renamed from: a */
    IDanmakus mo2338a(long j, long j2);

    /* renamed from: a */
    void mo2336a(AbstractC5859b<? super BaseDanmaku, ?> bVar);

    /* renamed from: a */
    boolean mo2337a(BaseDanmaku dVar);

    /* renamed from: b */
    IDanmakus mo2332b(long j, long j2);

    /* renamed from: b */
    Object mo2333b();

    /* renamed from: b */
    void mo2330b(AbstractC5859b<? super BaseDanmaku, ?> bVar);

    /* renamed from: b */
    boolean mo2331b(BaseDanmaku dVar);

    /* renamed from: c */
    BaseDanmaku mo2329c();

    /* renamed from: c */
    boolean mo2327c(BaseDanmaku dVar);

    void clear();

    boolean isEmpty();

    int size();
}
