package com.seven.movie.community.mvp.p073ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.community.mvp.presenter.CommunityEditListPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.community.mvp.ui.fragment.CommunityEditListFragment_MembersInjector */
/* loaded from: classes11.dex */
public final class CommunityEditListFragment_MembersInjector implements MembersInjector<CommunityEditListFragment> {
    private final Provider<CommunityEditListPresenter> mPresenterProvider;

    public CommunityEditListFragment_MembersInjector(Provider<CommunityEditListPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<CommunityEditListFragment> create(Provider<CommunityEditListPresenter> provider) {
        return new CommunityEditListFragment_MembersInjector(provider);
    }

    public void injectMembers(CommunityEditListFragment communityEditListFragment) {
        BaseFragment_MembersInjector.injectMPresenter(communityEditListFragment, this.mPresenterProvider.get());
    }
}
