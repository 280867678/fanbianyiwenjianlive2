package com.seven.movie.community.mvp.p073ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.community.mvp.presenter.CommunityApplyMovieEditItemPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.community.mvp.ui.fragment.CommunityApplyMovieEditItemFragment_MembersInjector */
/* loaded from: classes11.dex */
public final class CommunityApplyMovieEditItemFragment_MembersInjector implements MembersInjector<CommunityApplyMovieEditItemFragment> {
    private final Provider<CommunityApplyMovieEditItemPresenter> mPresenterProvider;

    public CommunityApplyMovieEditItemFragment_MembersInjector(Provider<CommunityApplyMovieEditItemPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<CommunityApplyMovieEditItemFragment> create(Provider<CommunityApplyMovieEditItemPresenter> provider) {
        return new CommunityApplyMovieEditItemFragment_MembersInjector(provider);
    }

    public void injectMembers(CommunityApplyMovieEditItemFragment communityApplyMovieEditItemFragment) {
        BaseFragment_MembersInjector.injectMPresenter(communityApplyMovieEditItemFragment, this.mPresenterProvider.get());
    }
}
