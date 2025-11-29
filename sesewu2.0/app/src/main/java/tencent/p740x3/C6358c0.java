package tencent.p740x3;

import tencent.p740x3.C6615v;

/* renamed from: tencent.x3.c0 */
/* loaded from: classes.dex */
public final class C6358c0 extends AbstractRunnableC6484l2 {

    /* renamed from: a */
    public final /* synthetic */ C6629w f24148a;

    public C6358c0(C6629w wVar) {
        this.f24148a = wVar;
    }

    @Override // tencent.p740x3.AbstractRunnableC6484l2
    /* renamed from: a */
    public final void mo1479a() {
        boolean m = this.f24148a.m1503m();
        C6615v.EnumC6616a o = this.f24148a.m1501o();
        C6629w wVar = this.f24148a;
        if (wVar.f24768k != m || wVar.f24770m != o || wVar.f24769l) {
            wVar.f24768k = m;
            wVar.f24770m = o;
            wVar.f24769l = false;
            C6615v.EnumC6616a o2 = wVar.m1501o();
            C6629w wVar2 = this.f24148a;
            wVar.mo1542e(new C6452i7(wVar, new C6615v(o2, wVar2.f24768k, wVar2.f24771n, wVar2.f24772o, wVar2.f24773p, wVar2.f24774q, wVar2.f24775r, wVar2.f24776s, wVar2.f24777t)));
        }
    }
}
