package com.seven.movie.pay.mvp.presenter;

import com.common.use.util.TimerHandler.ExecTimerListener;
import com.seven.movie.pay.mvp.contract.VipPayContract.View;

class VipPayPresenter$10 implements ExecTimerListener {
    final /* synthetic */ VipPayPresenter this$0;
    final /* synthetic */ String val$orderId;

    VipPayPresenter$10(VipPayPresenter vipPayPresenter, String str) {
        this.this$0 = vipPayPresenter;
        this.val$orderId = str;
    }

    public void execInterval(int i) {
        this.this$0.getResultInfo(this.val$orderId);
    }

    public void autoFinish() {
        ((View) VipPayPresenter.access$5800(this.this$0)).payFailure();
    }
}
