package tencent.p731wp;

import com.qq.ssw.v2.api.model.BillingWayConfig;
import com.qq.ssw.v2.api.model.PayConfigKt;
import com.qq.ssw.v2.recharge.RechargeActivity;
import tencent.p614t1.AwesomeEditTextTwoBtnDialog;
import tencent.p614t1.AwesomeProgressDialog;
import tencent.p703vs.C5964j;

/* compiled from: RechargeActivity.kt */
/* renamed from: tencent.wp.r */
/* loaded from: classes.dex */
public final class C6295r implements AwesomeEditTextTwoBtnDialog.AbstractC5391a {
    public final /* synthetic */ RechargeActivity this$0;

    public C6295r(RechargeActivity rechargeActivity) {
        this.this$0 = rechargeActivity;
    }

    @Override // tencent.p614t1.AwesomeEditTextTwoBtnDialog.AbstractC5391a
    /* renamed from: a */
    public void mo1748a(String str) {
        C5964j.m2153e(str, "editTextContent");
        AwesomeProgressDialog iVar = this.this$0.f3105p;
        if (iVar != null) {
            iVar.m3419g();
            this.this$0.m11367G(new BillingWayConfig(0, 0, PayConfigKt.getPAY_WAY_CODE(), PayConfigKt.getPAY_WAY_CODE()), str);
            return;
        }
        C5964j.m2147k("makeOrderLoadingDialog");
        throw null;
    }
}
