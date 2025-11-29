package com.seven.movie.agent.mvp.p063ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.jess.arms.base.BaseFragment;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.agent.C3727R;
import com.seven.movie.agent.mvp.contract.GameCenterListContract;
import com.seven.movie.agent.mvp.presenter.GameCenterListPresenter;
import com.seven.movie.agent.p062di.component.DaggerGameCenterListComponent;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.commonres.loading.Gloading;
import com.seven.movie.commonres.loading.LVLoadingAdapter;

/* renamed from: com.seven.movie.agent.mvp.ui.fragment.GameCenterListFragment */
/* loaded from: classes9.dex */
public class GameCenterListFragment extends HLWBasePageFragment<GameCenterListPresenter> implements GameCenterListContract.View {
    private LinearLayoutManager mLinearLayoutManager;

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    public static GameCenterListFragment newInstance() {
        GameCenterListFragment gameCenterListFragment = new GameCenterListFragment();
        gameCenterListFragment.setArguments(new Bundle());
        return gameCenterListFragment;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerGameCenterListComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C3727R.C3734layout.fragment_game_center_list, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.contentLayout.setBackgroundColor(getResources().getColor(C3727R.C3730color.lv_black));
        return onCreateView;
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initLoadingStatusViewIfNeed() {
        if (this.mGloadingHolder == null) {
            this.mGloadingHolder = Gloading.from(new LVLoadingAdapter()).wrap(this.rootView).withRetry(new Runnable() { // from class: com.seven.movie.agent.mvp.ui.fragment.GameCenterListFragment.1
                @Override // java.lang.Runnable
                public void run() {
                    ((GameCenterListPresenter) ((BaseFragment) GameCenterListFragment.this).mPresenter).refreshHistory(true);
                }
            });
            this.mGloadingHolder.withData("暂无游戏");
        }
    }

    @Override // com.seven.movie.common.base.HLWBasePageFragment, com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        initLoadingView();
        initRecyclerView();
    }

    @Override // com.seven.movie.common.base.HLWBasePageFragment
    public void initRecyclerView() {
        this.mLinearLayoutManager = new GridLayoutManager(getActivity(), 4);
        this.ptrRecyclerView.configRecyclerView(this.mLinearLayoutManager);
        getRvList().setPadding(0, 0, 0, (int) DeviceUtils.dpToPixel(getActivity(), 40.0f));
        getRvList().setClipToPadding(false);
        getRvList().setClipChildren(false);
    }

    public RecyclerView getRvList() {
        return this.ptrRecyclerView.getRecyclerView();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void showLoadingView() {
        this.loadingDialog.showDialog();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void hiddenLoading() {
        this.loadingDialog.hiddenDialog();
    }
}
