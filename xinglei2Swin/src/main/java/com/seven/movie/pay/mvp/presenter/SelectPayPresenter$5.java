package com.seven.movie.pay.mvp.presenter;

import com.seven.movie.pay.mvp.contract.SelectPayContract.View;
import java.util.TimerTask;

class SelectPayPresenter$5 extends TimerTask {
    final /* synthetic */ SelectPayPresenter this$0;
    final /* synthetic */ String val$orderId;

    SelectPayPresenter$5(SelectPayPresenter selectPayPresenter, String str) {
        this.this$0 = selectPayPresenter;
        this.val$orderId = str;
    }

    public void run() {
        if (System.currentTimeMillis() - SelectPayPresenter.access$1300(this.this$0) <= 10000) {
            this.this$0.getResultInfo(this.val$orderId);
            return;
        }
        SelectPayPresenter.access$1000(this.this$0).cancel();
        ((View) SelectPayPresenter.access$1400(this.this$0)).payFailure();
    }
}
