package com.seven.movie.home.mvp.p080ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.home.mvp.presenter.HomeContentPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.home.mvp.ui.fragment.HomeContentFragment_MembersInjector */
/* loaded from: classes12.dex */
public final class HomeContentFragment_MembersInjector implements MembersInjector<HomeContentFragment> {
    private final Provider<HomeContentPresenter> mPresenterProvider;

    public HomeContentFragment_MembersInjector(Provider<HomeContentPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<HomeContentFragment> create(Provider<HomeContentPresenter> provider) {
        return new HomeContentFragment_MembersInjector(provider);
    }

    public void injectMembers(HomeContentFragment homeContentFragment) {
        BaseFragment_MembersInjector.injectMPresenter(homeContentFragment, this.mPresenterProvider.get());
    }
}
