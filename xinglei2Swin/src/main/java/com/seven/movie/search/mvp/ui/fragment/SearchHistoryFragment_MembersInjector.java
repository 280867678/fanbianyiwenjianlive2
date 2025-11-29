package com.seven.movie.search.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.search.mvp.presenter.SearchHistoryPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class SearchHistoryFragment_MembersInjector implements MembersInjector<SearchHistoryFragment> {
    private final Provider<SearchHistoryPresenter> mPresenterProvider;

    public SearchHistoryFragment_MembersInjector(Provider<SearchHistoryPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<SearchHistoryFragment> create(Provider<SearchHistoryPresenter> provider) {
        return new SearchHistoryFragment_MembersInjector(provider);
    }

    public void injectMembers(SearchHistoryFragment searchHistoryFragment) {
        BaseFragment_MembersInjector.injectMPresenter(searchHistoryFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
