package com.seven.movie.lvideo.mvp.presenter;

import com.seven.movie.commonres.utils.VideoBuyTipsManager;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.dialog.service.PaymentListener;
import org.simple.eventbus.EventBus;

class BaseLVideoPresenter$12 implements PaymentListener {
    final /* synthetic */ BaseLVideoPresenter this$0;
    final /* synthetic */ LVideoPage val$lVideoPage;

    BaseLVideoPresenter$12(BaseLVideoPresenter baseLVideoPresenter, LVideoPage lVideoPage) {
        this.this$0 = baseLVideoPresenter;
        this.val$lVideoPage = lVideoPage;
    }

    public void uploadVideo() {
        if (BaseLVideoPresenter.access$500(this.this$0) != null) {
            BaseLVideoPresenter.access$500(this.this$0).hiddenLoading();
        }
        EventBus.getDefault().post(Boolean.valueOf(true), EventBusHub.START_UPLOAD_ACTIVITY);
    }

    public void payment() {
        this.this$0.buyVideo(this.val$lVideoPage, false);
    }

    public void agree(boolean z) {
        VideoBuyTipsManager.INSTANCE.setVideoBuyTips(z);
    }
}
