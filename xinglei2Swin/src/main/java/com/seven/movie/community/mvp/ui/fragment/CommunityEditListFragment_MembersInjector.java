package com.seven.movie.community.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.community.mvp.presenter.CommunityEditListPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class CommunityEditListFragment_MembersInjector implements MembersInjector<CommunityEditListFragment> {
    private final Provider<CommunityEditListPresenter> mPresenterProvider;

    public CommunityEditListFragment_MembersInjector(Provider<CommunityEditListPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<CommunityEditListFragment> create(Provider<CommunityEditListPresenter> provider) {
        return new CommunityEditListFragment_MembersInjector(provider);
    }

    public void injectMembers(CommunityEditListFragment communityEditListFragment) {
        BaseFragment_MembersInjector.injectMPresenter(communityEditListFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
