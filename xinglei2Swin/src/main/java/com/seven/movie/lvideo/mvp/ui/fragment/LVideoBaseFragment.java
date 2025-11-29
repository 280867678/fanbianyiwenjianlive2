package com.seven.movie.lvideo.mvp.ui.fragment;

import androidx.annotation.Nullable;
import com.seven.movie.common.HFragmentMgr;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.commonres.loading.Gloading;
import com.seven.movie.commonres.loading.LVLoadingAdapter;
import com.seven.movie.commonsdk.core.EventBusHub.SVIDEO;
import com.seven.movie.commonservice.content.bean.LVideoAddr;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.lvideo.mvp.mgr.LVideoPageManager;
import com.seven.movie.lvideo.mvp.model.IPageLVideoView;
import com.seven.movie.lvideo.mvp.presenter.BaseLVideoPresenter;
import org.simple.eventbus.EventBus;

public abstract class LVideoBaseFragment<P extends BaseLVideoPresenter> extends HLWBasePageFragment<P> implements IPageLVideoView {
    protected boolean isPlayerDestroy = false;
    protected boolean isRunPlayer = false;
    protected LVideoPageManager mLVideoPageManager;

    public void setData(@Nullable Object obj) {
    }

    protected void initLoadingStatusViewIfNeed() {
        if (this.mGloadingHolder == null) {
            this.mGloadingHolder = Gloading.from(new LVLoadingAdapter()).wrap(this.rootView).withRetry(new LVideoBaseFragment$1(this));
            this.mGloadingHolder.withData("暂无关注人动态\n\n快去寻找更多可能认识的人吧");
        }
    }

    protected void initRecyclerView() {
        this.mLVideoPageManager = new LVideoPageManager(getContext(), this.ptrRecyclerView, this.mAdapter, (BaseLVideoPresenter) this.mPresenter);
        this.mLVideoPageManager.initPageView();
    }

    public void updateLikeState(boolean z, int i) {
        this.mLVideoPageManager.updateLikeState(z, i);
    }

    public void updateCommentCount(int i) {
        this.mLVideoPageManager.updateCommentCount(i);
    }

    public void updateShareCount(int i) {
        this.mLVideoPageManager.updateShareCount(i);
    }

    public void updateNoticeState(ShortAuthorRep shortAuthorRep) {
        this.mLVideoPageManager.updateNoticeState(shortAuthorRep);
    }

    public void showNoticeAction() {
        this.mLVideoPageManager.showNoticeAction();
    }

    public void showLikeAction() {
        this.mLVideoPageManager.showLikeAction();
    }

    public void showVideoPlay(LVideoAddr lVideoAddr) {
        boolean isLVideoPage = HFragmentMgr.getInstance().isLVideoPage();
        if (isLVideoPage) {
            isLVideoPage = isFragmentVisible();
        }
        this.mLVideoPageManager.showVideoPlay(lVideoAddr, isLVideoPage);
    }

    public void selectPos(int i) {
        this.mLVideoPageManager.pageSelected(i, true);
    }

    public void showCurrentPosition() {
        LVideoPageManager lVideoPageManager = this.mLVideoPageManager;
        if (lVideoPageManager != null) {
            lVideoPageManager.showCurrentPosition();
        }
    }

    public int getPlayPos() {
        return this.mLVideoPageManager.getPlayPos();
    }

    public void doRefresh() {
        ((BaseLVideoPresenter) this.mPresenter).onRefresh();
    }

    public void onVideoDestroy() {
        LVideoPageManager lVideoPageManager = this.mLVideoPageManager;
        if (lVideoPageManager != null) {
            lVideoPageManager.onDestroy();
            this.isPlayerDestroy = true;
        }
    }

    public void onPagePause() {
        super.onPagePause();
        if (!this.isPlayerDestroy) {
            this.mLVideoPageManager.onPause();
        }
    }

    public void onPageResume() {
        super.onPageResume();
        if (HFragmentMgr.getInstance().isLVideoPage()) {
            if (!(this.mLVideoPageManager == null || this.isRunPlayer)) {
                onPlayVideo();
            }
            this.isRunPlayer = false;
        }
    }

    public void onPlayVideo() {
        LVideoPageManager lVideoPageManager = this.mLVideoPageManager;
        if (lVideoPageManager != null) {
            lVideoPageManager.onResume();
            this.isPlayerDestroy = false;
            this.isRunPlayer = true;
        }
    }

    public void playUrl(String str, int i) {
        this.mLVideoPageManager.playVideo(str, i);
    }

    public void onDestroy() {
        super.onDestroy();
        this.mLVideoPageManager.onDestroy();
        this.isPlayerDestroy = true;
    }

    public void showErrorView() {
        super.showErrorView();
        EventBus.getDefault().post("", SVIDEO.REFRESH_END);
    }
}
