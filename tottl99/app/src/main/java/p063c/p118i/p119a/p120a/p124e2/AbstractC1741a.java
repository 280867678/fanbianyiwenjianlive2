package p063c.p118i.p119a.p120a.p124e2;

/* renamed from: c.i.a.a.e2.a */
/* loaded from: classes.dex */
public abstract class AbstractC1741a {

    /* renamed from: a */
    private int f7698a;

    /* renamed from: e */
    public final void mo7376e(int i) {
        this.f7698a = i | this.f7698a;
    }

    /* renamed from: f */
    public void mo7377f() {
        this.f7698a = 0;
    }

    /* renamed from: g */
    public final void mo7378g(int i) {
        this.f7698a = (~i) & this.f7698a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: h */
    public final boolean mo7379h(int i) {
        return (this.f7698a & i) == i;
    }

    /* renamed from: i */
    public final boolean mo7380i() {
        return mo7379h(268435456);
    }

    /* renamed from: j */
    public final boolean mo7381j() {
        return mo7379h(Integer.MIN_VALUE);
    }

    /* renamed from: k */
    public final boolean mo7382k() {
        return mo7379h(4);
    }

    /* renamed from: l */
    public final boolean mo7383l() {
        return mo7379h(1);
    }

    /* renamed from: m */
    public final void mo7384m(int i) {
        this.f7698a = i;
    }
}
