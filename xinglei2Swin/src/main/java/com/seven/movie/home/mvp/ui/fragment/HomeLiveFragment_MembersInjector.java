package com.seven.movie.home.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.home.mvp.presenter.HomeLivePresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class HomeLiveFragment_MembersInjector implements MembersInjector<HomeLiveFragment> {
    private final Provider<HomeLivePresenter> mPresenterProvider;

    public HomeLiveFragment_MembersInjector(Provider<HomeLivePresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<HomeLiveFragment> create(Provider<HomeLivePresenter> provider) {
        return new HomeLiveFragment_MembersInjector(provider);
    }

    public void injectMembers(HomeLiveFragment homeLiveFragment) {
        BaseFragment_MembersInjector.injectMPresenter(homeLiveFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
