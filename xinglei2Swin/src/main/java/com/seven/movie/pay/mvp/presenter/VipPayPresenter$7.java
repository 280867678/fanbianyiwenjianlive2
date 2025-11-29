package com.seven.movie.pay.mvp.presenter;

import android.content.Context;
import android.text.TextUtils;
import com.common.use.util.StringUtils;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.common.utils.OtherAppLinkUtils;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.pay.bean.rep.PayResultp;
import com.seven.movie.pay.mvp.contract.VipPayContract.View;
import org.jetbrains.annotations.NotNull;
import org.simple.eventbus.EventBus;

class VipPayPresenter$7 extends ResultHandleSubscriber<PayResultp> {
    final /* synthetic */ VipPayPresenter this$0;
    final /* synthetic */ int val$id;
    final /* synthetic */ int val$paymenType;
    final /* synthetic */ int val$price;

    VipPayPresenter$7(VipPayPresenter vipPayPresenter, Context context, int i, int i2, int i3) {
        this.this$0 = vipPayPresenter;
        this.val$price = i;
        this.val$paymenType = i2;
        this.val$id = i3;
        super(context);
    }

    public void onSuccessHandler(PayResultp payResultp) throws Exception {
        VipPayPresenter.access$4602(this.this$0, payResultp);
        if (payResultp != null) {
            payResultp.setPrice(this.val$price);
            payResultp.setType(this.val$paymenType);
            payResultp.setPayType(VipPayPresenter.access$4700(this.this$0));
            if (StringUtils.emptyString(payResultp.getSdkType()).equals("alipay")) {
                this.this$0.aliPay(payResultp.getSdkOrderInfo());
                return;
            }
            int i = this.val$paymenType;
            if (4 == i) {
                if (TextUtils.isEmpty(payResultp.getBusinessOrderId()) == null) {
                    EventBus.getDefault().post(Integer.valueOf(5), EventBusHub.REFRESH_USERINFO);
                    EventBus.getDefault().post(Boolean.valueOf(true), EventBusHub.REFRESH_LF_DATA);
                    ((View) VipPayPresenter.access$4800(this.this$0)).killMyself();
                }
            } else if (10 == i) {
                OtherAppLinkUtils.openURL(((View) VipPayPresenter.access$4900(this.this$0)).getHActivity(), ((View) VipPayPresenter.access$5000(this.this$0)).getHActivity(), payResultp.getPayUrl());
            } else {
                ((View) VipPayPresenter.access$5100(this.this$0)).otherPay(payResultp);
            }
        }
    }

    public void onErrorHandlerMsg(@NotNull String str) {
        if (StringUtils.emptyString(str).contains(ResultCode.NO_PAYMENT) && VipPayPresenter.access$100(this.this$0).isAgentPay(VipPayPresenter.access$1100(this.this$0).getPayTypes())) {
            str = new JumpDialog(((View) VipPayPresenter.access$5200(this.this$0)).getHActivity(), true, false);
            str.setContent("目前自助充值无适合渠道，\n请使用人工支付");
            str.setLeftText("取消");
            str.setRightText("确定");
            str.onConfirmClickListener(new -$$Lambda$VipPayPresenter$7$yxfLFC5xB5dsGIrRSPKw2JA1VPI(this, this.val$price, this.val$id));
            str.show();
            return;
        }
        super.onErrorHandlerMsg(str);
    }

    public /* synthetic */ void lambda$onErrorHandlerMsg$0$VipPayPresenter$7(int i, int i2, android.view.View view) {
        this.this$0.getVerificationPaymentInfo(i, i2);
    }

    public void onSuccessMsg(String str) {
        if (StringUtils.isNotEmpty(str)) {
            ((View) VipPayPresenter.access$5300(this.this$0)).showMessage(str);
        }
    }
}
