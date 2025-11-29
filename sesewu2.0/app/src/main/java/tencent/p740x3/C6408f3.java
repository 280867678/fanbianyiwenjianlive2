package tencent.p740x3;

import tencent.p740x3.AbstractC6434h3;

/* renamed from: tencent.x3.f3 */
/* loaded from: classes.dex */
public final class C6408f3 implements AbstractC6434h3 {

    /* renamed from: m */
    public int f24230m = 0;

    @Override // tencent.p740x3.AbstractC6434h3
    /* renamed from: a */
    public final AbstractC6434h3.C6435a mo1575a(AbstractC6642w6 w6Var) {
        if (w6Var.mo1464a().equals(EnumC6626v6.FLUSH_FRAME)) {
            return new AbstractC6434h3.C6435a(AbstractC6434h3.EnumC6436b.DO_NOT_DROP, new C6409f4(new C6420g4(this.f24230m)));
        }
        if (!w6Var.mo1464a().equals(EnumC6626v6.ANALYTICS_ERROR)) {
            return AbstractC6434h3.f24268a;
        }
        if (EnumC6614u7.UNCAUGHT_EXCEPTION_ID.f24680c.equals(((C6639w3) w6Var.mo1489f()).f24799c)) {
            return AbstractC6434h3.f24268a;
        }
        int i = this.f24230m;
        this.f24230m = i + 1;
        if (i >= 50) {
            return AbstractC6434h3.f24274g;
        }
        return AbstractC6434h3.f24268a;
    }

    @Override // tencent.p740x3.AbstractC6434h3
    /* renamed from: a */
    public final void mo1576a() {
        this.f24230m = 0;
    }
}
