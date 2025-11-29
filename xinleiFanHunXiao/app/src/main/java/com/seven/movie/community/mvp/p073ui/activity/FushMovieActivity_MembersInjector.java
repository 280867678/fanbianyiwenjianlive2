package com.seven.movie.community.mvp.p073ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.community.mvp.presenter.FushMoviePresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.community.mvp.ui.activity.FushMovieActivity_MembersInjector */
/* loaded from: classes11.dex */
public final class FushMovieActivity_MembersInjector implements MembersInjector<FushMovieActivity> {
    private final Provider<FushMoviePresenter> mPresenterProvider;

    public FushMovieActivity_MembersInjector(Provider<FushMoviePresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<FushMovieActivity> create(Provider<FushMoviePresenter> provider) {
        return new FushMovieActivity_MembersInjector(provider);
    }

    public void injectMembers(FushMovieActivity fushMovieActivity) {
        BaseActivity_MembersInjector.injectMPresenter(fushMovieActivity, this.mPresenterProvider.get());
    }
}
