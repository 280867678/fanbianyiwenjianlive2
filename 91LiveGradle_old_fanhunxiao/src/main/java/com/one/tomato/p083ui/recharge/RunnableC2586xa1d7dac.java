package com.one.tomato.p083ui.recharge;

import android.app.Activity;
import android.content.Context;
import com.alipay.sdk.app.PayTask;
import com.one.tomato.entity.RechargeOrder;
import com.one.tomato.utils.LogUtil;
import kotlin.TypeCastException;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.ui.recharge.RechargeFragment$startRechargeWithOnline$1$onResult$payRunnable$1 */
/* compiled from: RechargeFragment.kt */
public final class RunnableC2586xa1d7dac implements Runnable {
    final /* synthetic */ RechargeFragment$startRechargeWithOnline$1 this$0;

    RunnableC2586xa1d7dac(RechargeFragment$startRechargeWithOnline$1 rechargeFragment$startRechargeWithOnline$1) {
        this.this$0 = rechargeFragment$startRechargeWithOnline$1;
    }

    public final void run() {
        Context context = this.this$0.this$0.getMContext();
        if (context != null) {
            PayTask payTask = new PayTask((Activity) context);
            RechargeOrder rechargeOrder = this.this$0.this$0.rechargeOrder;
            LogUtil.m2060i(payTask.payV2(rechargeOrder != null ? rechargeOrder.getSdk() : null, true).toString());
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
    }
}
