package com.seven.movie.lvideo.mvp.presenter;

import com.jess.arms.integration.AppManager;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.lvideo.service.OnConfirm;

class BaseLVideoPresenter$9 implements OnConfirm {
    final /* synthetic */ BaseLVideoPresenter this$0;

    BaseLVideoPresenter$9(BaseLVideoPresenter baseLVideoPresenter) {
        this.this$0 = baseLVideoPresenter;
    }

    public void onConfirm() {
        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.USER_PROMOTION_VIP);
    }
}
