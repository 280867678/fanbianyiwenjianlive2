package p063c.p104h.p105a;

import androidx.core.content.C0464b;
import androidx.recyclerview.widget.RecyclerView;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: c.h.a.c */
/* loaded from: classes.dex */
public class C1551c {

    /* renamed from: a */
    private final RecyclerView f6993a;

    /* renamed from: b */
    private final RecyclerView.AbstractC0679h f6994b;

    /* renamed from: c */
    private final C1556f f6995c;

    /* renamed from: d */
    private final boolean f6996d;

    /* renamed from: c.h.a.c$b */
    /* loaded from: classes.dex */
    public static class C1553b {

        /* renamed from: a */
        private RecyclerView.AbstractC0679h f6997a;

        /* renamed from: b */
        private final RecyclerView f6998b;

        /* renamed from: f */
        private int f7002f;

        /* renamed from: c */
        private boolean f6999c = true;

        /* renamed from: d */
        private int f7000d = 10;

        /* renamed from: e */
        private int f7001e = C1550b.f6991a;

        /* renamed from: g */
        private int f7003g = IjkMediaCodecInfo.RANK_MAX;

        /* renamed from: h */
        private int f7004h = 20;

        /* renamed from: i */
        private boolean f7005i = true;

        public C1553b(RecyclerView recyclerView) {
            this.f6998b = recyclerView;
            this.f7002f = C0464b.m25682b(recyclerView.getContext(), C1549a.f6990a);
        }

        /* renamed from: j */
        public C1553b m21465j(RecyclerView.AbstractC0679h abstractC0679h) {
            this.f6997a = abstractC0679h;
            return this;
        }

        /* renamed from: k */
        public C1553b m21464k(int i) {
            this.f7002f = C0464b.m25682b(this.f6998b.getContext(), i);
            return this;
        }

        /* renamed from: l */
        public C1553b m21463l(int i) {
            this.f7000d = i;
            return this;
        }

        /* renamed from: m */
        public C1553b m21462m(int i) {
            this.f7001e = i;
            return this;
        }

        /* renamed from: n */
        public C1551c m21461n() {
            C1551c c1551c = new C1551c(this);
            c1551c.m21475b();
            return c1551c;
        }
    }

    private C1551c(C1553b c1553b) {
        this.f6993a = c1553b.f6998b;
        this.f6994b = c1553b.f6997a;
        C1556f c1556f = new C1556f();
        this.f6995c = c1556f;
        c1556f.m21459a(c1553b.f7000d);
        c1556f.m21458b(c1553b.f7001e);
        c1556f.m21454f(c1553b.f6999c);
        c1556f.m21456d(c1553b.f7002f);
        c1556f.m21457c(c1553b.f7004h);
        c1556f.m21455e(c1553b.f7003g);
        this.f6996d = c1553b.f7005i;
    }

    /* renamed from: a */
    public void m21476a() {
        this.f6993a.setAdapter(this.f6994b);
    }

    /* renamed from: b */
    public void m21475b() {
        this.f6993a.setAdapter(this.f6995c);
        if (this.f6993a.m24718x0() || !this.f6996d) {
            return;
        }
        this.f6993a.setLayoutFrozen(true);
    }
}
