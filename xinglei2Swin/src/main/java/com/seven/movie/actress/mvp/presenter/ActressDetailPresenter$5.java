package com.seven.movie.actress.mvp.presenter;

import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.content.bean.McnInfoDetailInfop;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;

class ActressDetailPresenter$5 implements NetModelCallback<ShortAuthorRep> {
    final /* synthetic */ ActressDetailPresenter this$0;
    final /* synthetic */ McnInfoDetailInfop val$data;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    public void onFail(String str) {
    }

    ActressDetailPresenter$5(ActressDetailPresenter actressDetailPresenter, McnInfoDetailInfop mcnInfoDetailInfop) {
        this.this$0 = actressDetailPresenter;
        this.val$data = mcnInfoDetailInfop;
    }

    public void onSuccess(ShortAuthorRep shortAuthorRep) {
        shortAuthorRep = this.val$data;
        shortAuthorRep.setLike(shortAuthorRep.isLike() ^ 1);
        this.this$0.showCollectStatus(this.val$data.isLike());
    }
}
