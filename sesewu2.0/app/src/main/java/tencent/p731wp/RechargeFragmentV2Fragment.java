package tencent.p731wp;

import com.qq.ssw.v2.api.model.VipType;
import tencent.p703vs.C5964j;

/* renamed from: tencent.wp.w */
/* loaded from: classes.dex */
public final class RechargeFragmentV2Fragment implements VipTypeListAdapter.AbstractC6301a {
    public final /* synthetic */ C6300x this$0;

    public RechargeFragmentV2Fragment(C6300x xVar) {
        this.this$0 = xVar;
    }

    @Override // tencent.p731wp.VipTypeListAdapter.AbstractC6301a
    /* renamed from: b */
    public void mo1742b(VipType vipType) {
        C5964j.m2153e(vipType, "selectedItem");
        C6300x xVar = this.this$0;
        int i = C6300x.f23918m0;
        xVar.m1744e1(vipType);
    }
}
