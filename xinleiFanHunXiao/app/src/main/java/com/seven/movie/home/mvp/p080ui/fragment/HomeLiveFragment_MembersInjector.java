package com.seven.movie.home.mvp.p080ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.home.mvp.presenter.HomeLivePresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.home.mvp.ui.fragment.HomeLiveFragment_MembersInjector */
/* loaded from: classes12.dex */
public final class HomeLiveFragment_MembersInjector implements MembersInjector<HomeLiveFragment> {
    private final Provider<HomeLivePresenter> mPresenterProvider;

    public HomeLiveFragment_MembersInjector(Provider<HomeLivePresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<HomeLiveFragment> create(Provider<HomeLivePresenter> provider) {
        return new HomeLiveFragment_MembersInjector(provider);
    }

    public void injectMembers(HomeLiveFragment homeLiveFragment) {
        BaseFragment_MembersInjector.injectMPresenter(homeLiveFragment, this.mPresenterProvider.get());
    }
}
