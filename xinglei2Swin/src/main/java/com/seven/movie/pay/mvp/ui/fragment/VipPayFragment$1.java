package com.seven.movie.pay.mvp.ui.fragment;

import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.pay.mvp.presenter.VipPayPresenter;

class VipPayFragment$1 implements OnClickListener {
    final /* synthetic */ VipPayFragment this$0;

    VipPayFragment$1(VipPayFragment vipPayFragment) {
        this.this$0 = vipPayFragment;
    }

    public void onClick(View view) {
        ((VipPayPresenter) VipPayFragment.access$300(this.this$0)).getPayResultInfo(this.this$0.spvPay.getSelectPay(), VipPayFragment.access$000(this.this$0), VipPayFragment.access$100(this.this$0), VipPayFragment.access$200(this.this$0));
    }
}
