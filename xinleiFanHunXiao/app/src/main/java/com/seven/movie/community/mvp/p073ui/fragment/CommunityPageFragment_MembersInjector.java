package com.seven.movie.community.mvp.p073ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.community.mvp.presenter.CommunityPagePresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.community.mvp.ui.fragment.CommunityPageFragment_MembersInjector */
/* loaded from: classes11.dex */
public final class CommunityPageFragment_MembersInjector implements MembersInjector<CommunityPageFragment> {
    private final Provider<CommunityPagePresenter> mPresenterProvider;

    public CommunityPageFragment_MembersInjector(Provider<CommunityPagePresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<CommunityPageFragment> create(Provider<CommunityPagePresenter> provider) {
        return new CommunityPageFragment_MembersInjector(provider);
    }

    public void injectMembers(CommunityPageFragment communityPageFragment) {
        BaseFragment_MembersInjector.injectMPresenter(communityPageFragment, this.mPresenterProvider.get());
    }
}
