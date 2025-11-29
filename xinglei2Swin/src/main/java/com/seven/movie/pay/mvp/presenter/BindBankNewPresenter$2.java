package com.seven.movie.pay.mvp.presenter;

import android.content.Context;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.pay.bean.BankInfop;
import com.seven.movie.pay.mvp.contract.BindBankNewContract.View;
import java.util.List;

class BindBankNewPresenter$2 extends ResultHandleSubscriber<List<BankInfop>> {
    final /* synthetic */ BindBankNewPresenter this$0;

    BindBankNewPresenter$2(BindBankNewPresenter bindBankNewPresenter, Context context) {
        this.this$0 = bindBankNewPresenter;
        super(context);
    }

    public void onSuccessHandler(List<BankInfop> list) throws Exception {
        if (list != null && list.size() > 0) {
            ((View) BindBankNewPresenter.access$500(this.this$0)).setData(list);
        }
    }

    public void onErrorHandlerCode(String str) {
        super.onErrorHandlerCode(str);
    }
}
