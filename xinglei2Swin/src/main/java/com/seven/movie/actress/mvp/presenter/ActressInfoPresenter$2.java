package com.seven.movie.actress.mvp.presenter;

import com.seven.movie.commonsdk.core.EventBusHub.COLLECT;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.content.bean.Likeq;
import org.simple.eventbus.EventBus;

class ActressInfoPresenter$2 implements NetModelCallback<Boolean> {
    final /* synthetic */ ActressInfoPresenter this$0;
    final /* synthetic */ Likeq val$likeq;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    public void onFail(String str) {
    }

    ActressInfoPresenter$2(ActressInfoPresenter actressInfoPresenter, Likeq likeq) {
        this.this$0 = actressInfoPresenter;
        this.val$likeq = likeq;
    }

    public void onSuccess(Boolean bool) {
        EventBus.getDefault().post(Integer.valueOf(this.val$likeq.getLikesType()), COLLECT.COLLECT_ACTION_ACTRESS_DETAIL);
    }
}
