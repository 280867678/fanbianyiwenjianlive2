package com.seven.movie.live.mvp.ui.fragment;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.gyf.immersionbar.ImmersionBar;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.live.mvp.presenter.HLiveHomePresenter;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.ui.fragment.MLLiveHomeFragment;

@Route(path = "/live/HLiveHomeFragment")
public class HLiveHomeFragment extends MLLiveHomeFragment {
    private HLiveHomePresenter mPresenter;

    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        this.mPresenter = new HLiveHomePresenter(getActivity());
        if (SessionManager.getDefault().isSystemStartup() != null) {
            SLLiveSDK.getSingleton().loadOperationActivityDialog(this.mContext);
        }
    }

    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!z) {
            initImmersionBar();
        }
    }

    public void initImmersionBar() {
        ImmersionBar.with(getActivity()).statusBarDarkFont(true).init();
    }

    public void onResume() {
        super.onResume();
        this.mPresenter.updateLiveConfig();
    }

    public void onDestroy() {
        super.onDestroy();
        this.mPresenter.onDestroy();
    }
}
