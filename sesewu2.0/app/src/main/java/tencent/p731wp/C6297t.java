package tencent.p731wp;

import com.qq.ssw.v2.recharge.RechargeActivity;
import tencent.p614t1.AwesomeOneBtnDialog;
import tencent.p645u1.Closure;
import tencent.p703vs.C5964j;

/* compiled from: RechargeActivity.kt */
/* renamed from: tencent.wp.t */
/* loaded from: classes.dex */
public final class C6297t implements Closure {
    public final /* synthetic */ RechargeActivity this$0;

    public C6297t(RechargeActivity rechargeActivity) {
        this.this$0 = rechargeActivity;
    }

    @Override // tencent.p645u1.Closure
    /* renamed from: a */
    public void mo1747a() {
        AwesomeOneBtnDialog hVar = this.this$0.f3107r;
        if (hVar != null) {
            hVar.m3423c();
            this.this$0.finish();
            return;
        }
        C5964j.m2147k("paySuccessDialog");
        throw null;
    }
}
