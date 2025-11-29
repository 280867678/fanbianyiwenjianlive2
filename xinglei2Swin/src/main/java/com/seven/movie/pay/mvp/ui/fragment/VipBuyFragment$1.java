package com.seven.movie.pay.mvp.ui.fragment;

import android.view.View;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.common.utils.StartActivityUtils;

class VipBuyFragment$1 extends HOnClickListener {
    final /* synthetic */ VipBuyFragment this$0;

    VipBuyFragment$1(VipBuyFragment vipBuyFragment) {
        this.this$0 = vipBuyFragment;
    }

    public void onMultiClick(View view) {
        StartActivityUtils.payChargeRecord();
    }
}
