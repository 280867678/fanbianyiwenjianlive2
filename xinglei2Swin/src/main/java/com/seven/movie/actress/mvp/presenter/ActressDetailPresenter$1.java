package com.seven.movie.actress.mvp.presenter;

import com.seven.movie.commonsdk.core.EventBusHub.COLLECT;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import org.simple.eventbus.EventBus;

class ActressDetailPresenter$1 implements NetModelCallback<Boolean> {
    final /* synthetic */ ActressDetailPresenter this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    public void onFail(String str) {
    }

    ActressDetailPresenter$1(ActressDetailPresenter actressDetailPresenter) {
        this.this$0 = actressDetailPresenter;
    }

    public void onSuccess(Boolean bool) {
        ActressDetailPresenter.access$000(this.this$0).setIsLike(false);
        this.this$0.showCollectStatus(false);
        EventBus.getDefault().post(Integer.valueOf(1), COLLECT.COLLECT_ACTION_ACTRESS_PAGE);
    }
}
