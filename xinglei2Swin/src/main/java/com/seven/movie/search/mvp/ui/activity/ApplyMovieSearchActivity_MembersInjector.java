package com.seven.movie.search.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.search.mvp.presenter.ApplyMovieSearchPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class ApplyMovieSearchActivity_MembersInjector implements MembersInjector<ApplyMovieSearchActivity> {
    private final Provider<ApplyMovieSearchPresenter> mPresenterProvider;

    public ApplyMovieSearchActivity_MembersInjector(Provider<ApplyMovieSearchPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<ApplyMovieSearchActivity> create(Provider<ApplyMovieSearchPresenter> provider) {
        return new ApplyMovieSearchActivity_MembersInjector(provider);
    }

    public void injectMembers(ApplyMovieSearchActivity applyMovieSearchActivity) {
        BaseActivity_MembersInjector.injectMPresenter(applyMovieSearchActivity, (IPresenter) this.mPresenterProvider.get());
    }
}
