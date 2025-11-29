package com.seven.movie.community.mvp.p073ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.community.mvp.presenter.CommunityQueryPostsPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.community.mvp.ui.fragment.CommunityQueryPostsFragment_MembersInjector */
/* loaded from: classes11.dex */
public final class CommunityQueryPostsFragment_MembersInjector implements MembersInjector<CommunityQueryPostsFragment> {
    private final Provider<CommunityQueryPostsPresenter> mPresenterProvider;

    public CommunityQueryPostsFragment_MembersInjector(Provider<CommunityQueryPostsPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<CommunityQueryPostsFragment> create(Provider<CommunityQueryPostsPresenter> provider) {
        return new CommunityQueryPostsFragment_MembersInjector(provider);
    }

    public void injectMembers(CommunityQueryPostsFragment communityQueryPostsFragment) {
        BaseFragment_MembersInjector.injectMPresenter(communityQueryPostsFragment, this.mPresenterProvider.get());
    }
}
