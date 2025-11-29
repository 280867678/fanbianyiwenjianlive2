package com.seven.movie.search.mvp.p101ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.search.mvp.presenter.SearchResultApplyMoviePresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.search.mvp.ui.fragment.SearchResultApplyMovieFragment_MembersInjector */
/* loaded from: classes3.dex */
public final class SearchResultApplyMovieFragment_MembersInjector implements MembersInjector<SearchResultApplyMovieFragment> {
    private final Provider<SearchResultApplyMoviePresenter> mPresenterProvider;

    public SearchResultApplyMovieFragment_MembersInjector(Provider<SearchResultApplyMoviePresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<SearchResultApplyMovieFragment> create(Provider<SearchResultApplyMoviePresenter> provider) {
        return new SearchResultApplyMovieFragment_MembersInjector(provider);
    }

    public void injectMembers(SearchResultApplyMovieFragment searchResultApplyMovieFragment) {
        BaseFragment_MembersInjector.injectMPresenter(searchResultApplyMovieFragment, this.mPresenterProvider.get());
    }
}
