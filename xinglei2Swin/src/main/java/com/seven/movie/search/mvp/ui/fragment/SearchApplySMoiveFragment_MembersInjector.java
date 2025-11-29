package com.seven.movie.search.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.search.mvp.presenter.SearchApplySMoivePresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class SearchApplySMoiveFragment_MembersInjector implements MembersInjector<SearchApplySMoiveFragment> {
    private final Provider<SearchApplySMoivePresenter> mPresenterProvider;

    public SearchApplySMoiveFragment_MembersInjector(Provider<SearchApplySMoivePresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<SearchApplySMoiveFragment> create(Provider<SearchApplySMoivePresenter> provider) {
        return new SearchApplySMoiveFragment_MembersInjector(provider);
    }

    public void injectMembers(SearchApplySMoiveFragment searchApplySMoiveFragment) {
        BaseFragment_MembersInjector.injectMPresenter(searchApplySMoiveFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
