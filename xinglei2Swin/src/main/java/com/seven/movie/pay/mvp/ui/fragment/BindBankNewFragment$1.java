package com.seven.movie.pay.mvp.ui.fragment;

import com.seven.movie.pay.mvp.presenter.BindBankNewPresenter;
import com.seven.movie.pay.mvp.ui.widget.BindBankView.PayOnClickListener;

class BindBankNewFragment$1 implements PayOnClickListener {
    final /* synthetic */ BindBankNewFragment this$0;

    BindBankNewFragment$1(BindBankNewFragment bindBankNewFragment) {
        this.this$0 = bindBankNewFragment;
    }

    public void payOnClick(String str) {
        ((BindBankNewPresenter) BindBankNewFragment.access$000(this.this$0)).getCaseInInfo(str, this.this$0.bbkBank.getBankName(), this.this$0.bbkBank.getBinkAccount());
    }
}
