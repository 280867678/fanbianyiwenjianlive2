package com.seven.movie.search.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.search.mvp.presenter.SearchNewPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class SearchNewFragment_MembersInjector implements MembersInjector<SearchNewFragment> {
    private final Provider<SearchNewPresenter> mPresenterProvider;

    public SearchNewFragment_MembersInjector(Provider<SearchNewPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<SearchNewFragment> create(Provider<SearchNewPresenter> provider) {
        return new SearchNewFragment_MembersInjector(provider);
    }

    public void injectMembers(SearchNewFragment searchNewFragment) {
        BaseFragment_MembersInjector.injectMPresenter(searchNewFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
