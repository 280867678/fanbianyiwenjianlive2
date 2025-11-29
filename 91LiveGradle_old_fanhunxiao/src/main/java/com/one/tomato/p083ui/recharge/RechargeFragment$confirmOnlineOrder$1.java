package com.one.tomato.p083ui.recharge;

import android.support.p002v4.app.FragmentActivity;
import com.one.tomato.dialog.CustomAlertDialog;
import com.one.tomato.entity.RechargeOrderConfirm;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.ToastUtil;
import com.totfq.liverr.R;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.ui.recharge.RechargeFragment$confirmOnlineOrder$1 */
/* compiled from: RechargeFragment.kt */
public final class RechargeFragment$confirmOnlineOrder$1 extends ApiDisposableObserver<RechargeOrderConfirm> {
    final /* synthetic */ RechargeFragment this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    RechargeFragment$confirmOnlineOrder$1(RechargeFragment rechargeFragment) {
        this.this$0 = rechargeFragment;
    }

    public void onResult(RechargeOrderConfirm rechargeOrderConfirm) {
        Intrinsics.checkParameterIsNotNull(rechargeOrderConfirm, "confirm");
        this.this$0.isGoPay = false;
        this.this$0.isQuery = false;
        this.this$0.hideWaitingDialog();
        if (rechargeOrderConfirm.getStatus() == 1) {
            ToastUtil.showCenterToast((int) R.string.recharge_success_message);
            if (Intrinsics.areEqual(this.this$0.businessType, RechargeFragment.Companion.getBUSINESS_TYPE_PURSE())) {
                FragmentActivity activity = this.this$0.getActivity();
                if (activity != null) {
                    ((RechargeActivity) activity).getRechargeAccountBalance();
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.one.tomato.ui.recharge.RechargeActivity");
            }
        } else if (rechargeOrderConfirm.getStatus() == 0) {
            CustomAlertDialog customAlertDialog = new CustomAlertDialog(this.this$0.getMContext());
            customAlertDialog.bottomButtonVisiblity(2);
            customAlertDialog.setTitle(AppUtil.getString(R.string.common_notify));
            customAlertDialog.setMessage(AppUtil.getString(R.string.recharge_order_delay));
            customAlertDialog.setConfirmButton(AppUtil.getString(R.string.common_dialog_ok), new RechargeFragment$confirmOnlineOrder$1$onResult$1(customAlertDialog));
        } else if (rechargeOrderConfirm.getStatus() == 2) {
            ToastUtil.showCenterToast((int) R.string.recharge_fail_message);
            this.this$0.showRechargeFailDialog();
        }
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        Intrinsics.checkParameterIsNotNull(responseThrowable, "e");
        this.this$0.isGoPay = false;
        this.this$0.isQuery = false;
        this.this$0.hideWaitingDialog();
        this.this$0.showRechargeFailDialog();
    }
}
