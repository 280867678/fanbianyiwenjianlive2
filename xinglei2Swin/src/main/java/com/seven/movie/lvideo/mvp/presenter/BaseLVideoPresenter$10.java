package com.seven.movie.lvideo.mvp.presenter;

import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonservice.lvideo.service.OnConfirm;

class BaseLVideoPresenter$10 implements OnConfirm {
    final /* synthetic */ BaseLVideoPresenter this$0;

    BaseLVideoPresenter$10(BaseLVideoPresenter baseLVideoPresenter) {
        this.this$0 = baseLVideoPresenter;
    }

    public void onConfirm() {
        StartActivityUtils.promotionVIPBuy();
    }
}
