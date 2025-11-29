package com.seven.movie.search.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.search.mvp.presenter.SearchFilterPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class SearchFilterFragment_MembersInjector implements MembersInjector<SearchFilterFragment> {
    private final Provider<SearchFilterPresenter> mPresenterProvider;

    public SearchFilterFragment_MembersInjector(Provider<SearchFilterPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<SearchFilterFragment> create(Provider<SearchFilterPresenter> provider) {
        return new SearchFilterFragment_MembersInjector(provider);
    }

    public void injectMembers(SearchFilterFragment searchFilterFragment) {
        BaseFragment_MembersInjector.injectMPresenter(searchFilterFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
