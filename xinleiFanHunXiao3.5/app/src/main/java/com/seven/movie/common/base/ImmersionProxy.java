package com.seven.movie.common.base;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.gyf.immersionbar.ImmersionBar;

/* loaded from: classes10.dex */
public class ImmersionProxy {
    public boolean isVisibleToUser;
    private Fragment mFragment;
    private ImmersionOwner mImmersionOwner;
    private boolean mIsActivityCreated;
    private boolean mIsLazyAfterView;
    private boolean mIsLazyBeforeView;

    public ImmersionProxy(Fragment fragment) {
        this.mFragment = fragment;
        if (fragment instanceof ImmersionOwner) {
            this.mImmersionOwner = (ImmersionOwner) fragment;
            return;
        }
        throw new IllegalArgumentException("Fragment请实现ImmersionOwner接口");
    }

    public void setUserVisibleHint(boolean z) {
        this.isVisibleToUser = z;
        Fragment fragment = this.mFragment;
        if (fragment == null) {
            return;
        }
        if (fragment.getUserVisibleHint()) {
            if (!this.mIsLazyBeforeView) {
                this.mImmersionOwner.onLazyBeforeView();
                this.mIsLazyBeforeView = true;
            }
            if (this.mIsActivityCreated && this.mFragment.getUserVisibleHint()) {
                if (this.mImmersionOwner.immersionBarEnabled()) {
                    this.mImmersionOwner.initImmersionBar();
                }
                if (!this.mIsLazyAfterView) {
                    this.mImmersionOwner.onLazyAfterView();
                    this.mIsLazyAfterView = true;
                }
                this.mImmersionOwner.onPageResume();
            }
        } else if (this.mIsActivityCreated) {
            this.mImmersionOwner.onPagePause();
        }
    }

    public void onCreate(@Nullable Bundle bundle) {
        Fragment fragment = this.mFragment;
        if (fragment != null && fragment.getUserVisibleHint() && !this.mIsLazyBeforeView) {
            this.mImmersionOwner.onLazyBeforeView();
            this.mIsLazyBeforeView = true;
        }
    }

    public void onActivityCreated(@Nullable Bundle bundle) {
        this.mIsActivityCreated = true;
        Fragment fragment = this.mFragment;
        if (fragment != null && fragment.getUserVisibleHint()) {
            if (this.mImmersionOwner.immersionBarEnabled()) {
                this.mImmersionOwner.initImmersionBar();
            }
            if (!this.mIsLazyAfterView) {
                this.mImmersionOwner.onLazyAfterView();
                this.mIsLazyAfterView = true;
            }
        }
    }

    public void onResume() {
        Fragment fragment = this.mFragment;
        if (fragment == null) {
            return;
        }
        if (fragment.isVisible() || this.mFragment.getUserVisibleHint()) {
            this.mImmersionOwner.onPageResume();
        }
    }

    public void onPause() {
        if (this.mFragment != null) {
            this.mImmersionOwner.onPagePause();
        }
    }

    public void onDestroy() {
        this.mFragment = null;
        this.mImmersionOwner = null;
    }

    public void onConfigurationChanged(Configuration configuration) {
        Fragment fragment = this.mFragment;
        if (fragment != null && fragment.getUserVisibleHint() && this.mImmersionOwner.immersionBarEnabled()) {
            this.mImmersionOwner.initImmersionBar();
        }
    }

    public void onHiddenChanged(boolean z) {
        Fragment fragment = this.mFragment;
        if (fragment != null) {
            fragment.setUserVisibleHint(!z);
        }
    }

    public boolean isUserVisibleHint() {
        Fragment fragment = this.mFragment;
        if (fragment != null) {
            return fragment.getUserVisibleHint();
        }
        return false;
    }

    public void statusBarDarkFont() {
        ImmersionBar.with(this.mFragment).statusBarDarkFont(true, 0.2f).init();
    }

    public void statusBarDarkFont(View view) {
        ImmersionBar.with(this.mFragment).statusBarView(view).statusBarDarkFont(true, 0.2f).init();
    }

    public void statusBarWhiteFont() {
        ImmersionBar.with(this.mFragment).statusBarDarkFont(false).init();
    }

    public void statusBarWhiteFont(View view) {
        ImmersionBar.with(this.mFragment).statusBarView(view).statusBarDarkFont(false).init();
    }
}
