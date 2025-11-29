package com.seven.movie.lvideo.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.lvideo.mvp.presenter.SearchResultShortVideoPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class SearchResultShortVideoFragment_MembersInjector implements MembersInjector<SearchResultShortVideoFragment> {
    private final Provider<SearchResultShortVideoPresenter> mPresenterProvider;

    public SearchResultShortVideoFragment_MembersInjector(Provider<SearchResultShortVideoPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<SearchResultShortVideoFragment> create(Provider<SearchResultShortVideoPresenter> provider) {
        return new SearchResultShortVideoFragment_MembersInjector(provider);
    }

    public void injectMembers(SearchResultShortVideoFragment searchResultShortVideoFragment) {
        BaseFragment_MembersInjector.injectMPresenter(searchResultShortVideoFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
