package com.seven.movie.pay.mvp.presenter;

import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.commonservice.pay.bean.rep.Payp;

class VipPayPresenter$6 implements OnClickListener {
    final /* synthetic */ VipPayPresenter this$0;
    final /* synthetic */ int val$id;
    final /* synthetic */ int val$money;
    final /* synthetic */ Payp val$payp;

    VipPayPresenter$6(VipPayPresenter vipPayPresenter, Payp payp, int i, int i2) {
        this.this$0 = vipPayPresenter;
        this.val$payp = payp;
        this.val$money = i;
        this.val$id = i2;
    }

    public void onClick(View view) {
        this.this$0.getPayNoQuotaResultInfo(this.val$payp.getTypeInt(), this.val$money, this.val$id, true);
    }
}
