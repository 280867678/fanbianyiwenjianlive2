package com.seven.movie.live.mvp.ui.fragment;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.gyf.immersionbar.ImmersionBar;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.live.mvp.presenter.HLiveHomePresenter;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.ui.fragment.MLLiveHomeFragment;

@Route(path = RouterHub.Live.HOME)
/* loaded from: classes13.dex */
public class HLiveHomeFragment extends MLLiveHomeFragment {
    private HLiveHomePresenter mPresenter;

    @Override // com.slzhibo.library.base.BaseFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        this.mPresenter = new HLiveHomePresenter(getActivity());
        if (SessionManager.getDefault().isSystemStartup()) {
            SLLiveSDK.getSingleton().loadOperationActivityDialog(this.mContext);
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

    @Override // com.slzhibo.library.base.BaseFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.mPresenter.onDestroy();
    }
}
