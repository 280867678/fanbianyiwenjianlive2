package com.seven.movie.search.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.search.mvp.presenter.SearchResultNewPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class SearchResultNewFragment_MembersInjector implements MembersInjector<SearchResultNewFragment> {
    private final Provider<SearchResultNewPresenter> mPresenterProvider;

    public SearchResultNewFragment_MembersInjector(Provider<SearchResultNewPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<SearchResultNewFragment> create(Provider<SearchResultNewPresenter> provider) {
        return new SearchResultNewFragment_MembersInjector(provider);
    }

    public void injectMembers(SearchResultNewFragment searchResultNewFragment) {
        BaseFragment_MembersInjector.injectMPresenter(searchResultNewFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
