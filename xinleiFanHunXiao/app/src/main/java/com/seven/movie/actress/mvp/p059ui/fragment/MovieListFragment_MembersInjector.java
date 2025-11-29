package com.seven.movie.actress.mvp.p059ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.actress.mvp.presenter.MovieListPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.actress.mvp.ui.fragment.MovieListFragment_MembersInjector */
/* loaded from: classes8.dex */
public final class MovieListFragment_MembersInjector implements MembersInjector<MovieListFragment> {
    private final Provider<MovieListPresenter> mPresenterProvider;

    public MovieListFragment_MembersInjector(Provider<MovieListPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<MovieListFragment> create(Provider<MovieListPresenter> provider) {
        return new MovieListFragment_MembersInjector(provider);
    }

    public void injectMembers(MovieListFragment movieListFragment) {
        BaseFragment_MembersInjector.injectMPresenter(movieListFragment, this.mPresenterProvider.get());
    }
}
