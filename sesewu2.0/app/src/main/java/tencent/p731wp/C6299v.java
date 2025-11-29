package tencent.p731wp;

import com.qq.ssw.v2.recharge.RechargeActivity;
import tencent.p614t1.AwesomeTwoBtnDialog;
import tencent.p645u1.Closure;
import tencent.p703vs.C5964j;

/* compiled from: RechargeActivity.kt */
/* renamed from: tencent.wp.v */
/* loaded from: classes.dex */
public final class C6299v implements Closure {
    public final /* synthetic */ RechargeActivity this$0;

    public C6299v(RechargeActivity rechargeActivity) {
        this.this$0 = rechargeActivity;
    }

    @Override // tencent.p645u1.Closure
    /* renamed from: a */
    public void mo1747a() {
        AwesomeTwoBtnDialog jVar = this.this$0.f3109t;
        if (jVar != null) {
            jVar.m3423c();
        } else {
            C5964j.m2147k("waitingPayResultDialog");
            throw null;
        }
    }
}
