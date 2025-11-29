package com.seven.movie.home.mvp.p080ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.home.mvp.presenter.HomePresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.home.mvp.ui.fragment.HomeFragment_MembersInjector */
/* loaded from: classes12.dex */
public final class HomeFragment_MembersInjector implements MembersInjector<HomeFragment> {
    private final Provider<HomePresenter> mPresenterProvider;

    public HomeFragment_MembersInjector(Provider<HomePresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<HomeFragment> create(Provider<HomePresenter> provider) {
        return new HomeFragment_MembersInjector(provider);
    }

    public void injectMembers(HomeFragment homeFragment) {
        BaseFragment_MembersInjector.injectMPresenter(homeFragment, this.mPresenterProvider.get());
    }
}
