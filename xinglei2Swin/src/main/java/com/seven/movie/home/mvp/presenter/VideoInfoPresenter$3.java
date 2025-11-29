package com.seven.movie.home.mvp.presenter;

import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.home.mvp.contract.VideoInfoContract$View;

class VideoInfoPresenter$3 implements NetModelCallback<ShortAuthorRep> {
    final /* synthetic */ VideoInfoPresenter this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    public void onSuccess(ShortAuthorRep shortAuthorRep) {
    }

    VideoInfoPresenter$3(VideoInfoPresenter videoInfoPresenter) {
        this.this$0 = videoInfoPresenter;
    }

    public void onFail(String str) {
        ((VideoInfoContract$View) VideoInfoPresenter.access$1300(this.this$0)).showAttentionUp();
    }
}
