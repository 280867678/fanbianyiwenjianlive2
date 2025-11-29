package com.seven.movie.lvideo.mvp.p093ui.fragment;

import androidx.annotation.Nullable;
import com.seven.movie.common.HFragmentMgr;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.commonres.loading.Gloading;
import com.seven.movie.commonres.loading.LVLoadingAdapter;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.content.bean.LVideoAddr;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.lvideo.mvp.mgr.LVideoPageManager;
import com.seven.movie.lvideo.mvp.model.IPageLVideoView;
import com.seven.movie.lvideo.mvp.presenter.BaseLVideoPresenter;
import org.simple.eventbus.EventBus;

/* renamed from: com.seven.movie.lvideo.mvp.ui.fragment.LVideoBaseFragment */
/* loaded from: classes14.dex */
public abstract class LVideoBaseFragment<P extends BaseLVideoPresenter> extends HLWBasePageFragment<P> implements IPageLVideoView {
    protected boolean isPlayerDestroy = false;
    protected boolean isRunPlayer = false;
    protected LVideoPageManager mLVideoPageManager;

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initLoadingStatusViewIfNeed() {
        if (this.mGloadingHolder == null) {
            this.mGloadingHolder = Gloading.from(new LVLoadingAdapter()).wrap(this.rootView).withRetry(new Runnable() { // from class: com.seven.movie.lvideo.mvp.ui.fragment.LVideoBaseFragment.1
                @Override // java.lang.Runnable
                public void run() {
                    LVideoBaseFragment.this.onLoadRetry();
                }
            });
            this.mGloadingHolder.withData("暂无关注人动态\n\n快去寻找更多可能认识的人吧");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePageFragment
    public void initRecyclerView() {
        this.mLVideoPageManager = new LVideoPageManager(getContext(), this.ptrRecyclerView, this.mAdapter, (BaseLVideoPresenter) this.mPresenter);
        this.mLVideoPageManager.initPageView();
    }

    @Override // com.seven.movie.lvideo.mvp.model.IPageLVideoView
    public void updateLikeState(boolean z, int i) {
        this.mLVideoPageManager.updateLikeState(z, i);
    }

    @Override // com.seven.movie.lvideo.mvp.model.IPageLVideoView
    public void updateCommentCount(int i) {
        this.mLVideoPageManager.updateCommentCount(i);
    }

    @Override // com.seven.movie.lvideo.mvp.model.IPageLVideoView
    public void updateShareCount(int i) {
        this.mLVideoPageManager.updateShareCount(i);
    }

    @Override // com.seven.movie.lvideo.mvp.model.IPageLVideoView
    public void updateNoticeState(ShortAuthorRep shortAuthorRep) {
        this.mLVideoPageManager.updateNoticeState(shortAuthorRep);
    }

    @Override // com.seven.movie.lvideo.mvp.model.IPageLVideoView
    public void showNoticeAction() {
        this.mLVideoPageManager.showNoticeAction();
    }

    @Override // com.seven.movie.lvideo.mvp.model.IPageLVideoView
    public void showLikeAction() {
        this.mLVideoPageManager.showLikeAction();
    }

    @Override // com.seven.movie.lvideo.mvp.model.IPageLVideoView
    public void showVideoPlay(LVideoAddr lVideoAddr) {
        boolean isLVideoPage = HFragmentMgr.getInstance().isLVideoPage();
        if (isLVideoPage) {
            isLVideoPage = isFragmentVisible();
        }
        this.mLVideoPageManager.showVideoPlay(lVideoAddr, isLVideoPage);
    }

    @Override // com.seven.movie.lvideo.mvp.model.IPageLVideoView
    public void selectPos(int i) {
        this.mLVideoPageManager.pageSelected(i, true);
    }

    @Override // com.seven.movie.lvideo.mvp.model.IPageLVideoView
    public void showCurrentPosition() {
        LVideoPageManager lVideoPageManager = this.mLVideoPageManager;
        if (lVideoPageManager != null) {
            lVideoPageManager.showCurrentPosition();
        }
    }

    @Override // com.seven.movie.lvideo.mvp.model.IPageLVideoView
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

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.seven.movie.common.base.ImmersionOwner
    public void onPagePause() {
        super.onPagePause();
        if (!this.isPlayerDestroy) {
            this.mLVideoPageManager.onPause();
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.seven.movie.common.base.ImmersionOwner
    public void onPageResume() {
        super.onPageResume();
        if (HFragmentMgr.getInstance().isLVideoPage()) {
            if (this.mLVideoPageManager != null && !this.isRunPlayer) {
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

    @Override // com.seven.movie.lvideo.mvp.model.IPageLVideoView
    public void playUrl(String str, int i) {
        this.mLVideoPageManager.playVideo(str, i);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.mLVideoPageManager.onDestroy();
        this.isPlayerDestroy = true;
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void showErrorView() {
        super.showErrorView();
        EventBus.getDefault().post("", EventBusHub.SVIDEO.REFRESH_END);
    }
}
