package tencent.p316jd;

import com.qq.ssw.v2.api.model.VipType;
import tencent.p703vs.C5964j;
import tencent.p731wp.VipTypeListAdapter;

/* compiled from: SelfDashboardFragment.kt */
/* renamed from: tencent.jd.t0 */
/* loaded from: classes.dex */
public final class C2680t0 implements VipTypeListAdapter.AbstractC6301a {
    public final /* synthetic */ SelfDashboardFragment this$0;

    public C2680t0(SelfDashboardFragment s0Var) {
        this.this$0 = s0Var;
    }

    @Override // tencent.p731wp.VipTypeListAdapter.AbstractC6301a
    /* renamed from: b */
    public void mo1742b(VipType vipType) {
        C5964j.m2153e(vipType, "selectedItem");
        SelfDashboardFragment s0Var = this.this$0;
        s0Var.f11814i0 = vipType;
        s0Var.m7720d1();
    }
}
