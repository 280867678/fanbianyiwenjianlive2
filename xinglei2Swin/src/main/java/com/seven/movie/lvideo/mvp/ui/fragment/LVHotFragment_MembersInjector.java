package com.seven.movie.lvideo.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.lvideo.mvp.presenter.LVHotPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class LVHotFragment_MembersInjector implements MembersInjector<LVHotFragment> {
    private final Provider<LVHotPresenter> mPresenterProvider;

    public LVHotFragment_MembersInjector(Provider<LVHotPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<LVHotFragment> create(Provider<LVHotPresenter> provider) {
        return new LVHotFragment_MembersInjector(provider);
    }

    public void injectMembers(LVHotFragment lVHotFragment) {
        BaseFragment_MembersInjector.injectMPresenter(lVHotFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
