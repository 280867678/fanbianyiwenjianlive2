package com.seven.movie.community.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.community.mvp.presenter.CommunityQueryPostsPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class CommunityQueryPostsFragment_MembersInjector implements MembersInjector<CommunityQueryPostsFragment> {
    private final Provider<CommunityQueryPostsPresenter> mPresenterProvider;

    public CommunityQueryPostsFragment_MembersInjector(Provider<CommunityQueryPostsPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<CommunityQueryPostsFragment> create(Provider<CommunityQueryPostsPresenter> provider) {
        return new CommunityQueryPostsFragment_MembersInjector(provider);
    }

    public void injectMembers(CommunityQueryPostsFragment communityQueryPostsFragment) {
        BaseFragment_MembersInjector.injectMPresenter(communityQueryPostsFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
