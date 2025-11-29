package com.seven.movie.player.mvp.presenter;

import com.seven.movie.commonsdk.core.EventBusHub.COLLECT;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.content.bean.Likeq;
import com.seven.movie.player.mvp.contract.HPlayerContract$View;
import org.simple.eventbus.EventBus;

class HPlayerPresenter$5 implements NetModelCallback<Boolean> {
    final /* synthetic */ HPlayerPresenter this$0;
    final /* synthetic */ boolean val$isCollect;
    final /* synthetic */ Likeq val$likeq;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    HPlayerPresenter$5(HPlayerPresenter hPlayerPresenter, Likeq likeq, boolean z) {
        this.this$0 = hPlayerPresenter;
        this.val$likeq = likeq;
        this.val$isCollect = z;
    }

    public void onSuccess(Boolean bool) {
        EventBus.getDefault().post(Integer.valueOf(this.val$likeq.getLikesType()), COLLECT.COLLECT_ACTION_SVIDE_TYPE_PAGE);
    }

    public void onFail(String str) {
        ((HPlayerContract$View) HPlayerPresenter.access$1000(this.this$0)).showCollectCtl(this.val$isCollect);
    }
}
