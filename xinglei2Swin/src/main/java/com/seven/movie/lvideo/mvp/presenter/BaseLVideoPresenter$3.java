package com.seven.movie.lvideo.mvp.presenter;

import com.seven.movie.commonsdk.core.EventBusHub.SVIDEO;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.lvideo.mvp.mgr.LVideoPlayerManager;
import com.seven.movie.lvideo.mvp.model.IPageLVideoView;
import org.simple.eventbus.EventBus;

class BaseLVideoPresenter$3 implements NetModelCallback<String> {
    final /* synthetic */ BaseLVideoPresenter this$0;
    final /* synthetic */ boolean val$isLike;
    final /* synthetic */ int val$videoId;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    public void onFail(String str) {
    }

    BaseLVideoPresenter$3(BaseLVideoPresenter baseLVideoPresenter, boolean z, int i) {
        this.this$0 = baseLVideoPresenter;
        this.val$isLike = z;
        this.val$videoId = i;
    }

    public void onSuccess(String str) {
        this.this$0.curLVideoPage.setIsLike(this.val$isLike ^ 1);
        str = this.this$0.curLVideoPage;
        str.setLikeCount(!this.val$isLike ? str.getLikeCount() + 1 : str.getLikeCount() - 1);
        LVideoPlayerManager.getInstance().setIsLike(this.val$videoId, this.this$0.curLVideoPage.getIsLike());
        LVideoPlayerManager.getInstance().setLikeCount(this.val$videoId, this.this$0.curLVideoPage.getLikeCount());
        ((IPageLVideoView) BaseLVideoPresenter.access$200(this.this$0)).updateLikeState(this.val$isLike ^ 1, this.this$0.curLVideoPage.getLikeCount());
        EventBus.getDefault().post(this.this$0.curLVideoPage, SVIDEO.LVIDEO_LIKE_CHANGE);
    }
}
