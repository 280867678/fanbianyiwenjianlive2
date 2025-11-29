package com.seven.movie.community.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.community.mvp.presenter.CommunityPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class CommunityFragment_MembersInjector implements MembersInjector<CommunityFragment> {
    private final Provider<CommunityPresenter> mPresenterProvider;

    public CommunityFragment_MembersInjector(Provider<CommunityPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<CommunityFragment> create(Provider<CommunityPresenter> provider) {
        return new CommunityFragment_MembersInjector(provider);
    }

    public void injectMembers(CommunityFragment communityFragment) {
        BaseFragment_MembersInjector.injectMPresenter(communityFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
