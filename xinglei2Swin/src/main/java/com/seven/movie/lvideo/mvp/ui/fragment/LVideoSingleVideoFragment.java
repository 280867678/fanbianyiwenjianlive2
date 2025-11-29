package com.seven.movie.lvideo.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.commonres.loading.Gloading;
import com.seven.movie.commonres.loading.LVLoadingAdapter;
import com.seven.movie.commonsdk.core.EventBusHub.SVIDEO;
import com.seven.movie.commonservice.content.bean.LVideoAddr;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.di.component.DaggerLVideoSingleVideoComponent;
import com.seven.movie.lvideo.mvp.contract.LVideoSingleVideoContract$View;
import com.seven.movie.lvideo.mvp.mgr.LVideoPageManager;
import com.seven.movie.lvideo.mvp.presenter.BaseLVideoPresenter;
import com.seven.movie.lvideo.mvp.presenter.LVideoSingleVideoPresenter;
import org.simple.eventbus.EventBus;

public class LVideoSingleVideoFragment extends HLWBasePageFragment<LVideoSingleVideoPresenter> implements LVideoSingleVideoContract$View {
    private LVideoPageManager mLVideoPageManager;

    public void setData(@Nullable Object obj) {
    }

    public static LVideoSingleVideoFragment newInstance() {
        Fragment lVideoSingleVideoFragment = new LVideoSingleVideoFragment();
        lVideoSingleVideoFragment.setArguments(new Bundle());
        return lVideoSingleVideoFragment;
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerLVideoSingleVideoComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_lvideo_single_video, viewGroup, false);
    }

    public void initWidget() {
        super.initWidget();
    }

    protected void initLoadingStatusViewIfNeed() {
        if (this.mGloadingHolder == null) {
            this.mGloadingHolder = Gloading.from(new LVLoadingAdapter()).wrap(this.rootView).withRetry(new LVideoSingleVideoFragment$1(this));
        }
    }

    protected void initRecyclerView() {
        this.mLVideoPageManager = new LVideoPageManager(getActivity(), this.ptrRecyclerView, this.mAdapter, (BaseLVideoPresenter) this.mPresenter);
        this.mLVideoPageManager.initPageView();
    }

    public void selectPos(int i) {
        this.mLVideoPageManager.pageSelected(i, true);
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
        this.mLVideoPageManager.showVideoPlay(lVideoAddr);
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

    public void onVideoDestroy() {
        LVideoPageManager lVideoPageManager = this.mLVideoPageManager;
        if (lVideoPageManager != null) {
            lVideoPageManager.onDestroy();
        }
    }

    public void onPagePause() {
        super.onPagePause();
        LVideoPageManager lVideoPageManager = this.mLVideoPageManager;
        if (lVideoPageManager != null) {
            lVideoPageManager.onPause();
        }
    }

    public void onPageResume() {
        super.onPageResume();
        LVideoPageManager lVideoPageManager = this.mLVideoPageManager;
        if (lVideoPageManager != null) {
            lVideoPageManager.onResume();
        }
    }

    public void playUrl(String str, int i) {
        this.mLVideoPageManager.playVideo(str, i);
    }

    public void onDestroy() {
        super.onDestroy();
        LVideoPageManager lVideoPageManager = this.mLVideoPageManager;
        if (lVideoPageManager != null) {
            lVideoPageManager.onDestroy();
        }
    }

    public void showErrorView() {
        super.showErrorView();
        EventBus.getDefault().post("", SVIDEO.REFRESH_END);
    }
}
