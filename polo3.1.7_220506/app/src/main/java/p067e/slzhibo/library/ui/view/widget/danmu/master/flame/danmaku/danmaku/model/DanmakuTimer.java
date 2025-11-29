package p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model;

/* renamed from: e.t.a.h.f.k.n.a.a.a.b.a.f */
/* loaded from: classes2.dex */
public class DanmakuTimer {

    /* renamed from: a */
    public long f19348a;

    /* renamed from: b */
    public long f19349b;

    /* renamed from: a */
    public long m2449a(long j) {
        return m2448b(this.f19348a + j);
    }

    /* renamed from: b */
    public long m2448b(long j) {
        this.f19349b = j - this.f19348a;
        this.f19348a = j;
        return this.f19349b;
    }

    /* renamed from: a */
    public long m2450a() {
        return this.f19349b;
    }
}
