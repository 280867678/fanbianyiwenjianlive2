package p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model;

/* renamed from: e.t.a.h.f.k.n.a.a.a.b.a.g */
/* loaded from: classes2.dex */
public class Duration implements Cloneable {

    /* renamed from: b */
    public long f19350b;

    /* renamed from: c */
    public float f19351c = 1.0f;

    /* renamed from: d */
    public long f19352d;

    public Duration(long j) {
        this.f19350b = j;
        this.f19352d = j;
    }

    /* renamed from: a */
    public void m2446a(long j) {
        this.f19350b = j;
        this.f19352d = ((float) this.f19350b) * this.f19351c;
    }

    /* renamed from: a */
    public void m2447a(float f) {
        if (this.f19351c != f) {
            this.f19351c = f;
            this.f19352d = ((float) this.f19350b) * f;
        }
    }
}
