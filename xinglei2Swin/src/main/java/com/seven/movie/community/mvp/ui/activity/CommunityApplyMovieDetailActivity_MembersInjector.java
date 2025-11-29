package com.seven.movie.community.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.community.mvp.presenter.CommunityApplyMovieDetailPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class CommunityApplyMovieDetailActivity_MembersInjector implements MembersInjector<CommunityApplyMovieDetailActivity> {
    private final Provider<CommunityApplyMovieDetailPresenter> mPresenterProvider;

    public CommunityApplyMovieDetailActivity_MembersInjector(Provider<CommunityApplyMovieDetailPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<CommunityApplyMovieDetailActivity> create(Provider<CommunityApplyMovieDetailPresenter> provider) {
        return new CommunityApplyMovieDetailActivity_MembersInjector(provider);
    }

    public void injectMembers(CommunityApplyMovieDetailActivity communityApplyMovieDetailActivity) {
        BaseActivity_MembersInjector.injectMPresenter(communityApplyMovieDetailActivity, (IPresenter) this.mPresenterProvider.get());
    }
}
