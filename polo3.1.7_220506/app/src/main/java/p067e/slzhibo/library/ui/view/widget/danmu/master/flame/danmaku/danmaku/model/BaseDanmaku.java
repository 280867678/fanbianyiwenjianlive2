package p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model;

import android.util.SparseArray;

/* renamed from: e.t.a.h.f.k.n.a.a.a.b.a.d */
/* loaded from: classes2.dex */
public abstract class BaseDanmaku {

    /* renamed from: B */
    public String f19313B;

    /* renamed from: C */
    public boolean f19314C;

    /* renamed from: D */
    public DanmakuTimer f19315D;

    /* renamed from: a */
    public long f19322a;

    /* renamed from: b */
    public long f19323b;

    /* renamed from: c */
    public CharSequence f19324c;

    /* renamed from: d */
    public String[] f19325d;

    /* renamed from: e */
    public Object f19326e;

    /* renamed from: f */
    public int f19327f;

    /* renamed from: g */
    public float f19328g;

    /* renamed from: h */
    public float f19329h;

    /* renamed from: i */
    public int f19330i;

    /* renamed from: q */
    public Duration f19338q;

    /* renamed from: r */
    public int f19339r;

    /* renamed from: s */
    public int f19340s;

    /* renamed from: x */
    public IDrawingCache<?> f19345x;

    /* renamed from: y */
    public boolean f19346y;

    /* renamed from: z */
    public boolean f19347z;

    /* renamed from: j */
    public int f19331j = 0;

    /* renamed from: k */
    public float f19332k = -1.0f;

    /* renamed from: l */
    public int f19333l = 0;

    /* renamed from: m */
    public int f19334m = 0;

    /* renamed from: n */
    public byte f19335n = 0;

    /* renamed from: o */
    public float f19336o = -1.0f;

    /* renamed from: p */
    public float f19337p = -1.0f;

    /* renamed from: t */
    public int f19341t = 0;

    /* renamed from: u */
    public int f19342u = 0;

    /* renamed from: v */
    public int f19343v = 0;

    /* renamed from: w */
    public int f19344w = -1;

    /* renamed from: A */
    public int f19312A = 0;

    /* renamed from: E */
    public int f19316E = AlphaValue.f19310a;

    /* renamed from: F */
    public int f19317F = 0;

    /* renamed from: G */
    public int f19318G = -1;

    /* renamed from: H */
    public GlobalFlagValues f19319H = null;

    /* renamed from: I */
    public int f19320I = 0;

    /* renamed from: J */
    public int f19321J = -1;

    public BaseDanmaku() {
        new SparseArray();
    }

    /* renamed from: a */
    public int m2471a(IDisplayer mVar) {
        return mVar.mo2392b(this);
    }

    /* renamed from: a */
    public abstract void mo2429a(IDisplayer mVar, float f, float f2);

    /* renamed from: a */
    public abstract float[] mo2428a(IDisplayer mVar, long j);

    /* renamed from: b */
    public void m2466b(IDisplayer mVar, boolean z) {
        mVar.mo2391b(this, z);
        this.f19344w = this.f19319H.f19364f;
    }

    /* renamed from: c */
    public abstract float mo2424c();

    /* renamed from: c */
    public void m2465c(long j) {
        this.f19322a = j;
        this.f19323b = 0L;
    }

    /* renamed from: d */
    public IDrawingCache<?> m2464d() {
        return this.f19345x;
    }

    /* renamed from: e */
    public long m2462e() {
        return this.f19338q.f19352d;
    }

    /* renamed from: f */
    public abstract float mo2423f();

    /* renamed from: g */
    public abstract float mo2422g();

    /* renamed from: h */
    public long m2461h() {
        return this.f19322a;
    }

    /* renamed from: i */
    public DanmakuTimer m2460i() {
        return this.f19315D;
    }

    /* renamed from: j */
    public abstract float mo2421j();

    /* renamed from: k */
    public abstract int mo2420k();

    /* renamed from: l */
    public boolean m2459l() {
        if (this.f19318G == this.f19319H.f19361c) {
            return true;
        }
        this.f19317F = 0;
        return false;
    }

    /* renamed from: m */
    public boolean m2458m() {
        return this.f19318G == this.f19319H.f19361c && this.f19317F != 0;
    }

    /* renamed from: n */
    public boolean m2457n() {
        DanmakuTimer fVar = this.f19315D;
        return fVar == null || fVar.f19348a < m2474a();
    }

    /* renamed from: o */
    public boolean m2456o() {
        return this.f19336o > -1.0f && this.f19337p > -1.0f && this.f19342u == this.f19319H.f19359a;
    }

    /* renamed from: p */
    public boolean m2455p() {
        GlobalFlagValues jVar = this.f19319H;
        if (jVar != null && jVar.f19363e == this.f19343v) {
            return this.f19323b != 0;
        }
        this.f19323b = 0L;
        return false;
    }

    /* renamed from: q */
    public boolean m2454q() {
        DanmakuTimer fVar = this.f19315D;
        return fVar == null || m2473a(fVar.f19348a);
    }

    /* renamed from: r */
    public boolean m2453r() {
        return this.f19344w == this.f19319H.f19364f;
    }

    /* renamed from: s */
    public boolean mo2451s() {
        return this.f19340s == 1 && this.f19341t == this.f19319H.f19360b;
    }

    /* renamed from: t */
    public boolean m2452t() {
        DanmakuTimer fVar = this.f19315D;
        return fVar == null || m2467b(fVar.f19348a);
    }

    /* renamed from: a */
    public void mo2427a(IDisplayer mVar, boolean z) {
        mVar.mo2399a(this, z);
        this.f19342u = this.f19319H.f19359a;
    }

    /* renamed from: d */
    public void m2463d(long j) {
        this.f19323b = j;
        this.f19343v = this.f19319H.f19363e;
    }

    /* renamed from: b */
    public boolean m2467b(long j) {
        return j - m2474a() >= this.f19338q.f19352d;
    }

    /* renamed from: a */
    public boolean m2473a(long j) {
        long a = j - m2474a();
        return a <= 0 || a >= this.f19338q.f19352d;
    }

    /* renamed from: b */
    public int m2468b() {
        return this.f19316E;
    }

    /* renamed from: a */
    public void m2469a(boolean z) {
        if (z) {
            this.f19341t = this.f19319H.f19360b;
            this.f19340s = 1;
            return;
        }
        this.f19340s = 0;
    }

    /* renamed from: a */
    public void m2472a(DanmakuTimer fVar) {
        this.f19315D = fVar;
    }

    /* renamed from: a */
    public void m2470a(Object obj) {
        this.f19326e = obj;
    }

    /* renamed from: a */
    public long m2474a() {
        GlobalFlagValues jVar = this.f19319H;
        if (jVar != null && jVar.f19363e == this.f19343v) {
            return this.f19322a + this.f19323b;
        }
        this.f19323b = 0L;
        return this.f19322a;
    }
}
