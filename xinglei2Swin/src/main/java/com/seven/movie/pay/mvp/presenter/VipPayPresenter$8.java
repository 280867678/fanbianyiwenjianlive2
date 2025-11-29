package com.seven.movie.pay.mvp.presenter;

import com.seven.movie.pay.mvp.contract.VipPayContract.View;
import com.seven.movie.pay.mvp.utils.AlipayUtils.PayResultListener;

class VipPayPresenter$8 implements PayResultListener {
    final /* synthetic */ VipPayPresenter this$0;

    VipPayPresenter$8(VipPayPresenter vipPayPresenter) {
        this.this$0 = vipPayPresenter;
    }

    public void paySuccess() {
        ((View) VipPayPresenter.access$5400(this.this$0)).paySuccess();
    }

    public void payFiled(String str) {
        ((View) VipPayPresenter.access$5500(this.this$0)).showMessage(str);
    }
}
