package com.seven.movie.pay.mvp.presenter;

import android.app.Dialog;
import android.content.Context;
import android.view.View.OnClickListener;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonres.widget.dialog.PaymentDialog;
import com.seven.movie.commonservice.pay.bean.rep.Payp;
import com.seven.movie.pay.R;
import com.seven.movie.pay.mvp.contract.VipPayContract.View;
import com.seven.movie.pay.mvp.model.entity.rep.Coinp;

class VipPayPresenter$12 extends ResultHandleSubscriber<Coinp> {
    final /* synthetic */ VipPayPresenter this$0;
    final /* synthetic */ int val$id;
    final /* synthetic */ int val$money;
    final /* synthetic */ Payp val$payp;

    VipPayPresenter$12(VipPayPresenter vipPayPresenter, Context context, Payp payp, int i, int i2) {
        this.this$0 = vipPayPresenter;
        this.val$payp = payp;
        this.val$money = i;
        this.val$id = i2;
        super(context);
    }

    public void onSuccessHandler(Coinp coinp) throws Exception {
        Dialog paymentDialog = new PaymentDialog(((View) VipPayPresenter.access$6300(this.this$0)).getHActivity());
        paymentDialog.show();
        Context hActivity = ((View) VipPayPresenter.access$6400(this.this$0)).getHActivity();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("此笔定额支付为");
        stringBuilder.append(coinp.getRealAmount());
        stringBuilder.append("元");
        paymentDialog.setSubTitle(TextStyleUtils.setVipStyleText(hActivity, stringBuilder.toString(), coinp.getRealAmount(), R.color.text_red));
        hActivity = ((View) VipPayPresenter.access$6500(this.this$0)).getHActivity();
        stringBuilder = new StringBuilder();
        stringBuilder.append("已将商品变更为");
        stringBuilder.append(coinp.getCoin());
        String str = "芝麻币";
        stringBuilder.append(str);
        String stringBuilder2 = stringBuilder.toString();
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(coinp.getCoin());
        stringBuilder3.append(str);
        paymentDialog.setContent(TextStyleUtils.setVipStyleText(hActivity, stringBuilder2, stringBuilder3.toString(), R.color.text_red));
        paymentDialog.setOnRightLisentener(new OnClickListener() {
            public void onClick(android.view.View view) {
                view = VipPayPresenter$12.this;
                VipPayPresenter vipPayPresenter = view.this$0;
                view = view.val$payp.getTypeInt();
                VipPayPresenter$12 vipPayPresenter$12 = VipPayPresenter$12.this;
                vipPayPresenter.getPayNoQuotaResultInfo(view, vipPayPresenter$12.val$money, vipPayPresenter$12.val$id, true);
            }
        });
    }
}
