package com.one.tomato.mvp.p080ui.vip.p081ui;

import android.text.TextUtils;
import com.one.tomato.entity.RechargeOrder;
import com.one.tomato.entity.RechargeTypeAndMoney;
import com.one.tomato.entity.VipPackage;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.ToastUtil;
import com.totfq.liverr.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.vip.ui.VipActivity$requestRechargeOnline$1 */
/* compiled from: VipActivity.kt */
public final class VipActivity$requestRechargeOnline$1 extends ApiDisposableObserver<RechargeOrder> {
    final /* synthetic */ VipPackage.PayType $type;
    final /* synthetic */ VipActivity this$0;

    VipActivity$requestRechargeOnline$1(VipActivity vipActivity, VipPackage.PayType payType) {
        this.this$0 = vipActivity;
        this.$type = payType;
    }

    public void onResult(RechargeOrder rechargeOrder) {
        this.this$0.hideWaitingDialog();
        this.this$0.rechargeOrder = rechargeOrder;
        if (this.this$0.rechargeOrder != null) {
            RechargeOrder rechargeOrder2 = this.this$0.rechargeOrder;
            String str = null;
            if (!TextUtils.isEmpty(rechargeOrder2 != null ? rechargeOrder2.getUrl() : null)) {
                this.this$0.isGoPay = true;
                if (Intrinsics.areEqual(RechargeTypeAndMoney.RECHARGE_ALIPAY, this.$type.payType)) {
                    RechargeOrder rechargeOrder3 = this.this$0.rechargeOrder;
                    if (!TextUtils.isEmpty(rechargeOrder3 != null ? rechargeOrder3.getSdk() : null)) {
                        RechargeOrder rechargeOrder4 = this.this$0.rechargeOrder;
                        if (!TextUtils.isEmpty(rechargeOrder4 != null ? rechargeOrder4.getSdk_type() : null)) {
                            new Thread(new VipActivity$requestRechargeOnline$1$onResult$payRunnable$1(this)).start();
                            return;
                        }
                    }
                    VipActivity vipActivity = this.this$0;
                    RechargeOrder rechargeOrder5 = vipActivity.rechargeOrder;
                    if (rechargeOrder5 != null) {
                        str = rechargeOrder5.getUrl();
                    }
                    vipActivity.openPayPlatform(str);
                    return;
                }
                VipActivity vipActivity2 = this.this$0;
                RechargeOrder rechargeOrder6 = vipActivity2.rechargeOrder;
                if (rechargeOrder6 != null) {
                    str = rechargeOrder6.getUrl();
                }
                vipActivity2.openPayPlatform(str);
                return;
            }
        }
        ToastUtil.showCenterToast(AppUtil.getString(R.string.recharge_busy));
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        this.this$0.hideWaitingDialog();
    }
}
