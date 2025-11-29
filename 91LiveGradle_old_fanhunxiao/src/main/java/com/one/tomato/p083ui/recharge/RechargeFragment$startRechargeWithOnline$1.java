package com.one.tomato.p083ui.recharge;

import android.text.TextUtils;
import com.one.tomato.entity.RechargeOrder;
import com.one.tomato.entity.RechargeTypeAndMoney;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.ToastUtil;
import com.totfq.liverr.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.ui.recharge.RechargeFragment$startRechargeWithOnline$1 */
/* compiled from: RechargeFragment.kt */
public final class RechargeFragment$startRechargeWithOnline$1 extends ApiDisposableObserver<RechargeOrder> {
    final /* synthetic */ RechargeTypeAndMoney $rechargeTypeAndMoney;
    final /* synthetic */ RechargeFragment this$0;

    RechargeFragment$startRechargeWithOnline$1(RechargeFragment rechargeFragment, RechargeTypeAndMoney rechargeTypeAndMoney) {
        this.this$0 = rechargeFragment;
        this.$rechargeTypeAndMoney = rechargeTypeAndMoney;
    }

    public void onResult(RechargeOrder rechargeOrder) {
        Intrinsics.checkParameterIsNotNull(rechargeOrder, "bean");
        this.this$0.hideWaitingDialog();
        this.this$0.rechargeOrder = rechargeOrder;
        if (this.this$0.rechargeOrder != null) {
            RechargeOrder rechargeOrder2 = this.this$0.rechargeOrder;
            String str = null;
            if (!TextUtils.isEmpty(rechargeOrder2 != null ? rechargeOrder2.getUrl() : null)) {
                this.this$0.isGoPay = true;
                if (Intrinsics.areEqual(RechargeTypeAndMoney.RECHARGE_ALIPAY, this.$rechargeTypeAndMoney.payMethod)) {
                    RechargeOrder rechargeOrder3 = this.this$0.rechargeOrder;
                    if (!TextUtils.isEmpty(rechargeOrder3 != null ? rechargeOrder3.getSdk() : null)) {
                        RechargeOrder rechargeOrder4 = this.this$0.rechargeOrder;
                        if (!TextUtils.isEmpty(rechargeOrder4 != null ? rechargeOrder4.getSdk_type() : null)) {
                            new Thread(new RunnableC2586xa1d7dac(this)).start();
                            return;
                        }
                    }
                    RechargeFragment rechargeFragment = this.this$0;
                    RechargeOrder rechargeOrder5 = rechargeFragment.rechargeOrder;
                    if (rechargeOrder5 != null) {
                        str = rechargeOrder5.getUrl();
                    }
                    rechargeFragment.openPayPlatform(str);
                    return;
                }
                RechargeFragment rechargeFragment2 = this.this$0;
                RechargeOrder rechargeOrder6 = rechargeFragment2.rechargeOrder;
                if (rechargeOrder6 != null) {
                    str = rechargeOrder6.getUrl();
                }
                rechargeFragment2.openPayPlatform(str);
                return;
            }
        }
        ToastUtil.showCenterToast(AppUtil.getString(R.string.recharge_busy));
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        Intrinsics.checkParameterIsNotNull(responseThrowable, "e");
        this.this$0.hideWaitingDialog();
    }
}
