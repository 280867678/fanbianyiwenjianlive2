package com.seven.movie.player.mvp.presenter;

import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.user.bean.UserInfop;
import org.simple.eventbus.EventBus;

class HPlayerPresenter$11 implements NetModelCallback<UserInfop> {
    final /* synthetic */ HPlayerPresenter this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    public void onFail(String str) {
    }

    HPlayerPresenter$11(HPlayerPresenter hPlayerPresenter) {
        this.this$0 = hPlayerPresenter;
    }

    public void onSuccess(UserInfop userInfop) {
        EventBus.getDefault().post(Integer.valueOf(8), EventBusHub.REFRESH_USERINFO);
    }
}
