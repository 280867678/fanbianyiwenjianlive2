package p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android;

import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuContext;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.Duration;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.FBDanmaku;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.FTDanmaku;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDisplayer;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.L2RDanmaku;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.R2LDanmaku;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.SpecialDanmaku;

/* renamed from: e.t.a.h.f.k.n.a.a.a.b.a.r.d */
/* loaded from: classes2.dex */
public class DanmakuFactory {

    /* renamed from: a */
    public int f19457a = 0;

    /* renamed from: b */
    public int f19458b = 0;

    /* renamed from: c */
    public SpecialDanmaku.C5866c f19459c = null;

    /* renamed from: d */
    public float f19460d = 1.0f;

    /* renamed from: e */
    public long f19461e = 3800;

    /* renamed from: f */
    public long f19462f = 4000;

    /* renamed from: g */
    public Duration f19463g;

    /* renamed from: h */
    public Duration f19464h;

    /* renamed from: i */
    public Duration f19465i;

    /* renamed from: j */
    public IDisplayer f19466j;

    /* renamed from: k */
    public DanmakuContext f19467k;

    /* renamed from: c */
    public static DanmakuFactory m2340c() {
        return new DanmakuFactory();
    }

    /* renamed from: a */
    public void m2354a() {
        this.f19466j = null;
        this.f19458b = 0;
        this.f19457a = 0;
        this.f19463g = null;
        this.f19464h = null;
        this.f19465i = null;
        this.f19462f = 4000L;
    }

    /* renamed from: b */
    public final synchronized void m2341b(int i, int i2, float f, float f2) {
        if (this.f19459c != null) {
            this.f19459c.m2414a(i, i2, f, f2);
        }
    }

    /* renamed from: b */
    public void m2342b() {
        Duration gVar = this.f19463g;
        long j = 0;
        long j2 = gVar == null ? 0L : gVar.f19352d;
        Duration gVar2 = this.f19464h;
        long j3 = gVar2 == null ? 0L : gVar2.f19352d;
        Duration gVar3 = this.f19465i;
        if (gVar3 != null) {
            j = gVar3.f19352d;
        }
        this.f19462f = Math.max(j2, j3);
        this.f19462f = Math.max(this.f19462f, j);
        this.f19462f = Math.max(3800L, this.f19462f);
        this.f19462f = Math.max(this.f19461e, this.f19462f);
    }

    /* renamed from: a */
    public void m2346a(DanmakuContext danmakuContext) {
        this.f19467k = danmakuContext;
        this.f19466j = danmakuContext.m14131a();
        m2347a(1, danmakuContext);
    }

    /* renamed from: a */
    public BaseDanmaku m2351a(int i) {
        return m2347a(i, this.f19467k);
    }

    /* renamed from: a */
    public BaseDanmaku m2347a(int i, DanmakuContext danmakuContext) {
        if (danmakuContext == null) {
            return null;
        }
        this.f19467k = danmakuContext;
        this.f19466j = danmakuContext.m14131a();
        return m2348a(i, this.f19466j.getWidth(), this.f19466j.getHeight(), this.f19460d, danmakuContext.f8455d);
    }

    /* renamed from: a */
    public BaseDanmaku m2348a(int i, int i2, int i3, float f, float f2) {
        return m2350a(i, i2, i3, f, f2);
    }

    /* renamed from: a */
    public BaseDanmaku m2350a(int i, float f, float f2, float f3, float f4) {
        float f5;
        int i2 = this.f19457a;
        int i3 = this.f19458b;
        boolean a = m2352a(f, f2, f3);
        Duration gVar = this.f19463g;
        if (gVar == null) {
            this.f19463g = new Duration(this.f19461e);
            this.f19463g.m2447a(f4);
        } else if (a) {
            gVar.m2446a(this.f19461e);
        }
        if (this.f19464h == null) {
            this.f19464h = new Duration(3800L);
        }
        float f6 = 1.0f;
        if (!a || f <= 0.0f) {
            f5 = 1.0f;
        } else {
            m2342b();
            if (i2 <= 0 || i3 <= 0) {
                f5 = 1.0f;
            } else {
                f6 = f / i2;
                f5 = f2 / i3;
            }
            int i4 = (int) f;
            int i5 = (int) f2;
            m2349a(i4, i5, f6, f5);
            if (f2 > 0.0f) {
                m2341b(i4, i5, f6, f5);
            }
        }
        if (i == 1) {
            return new R2LDanmaku(this.f19463g);
        }
        if (i == 4) {
            return new FBDanmaku(this.f19464h);
        }
        if (i == 5) {
            return new FTDanmaku(this.f19464h);
        }
        if (i == 6) {
            return new L2RDanmaku(this.f19463g);
        }
        if (i != 7) {
            return null;
        }
        SpecialDanmaku qVar = new SpecialDanmaku();
        m2349a((int) f, (int) f2, f6, f5);
        qVar.m2426a(this.f19459c);
        return qVar;
    }

    /* renamed from: a */
    public final void m2349a(int i, int i2, float f, float f2) {
        if (this.f19459c == null) {
            this.f19459c = new SpecialDanmaku.C5866c(i, i2, f, f2);
        }
        this.f19459c.m2414a(i, i2, f, f2);
    }

    /* renamed from: a */
    public boolean m2352a(float f, float f2, float f3) {
        int i = (int) f;
        if (this.f19457a == i && this.f19458b == ((int) f2) && this.f19460d == f3) {
            return false;
        }
        this.f19461e = ((f * f3) / 682.0f) * 3800.0f;
        this.f19461e = Math.min(9000L, this.f19461e);
        this.f19461e = Math.max(4000L, this.f19461e);
        this.f19457a = i;
        this.f19458b = (int) f2;
        this.f19460d = f3;
        return true;
    }

    /* renamed from: a */
    public void m2353a(float f) {
        Duration gVar = this.f19463g;
        if (gVar != null && this.f19464h != null) {
            gVar.m2447a(f);
            m2342b();
        }
    }

    /* renamed from: a */
    public void m2344a(BaseDanmaku dVar, float f, float f2, float f3, float f4, long j, long j2, float f5, float f6) {
        if (dVar.mo2420k() == 7) {
            ((SpecialDanmaku) dVar).m2432a(f * f5, f2 * f6, f3 * f5, f4 * f6, j, j2);
            m2345a(dVar);
        }
    }

    /* renamed from: a */
    public void m2343a(BaseDanmaku dVar, int i, int i2, long j) {
        if (dVar.mo2420k() == 7) {
            ((SpecialDanmaku) dVar).m2431a(i, i2, j);
            m2345a(dVar);
        }
    }

    /* renamed from: a */
    public final void m2345a(BaseDanmaku dVar) {
        Duration gVar;
        Duration gVar2 = this.f19465i;
        if (gVar2 == null || ((gVar = dVar.f19338q) != null && gVar.f19352d > gVar2.f19352d)) {
            this.f19465i = dVar.f19338q;
            m2342b();
        }
    }
}
