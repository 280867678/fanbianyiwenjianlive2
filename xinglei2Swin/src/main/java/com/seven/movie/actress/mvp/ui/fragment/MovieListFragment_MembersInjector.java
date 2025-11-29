package com.seven.movie.actress.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.actress.mvp.presenter.MovieListPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class MovieListFragment_MembersInjector implements MembersInjector<MovieListFragment> {
    private final Provider<MovieListPresenter> mPresenterProvider;

    public MovieListFragment_MembersInjector(Provider<MovieListPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<MovieListFragment> create(Provider<MovieListPresenter> provider) {
        return new MovieListFragment_MembersInjector(provider);
    }

    public void injectMembers(MovieListFragment movieListFragment) {
        BaseFragment_MembersInjector.injectMPresenter(movieListFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
