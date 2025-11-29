package p063c.p120j.p121a.p122a.p126e2;

/* renamed from: c.j.a.a.e2.a */
/* loaded from: classes.dex */
public abstract class AbstractC1783a {

    /* renamed from: a */
    private int f7732a;

    /* renamed from: e */
    public final void m20855e(int i) {
        this.f7732a = i | this.f7732a;
    }

    /* renamed from: f */
    public void mo19120f() {
        this.f7732a = 0;
    }

    /* renamed from: g */
    public final void m20854g(int i) {
        this.f7732a = (~i) & this.f7732a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: h */
    public final boolean m20853h(int i) {
        return (this.f7732a & i) == i;
    }

    /* renamed from: i */
    public final boolean m20852i() {
        return m20853h(268435456);
    }

    /* renamed from: j */
    public final boolean m20851j() {
        return m20853h(Integer.MIN_VALUE);
    }

    /* renamed from: k */
    public final boolean m20850k() {
        return m20853h(4);
    }

    /* renamed from: l */
    public final boolean m20849l() {
        return m20853h(1);
    }

    /* renamed from: m */
    public final void m20848m(int i) {
        this.f7732a = i;
    }
}
