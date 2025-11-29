package com.seven.movie.community.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.community.mvp.presenter.CommunityPagePresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class CommunityPageFragment_MembersInjector implements MembersInjector<CommunityPageFragment> {
    private final Provider<CommunityPagePresenter> mPresenterProvider;

    public CommunityPageFragment_MembersInjector(Provider<CommunityPagePresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<CommunityPageFragment> create(Provider<CommunityPagePresenter> provider) {
        return new CommunityPageFragment_MembersInjector(provider);
    }

    public void injectMembers(CommunityPageFragment communityPageFragment) {
        BaseFragment_MembersInjector.injectMPresenter(communityPageFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
