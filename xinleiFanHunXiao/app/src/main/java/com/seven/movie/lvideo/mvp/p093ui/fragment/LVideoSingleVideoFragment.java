package com.seven.movie.lvideo.mvp.p093ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.commonres.loading.Gloading;
import com.seven.movie.commonres.loading.LVLoadingAdapter;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.content.bean.LVideoAddr;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.lvideo.C4721R;
import com.seven.movie.lvideo.mvp.contract.LVideoSingleVideoContract;
import com.seven.movie.lvideo.mvp.mgr.LVideoPageManager;
import com.seven.movie.lvideo.mvp.presenter.BaseLVideoPresenter;
import com.seven.movie.lvideo.mvp.presenter.LVideoSingleVideoPresenter;
import com.seven.movie.lvideo.p092di.component.DaggerLVideoSingleVideoComponent;
import org.simple.eventbus.EventBus;

/* renamed from: com.seven.movie.lvideo.mvp.ui.fragment.LVideoSingleVideoFragment */
/* loaded from: classes14.dex */
public class LVideoSingleVideoFragment extends HLWBasePageFragment<LVideoSingleVideoPresenter> implements LVideoSingleVideoContract.View {
    private LVideoPageManager mLVideoPageManager;

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    public static LVideoSingleVideoFragment newInstance() {
        LVideoSingleVideoFragment lVideoSingleVideoFragment = new LVideoSingleVideoFragment();
        lVideoSingleVideoFragment.setArguments(new Bundle());
        return lVideoSingleVideoFragment;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerLVideoSingleVideoComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C4721R.C4728layout.fragment_lvideo_single_video, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBasePageFragment, com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initLoadingStatusViewIfNeed() {
        if (this.mGloadingHolder == null) {
            this.mGloadingHolder = Gloading.from(new LVLoadingAdapter()).wrap(this.rootView).withRetry(new Runnable() { // from class: com.seven.movie.lvideo.mvp.ui.fragment.LVideoSingleVideoFragment.1
                @Override // java.lang.Runnable
                public void run() {
                    LVideoSingleVideoFragment.this.onLoadRetry();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePageFragment
    public void initRecyclerView() {
        this.mLVideoPageManager = new LVideoPageManager(getActivity(), this.ptrRecyclerView, this.mAdapter, (BaseLVideoPresenter) this.mPresenter);
        this.mLVideoPageManager.initPageView();
    }

    @Override // com.seven.movie.lvideo.mvp.contract.LVideoSingleVideoContract.View, com.seven.movie.lvideo.mvp.model.IPageLVideoView
    public void selectPos(int i) {
        this.mLVideoPageManager.pageSelected(i, true);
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
        this.mLVideoPageManager.showVideoPlay(lVideoAddr);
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

    public void onVideoDestroy() {
        LVideoPageManager lVideoPageManager = this.mLVideoPageManager;
        if (lVideoPageManager != null) {
            lVideoPageManager.onDestroy();
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.seven.movie.common.base.ImmersionOwner
    public void onPagePause() {
        super.onPagePause();
        LVideoPageManager lVideoPageManager = this.mLVideoPageManager;
        if (lVideoPageManager != null) {
            lVideoPageManager.onPause();
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.seven.movie.common.base.ImmersionOwner
    public void onPageResume() {
        super.onPageResume();
        LVideoPageManager lVideoPageManager = this.mLVideoPageManager;
        if (lVideoPageManager != null) {
            lVideoPageManager.onResume();
        }
    }

    @Override // com.seven.movie.lvideo.mvp.model.IPageLVideoView
    public void playUrl(String str, int i) {
        this.mLVideoPageManager.playVideo(str, i);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        LVideoPageManager lVideoPageManager = this.mLVideoPageManager;
        if (lVideoPageManager != null) {
            lVideoPageManager.onDestroy();
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void showErrorView() {
        super.showErrorView();
        EventBus.getDefault().post("", EventBusHub.SVIDEO.REFRESH_END);
    }
}
