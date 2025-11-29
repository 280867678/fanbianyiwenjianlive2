package p063c.p118i.p119a.p120a.p124e2;

/* renamed from: c.i.a.a.e2.a */
/* loaded from: classes.dex */
public abstract class AbstractC1759a {

    /* renamed from: a */
    private int f7704a;

    /* renamed from: e */
    public final void m19848e(int i) {
        this.f7704a = i | this.f7704a;
    }

    /* renamed from: f */
    public void mo18113f() {
        this.f7704a = 0;
    }

    /* renamed from: g */
    public final void m19847g(int i) {
        this.f7704a = (~i) & this.f7704a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: h */
    public final boolean m19846h(int i) {
        return (this.f7704a & i) == i;
    }

    /* renamed from: i */
    public final boolean m19845i() {
        return m19846h(268435456);
    }

    /* renamed from: j */
    public final boolean m19844j() {
        return m19846h(Integer.MIN_VALUE);
    }

    /* renamed from: k */
    public final boolean m19843k() {
        return m19846h(4);
    }

    /* renamed from: l */
    public final boolean m19842l() {
        return m19846h(1);
    }

    /* renamed from: m */
    public final void m19841m(int i) {
        this.f7704a = i;
    }
}
