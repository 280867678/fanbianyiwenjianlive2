package com.seven.movie.search.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.search.mvp.presenter.SearchResultApplyMoviePresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class SearchResultApplyMovieFragment_MembersInjector implements MembersInjector<SearchResultApplyMovieFragment> {
    private final Provider<SearchResultApplyMoviePresenter> mPresenterProvider;

    public SearchResultApplyMovieFragment_MembersInjector(Provider<SearchResultApplyMoviePresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<SearchResultApplyMovieFragment> create(Provider<SearchResultApplyMoviePresenter> provider) {
        return new SearchResultApplyMovieFragment_MembersInjector(provider);
    }

    public void injectMembers(SearchResultApplyMovieFragment searchResultApplyMovieFragment) {
        BaseFragment_MembersInjector.injectMPresenter(searchResultApplyMovieFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
