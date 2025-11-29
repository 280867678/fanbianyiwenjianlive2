package com.seven.movie.player.mvp.presenter;

import com.seven.movie.commonsdk.core.EventBusHub.COLLECT;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.content.bean.DeleteLikeq;
import com.seven.movie.player.mvp.contract.HPlayerContract$View;
import org.simple.eventbus.EventBus;

class HPlayerPresenter$4 implements NetModelCallback<Boolean> {
    final /* synthetic */ HPlayerPresenter this$0;
    final /* synthetic */ DeleteLikeq val$deleteLikeq;
    final /* synthetic */ boolean val$isCollect;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    HPlayerPresenter$4(HPlayerPresenter hPlayerPresenter, DeleteLikeq deleteLikeq, boolean z) {
        this.this$0 = hPlayerPresenter;
        this.val$deleteLikeq = deleteLikeq;
        this.val$isCollect = z;
    }

    public void onSuccess(Boolean bool) {
        EventBus.getDefault().post(Integer.valueOf(this.val$deleteLikeq.getLikesType()), COLLECT.COLLECT_ACTION_SVIDE_TYPE_PAGE);
    }

    public void onFail(String str) {
        ((HPlayerContract$View) HPlayerPresenter.access$900(this.this$0)).showCollectCtl(this.val$isCollect);
    }
}
