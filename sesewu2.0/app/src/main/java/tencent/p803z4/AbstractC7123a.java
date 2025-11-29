package tencent.p803z4;

/* compiled from: Buffer.java */
/* renamed from: tencent.z4.a */
/* loaded from: classes.dex */
public abstract class AbstractC7123a {

    /* renamed from: a */
    public int f26930a;

    /* renamed from: h */
    public final void m381h(int i) {
        this.f26930a = i | this.f26930a;
    }

    /* renamed from: i */
    public final boolean m380i(int i) {
        return (this.f26930a & i) == i;
    }

    /* renamed from: j */
    public final boolean m379j() {
        return m380i(268435456);
    }

    /* renamed from: k */
    public final boolean m378k() {
        return m380i(Integer.MIN_VALUE);
    }

    /* renamed from: l */
    public final boolean m377l() {
        return m380i(4);
    }

    /* renamed from: m */
    public final boolean m376m() {
        return m380i(1);
    }
}
