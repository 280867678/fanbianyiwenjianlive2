package tencent.p731wp;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import com.qq.ssw.v2.recharge.RechargeActivity;
import com.umeng.commonsdk.proguard.TBinaryProtocol;
import tencent.p049at.C0969e;
import tencent.p583s1.outline;
import tencent.p614t1.AwesomeProgressDialog;
import tencent.p614t1.AwesomeTwoBtnDialog;
import tencent.p645u1.Closure;
import tencent.p703vs.C5964j;

/* compiled from: RechargeActivity.kt */
/* renamed from: tencent.wp.u */
/* loaded from: classes.dex */
public final class C6298u implements Closure {
    public final /* synthetic */ RechargeActivity this$0;

    public C6298u(RechargeActivity rechargeActivity) {
        this.this$0 = rechargeActivity;
    }

    @Override // tencent.p645u1.Closure
    /* renamed from: a */
    public void mo1747a() {
        RechargeActivity rechargeActivity = this.this$0;
        String i = C5964j.m2149i("感谢您的支持,\n请在订单有效期内付款.\n充值一般在 1-3 分钟内生效,\n如充值不到账,请联系客服处理,\n请截屏保存当前订单号\n\n", rechargeActivity.f3113x);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(i);
        int h = C0969e.m9844h(i, rechargeActivity.f3113x, 0, false, 6);
        outline.m3620j0(rechargeActivity.f3113x, h, spannableStringBuilder, new ForegroundColorSpan((int) TBinaryProtocol.f4197a), h, 33);
        AwesomeProgressDialog iVar = rechargeActivity.f3106q;
        if (iVar != null) {
            iVar.m3422d(false);
            iVar.m3420f("订单支付状态查询中");
            iVar.m3421e(spannableStringBuilder);
            AwesomeProgressDialog iVar2 = rechargeActivity.f3106q;
            if (iVar2 != null) {
                iVar2.m3419g();
                RechargeActivity.m11371C(this.this$0);
                AwesomeTwoBtnDialog jVar = this.this$0.f3109t;
                if (jVar != null) {
                    jVar.m3423c();
                } else {
                    C5964j.m2147k("waitingPayResultDialog");
                    throw null;
                }
            } else {
                C5964j.m2147k("checkOrderPayStatusDialog");
                throw null;
            }
        } else {
            C5964j.m2147k("checkOrderPayStatusDialog");
            throw null;
        }
    }
}
