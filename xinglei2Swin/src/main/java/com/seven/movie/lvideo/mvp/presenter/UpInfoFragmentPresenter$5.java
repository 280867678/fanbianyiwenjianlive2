package com.seven.movie.lvideo.mvp.presenter;

import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.common.BizCallback.-CC;
import com.seven.movie.commonservice.live.bean.LiveActor;
import com.seven.movie.lvideo.mvp.contract.UpInfoFragmentContract$View;

class UpInfoFragmentPresenter$5 implements BizCallback<LiveActor> {
    final /* synthetic */ UpInfoFragmentPresenter this$0;

    public /* synthetic */ void onError() {
        -CC.$default$onError(this);
    }

    public void onError(int i) {
    }

    public /* synthetic */ void onError(String str) {
        -CC.$default$onError(this, str);
    }

    public /* synthetic */ void onProgress() {
        -CC.$default$onProgress(this);
    }

    public /* synthetic */ void onSuccess() {
        -CC.$default$onSuccess(this);
    }

    UpInfoFragmentPresenter$5(UpInfoFragmentPresenter upInfoFragmentPresenter) {
        this.this$0 = upInfoFragmentPresenter;
    }

    public void onSuccess(LiveActor liveActor) {
        UpInfoFragmentPresenter.access$802(this.this$0, liveActor);
        ((UpInfoFragmentContract$View) UpInfoFragmentPresenter.access$900(this.this$0)).setLiveActor(liveActor);
    }
}
