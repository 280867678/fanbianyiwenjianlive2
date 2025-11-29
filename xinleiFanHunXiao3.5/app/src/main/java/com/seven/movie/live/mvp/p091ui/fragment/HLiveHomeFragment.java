package com.seven.movie.live.mvp.p091ui.fragment;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.gyf.immersionbar.ImmersionBar;
import com.seven.movie.common.live.StartupLive;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.live.mvp.contract.ILiveHomeView;
import com.seven.movie.live.mvp.presenter.HLiveHomePresenter;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.p115ui.fragment.MLLiveHomeFragment;
import com.slzhibo.library.p115ui.view.widget.StateView;

@Route(path = RouterHub.Live.HOME)
/* renamed from: com.seven.movie.live.mvp.ui.fragment.HLiveHomeFragment */
/* loaded from: classes13.dex */
public class HLiveHomeFragment extends MLLiveHomeFragment implements ILiveHomeView {
    private HLiveHomePresenter mPresenter;

    @Override // com.slzhibo.library.base.BaseFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        this.mPresenter = new HLiveHomePresenter(getActivity(), this);
        if (SessionManager.getDefault().isSystemStartup()) {
            SLLiveSDK.getSingleton().loadOperationActivityDialog(this.mContext);
        }
    }

    @Override // com.slzhibo.library.p115ui.fragment.MLLiveHomeFragment, com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        super.initView(view, bundle);
        if (StartupLive.INSTANCE.isStartupLive()) {
            lambda$initListener$0$MLLiveHomeFragment();
        } else {
            showLiveInitLoading();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!z) {
            initImmersionBar();
        }
    }

    public void initImmersionBar() {
        ImmersionBar.with(getActivity()).statusBarDarkFont(true).init();
    }

    @Override // com.slzhibo.library.base.BaseFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.mPresenter.updateLiveConfig();
    }

    @Override // com.seven.movie.live.mvp.contract.ILiveHomeView
    public void showLiveInitLoading() {
        StateView stateView = this.mStateView;
        if (stateView != null) {
            stateView.showLoading();
        }
    }

    @Override // com.seven.movie.live.mvp.contract.ILiveHomeView
    public void hiddenLiveIntLoading() {
        lambda$initListener$0$MLLiveHomeFragment();
    }

    @Override // com.slzhibo.library.base.BaseFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.mPresenter.onDestroy();
    }
}
