package com.seven.movie.community.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.community.mvp.presenter.CommunityApplyMovieEditPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes11.dex */
public final class CommunityApplyMovieEditFragment_MembersInjector implements MembersInjector<CommunityApplyMovieEditFragment> {
    private final Provider<CommunityApplyMovieEditPresenter> mPresenterProvider;

    public CommunityApplyMovieEditFragment_MembersInjector(Provider<CommunityApplyMovieEditPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<CommunityApplyMovieEditFragment> create(Provider<CommunityApplyMovieEditPresenter> provider) {
        return new CommunityApplyMovieEditFragment_MembersInjector(provider);
    }

    public void injectMembers(CommunityApplyMovieEditFragment communityApplyMovieEditFragment) {
        BaseFragment_MembersInjector.injectMPresenter(communityApplyMovieEditFragment, this.mPresenterProvider.get());
    }
}
