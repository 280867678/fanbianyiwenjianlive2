package com.seven.movie.actress.mvp.presenter;

import com.seven.movie.commonsdk.core.EventBusHub.COLLECT;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.content.bean.DeleteLikeq;
import org.simple.eventbus.EventBus;

class ActressInfoPresenter$1 implements NetModelCallback<Boolean> {
    final /* synthetic */ ActressInfoPresenter this$0;
    final /* synthetic */ DeleteLikeq val$deleteLikeq;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    public void onFail(String str) {
    }

    ActressInfoPresenter$1(ActressInfoPresenter actressInfoPresenter, DeleteLikeq deleteLikeq) {
        this.this$0 = actressInfoPresenter;
        this.val$deleteLikeq = deleteLikeq;
    }

    public void onSuccess(Boolean bool) {
        EventBus.getDefault().post(Integer.valueOf(this.val$deleteLikeq.getLikesType()), COLLECT.COLLECT_ACTION_ACTRESS_DETAIL);
    }
}
