package com.seven.movie.community.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.community.mvp.presenter.CommunityTagPagePresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class CommunityTagPageFragment_MembersInjector implements MembersInjector<CommunityTagPageFragment> {
    private final Provider<CommunityTagPagePresenter> mPresenterProvider;

    public CommunityTagPageFragment_MembersInjector(Provider<CommunityTagPagePresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<CommunityTagPageFragment> create(Provider<CommunityTagPagePresenter> provider) {
        return new CommunityTagPageFragment_MembersInjector(provider);
    }

    public void injectMembers(CommunityTagPageFragment communityTagPageFragment) {
        BaseFragment_MembersInjector.injectMPresenter(communityTagPageFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
