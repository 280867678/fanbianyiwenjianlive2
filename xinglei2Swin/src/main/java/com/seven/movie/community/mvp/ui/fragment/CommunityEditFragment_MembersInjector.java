package com.seven.movie.community.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.community.mvp.presenter.CommunityEditPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class CommunityEditFragment_MembersInjector implements MembersInjector<CommunityEditFragment> {
    private final Provider<CommunityEditPresenter> mPresenterProvider;

    public CommunityEditFragment_MembersInjector(Provider<CommunityEditPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<CommunityEditFragment> create(Provider<CommunityEditPresenter> provider) {
        return new CommunityEditFragment_MembersInjector(provider);
    }

    public void injectMembers(CommunityEditFragment communityEditFragment) {
        BaseFragment_MembersInjector.injectMPresenter(communityEditFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
