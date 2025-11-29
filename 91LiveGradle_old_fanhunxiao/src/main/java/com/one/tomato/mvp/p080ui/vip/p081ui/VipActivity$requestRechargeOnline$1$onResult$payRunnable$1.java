package com.one.tomato.mvp.p080ui.vip.p081ui;

import android.app.Activity;
import android.content.Context;
import com.alipay.sdk.app.PayTask;
import com.one.tomato.entity.RechargeOrder;
import com.one.tomato.utils.LogUtil;
import kotlin.TypeCastException;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.vip.ui.VipActivity$requestRechargeOnline$1$onResult$payRunnable$1 */
/* compiled from: VipActivity.kt */
public final class VipActivity$requestRechargeOnline$1$onResult$payRunnable$1 implements Runnable {
    final /* synthetic */ VipActivity$requestRechargeOnline$1 this$0;

    VipActivity$requestRechargeOnline$1$onResult$payRunnable$1(VipActivity$requestRechargeOnline$1 vipActivity$requestRechargeOnline$1) {
        this.this$0 = vipActivity$requestRechargeOnline$1;
    }

    public final void run() {
        Context context = this.this$0.this$0.getMContext();
        if (context != null) {
            PayTask payTask = new PayTask((Activity) context);
            RechargeOrder rechargeOrder = this.this$0.this$0.rechargeOrder;
            LogUtil.m2060i(payTask.payV2(rechargeOrder != null ? rechargeOrder.getSdk_type() : null, true).toString());
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
    }
}
