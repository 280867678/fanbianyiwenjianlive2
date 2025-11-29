package com.seven.movie.community.mvp.p073ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.community.mvp.presenter.CommunityApplyMoviePresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.community.mvp.ui.fragment.CommunityApplyMovieFragment_MembersInjector */
/* loaded from: classes11.dex */
public final class CommunityApplyMovieFragment_MembersInjector implements MembersInjector<CommunityApplyMovieFragment> {
    private final Provider<CommunityApplyMoviePresenter> mPresenterProvider;

    public CommunityApplyMovieFragment_MembersInjector(Provider<CommunityApplyMoviePresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<CommunityApplyMovieFragment> create(Provider<CommunityApplyMoviePresenter> provider) {
        return new CommunityApplyMovieFragment_MembersInjector(provider);
    }

    public void injectMembers(CommunityApplyMovieFragment communityApplyMovieFragment) {
        BaseFragment_MembersInjector.injectMPresenter(communityApplyMovieFragment, this.mPresenterProvider.get());
    }
}
