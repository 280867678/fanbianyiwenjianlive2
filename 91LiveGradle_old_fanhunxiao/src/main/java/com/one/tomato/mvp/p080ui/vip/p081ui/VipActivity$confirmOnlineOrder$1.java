package com.one.tomato.mvp.p080ui.vip.p081ui;

import com.one.tomato.dialog.CustomAlertDialog;
import com.one.tomato.entity.RechargeOrderConfirm;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.ToastUtil;
import com.totfq.liverr.R;

/* renamed from: com.one.tomato.mvp.ui.vip.ui.VipActivity$confirmOnlineOrder$1 */
/* compiled from: VipActivity.kt */
public final class VipActivity$confirmOnlineOrder$1 extends ApiDisposableObserver<RechargeOrderConfirm> {
    final /* synthetic */ VipActivity this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    VipActivity$confirmOnlineOrder$1(VipActivity vipActivity) {
        this.this$0 = vipActivity;
    }

    public void onResult(RechargeOrderConfirm rechargeOrderConfirm) {
        this.this$0.isGoPay = false;
        this.this$0.isQuery = false;
        this.this$0.hideWaitingDialog();
        if (rechargeOrderConfirm != null && rechargeOrderConfirm.getStatus() == 1) {
            ToastUtil.showCenterToast((int) R.string.recharge_success_message);
            this.this$0.onBackPressed();
        } else if (rechargeOrderConfirm != null && rechargeOrderConfirm.getStatus() == 0) {
            CustomAlertDialog customAlertDialog = new CustomAlertDialog(this.this$0.getMContext());
            customAlertDialog.bottomButtonVisiblity(2);
            customAlertDialog.setTitle(AppUtil.getString(R.string.common_notify));
            customAlertDialog.setMessage(AppUtil.getString(R.string.recharge_order_delay));
            customAlertDialog.setConfirmButton(AppUtil.getString(R.string.common_dialog_ok), new VipActivity$confirmOnlineOrder$1$onResult$1(customAlertDialog));
        } else if (rechargeOrderConfirm != null && rechargeOrderConfirm.getStatus() == 2) {
            ToastUtil.showCenterToast((int) R.string.recharge_fail_message);
            this.this$0.showRechargeFailDialog();
        }
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        this.this$0.hideWaitingDialog();
        this.this$0.isGoPay = false;
        this.this$0.isQuery = false;
        this.this$0.showRechargeFailDialog();
    }
}
