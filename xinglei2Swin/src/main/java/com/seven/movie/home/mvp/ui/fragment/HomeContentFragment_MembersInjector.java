package com.seven.movie.home.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.home.mvp.presenter.HomeContentPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class HomeContentFragment_MembersInjector implements MembersInjector<HomeContentFragment> {
    private final Provider<HomeContentPresenter> mPresenterProvider;

    public HomeContentFragment_MembersInjector(Provider<HomeContentPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<HomeContentFragment> create(Provider<HomeContentPresenter> provider) {
        return new HomeContentFragment_MembersInjector(provider);
    }

    public void injectMembers(HomeContentFragment homeContentFragment) {
        BaseFragment_MembersInjector.injectMPresenter(homeContentFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
