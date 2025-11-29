package com.seven.movie.mvp.presenter;

import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.content.event.CollectEvent;
import org.simple.eventbus.EventBus;

class MainPresenter$2 implements NetModelCallback<Boolean> {
    final /* synthetic */ MainPresenter this$0;
    final /* synthetic */ CollectEvent val$collectEvent;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    MainPresenter$2(MainPresenter mainPresenter, CollectEvent collectEvent) {
        this.this$0 = mainPresenter;
        this.val$collectEvent = collectEvent;
    }

    public void onSuccess(Boolean bool) {
        MainPresenter.access$600(this.this$0, this.val$collectEvent.getLikeq().getLikesType());
    }

    public void onFail(String str) {
        str = EventBus.getDefault();
        CollectEvent collectEvent = this.val$collectEvent;
        str.post(collectEvent, collectEvent.getEventTag());
    }
}
