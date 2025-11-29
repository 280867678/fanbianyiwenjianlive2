package com.jess.arms.base;

import androidx.fragment.app.Fragment;
import com.jess.arms.mvp.IPresenter;
import java.util.List;

public abstract class BaseLazyLoadFragment<P extends IPresenter> extends BaseFragment<P> {
    private boolean isDataLoaded;
    private boolean isViewCreated;
    private boolean isVisibleToUser;

    protected abstract void lazyLoadData();

    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        this.isVisibleToUser = z;
        tryLoadData();
    }

    public void onResume() {
        super.onResume();
        this.isViewCreated = true;
        tryLoadData();
    }

    private boolean isParentVisible() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (!(parentFragment instanceof BaseLazyLoadFragment) || !((BaseLazyLoadFragment) parentFragment).isVisibleToUser) {
                return false;
            }
        }
        return true;
    }

    private void dispatchParentVisibleState() {
        List<Fragment> fragments = getChildFragmentManager().getFragments();
        if (!fragments.isEmpty()) {
            for (Fragment fragment : fragments) {
                if (fragment instanceof BaseLazyLoadFragment) {
                    BaseLazyLoadFragment baseLazyLoadFragment = (BaseLazyLoadFragment) fragment;
                    if (baseLazyLoadFragment.isVisibleToUser) {
                        baseLazyLoadFragment.tryLoadData();
                    }
                }
            }
        }
    }

    public void tryLoadData() {
        if (this.isViewCreated && this.isVisibleToUser && isParentVisible() && !this.isDataLoaded) {
            lazyLoadData();
            this.isDataLoaded = true;
            dispatchParentVisibleState();
        }
    }
}
