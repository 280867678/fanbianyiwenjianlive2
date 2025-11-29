package com.seven.movie.lvideo.mvp.presenter;

import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.content.bean.LVideoAddr;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.lvideo.mvp.mgr.LVideoPlayerManager;
import com.seven.movie.lvideo.mvp.model.IPageLVideoView;
import org.simple.eventbus.EventBus;

class BaseLVideoPresenter$2 implements NetModelCallback<LVideoAddr> {
    final /* synthetic */ BaseLVideoPresenter this$0;
    final /* synthetic */ int val$id;
    final /* synthetic */ LVideoPage val$videoPage;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    BaseLVideoPresenter$2(BaseLVideoPresenter baseLVideoPresenter, LVideoPage lVideoPage, int i) {
        this.this$0 = baseLVideoPresenter;
        this.val$videoPage = lVideoPage;
        this.val$id = i;
    }

    public void onSuccess(LVideoAddr lVideoAddr) {
        lVideoAddr.setPlayAddr(SessionManager.getDefault().getVideoHost(lVideoAddr.getPlayAddr()));
        lVideoAddr.setFullDuration(this.val$videoPage.getFullDuration());
        LVideoPlayerManager.getInstance().putVideoAdr(Integer.valueOf(this.val$id), lVideoAddr);
        this.val$videoPage.setIsLike(lVideoAddr.getIsLike());
        this.val$videoPage.setLikeCount(lVideoAddr.getLikeCount());
        this.val$videoPage.setCommentCount(lVideoAddr.getCommentCount());
        if (this.this$0.curLVideoPage.getUpUser() != null) {
            this.this$0.curLVideoPage.getUpUser().setRelation(lVideoAddr.getRelation());
            LVideoPlayerManager.getInstance().putShortAuthor(this.this$0.curLVideoPage.getUpUser());
        }
        if (this.val$videoPage.getUpUser() != null) {
            lVideoAddr.setUpUId(this.val$videoPage.getUpUser().getUpUid());
            this.val$videoPage.getUpUser().setRelation(lVideoAddr.getRelation());
        }
        BaseLVideoPresenter baseLVideoPresenter = this.this$0;
        int i = baseLVideoPresenter.videoCommentId;
        if (i != 0) {
            if (i == -10000) {
                baseLVideoPresenter.videoCommentId = 0;
            }
            this.this$0.onComment(this.val$videoPage);
        }
        ((IPageLVideoView) BaseLVideoPresenter.access$000(this.this$0)).showVideoPlay(lVideoAddr);
        if (SessionManager.getDefault().isFreePlayPermissions() == null) {
            EventBus.getDefault().post(Integer.valueOf(9), EventBusHub.REFRESH_USERINFO);
        }
    }

    public void onFail(String str) {
        if (ResultCode.PLAYER_VIDEO_DOWN.equals(str) != null) {
            ((IPageLVideoView) BaseLVideoPresenter.access$100(this.this$0)).showVideoPlay(null);
        }
    }
}
