package com.seven.movie.search.mvp.p101ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.search.mvp.presenter.SearchHotPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.search.mvp.ui.fragment.SearchHotFragment_MembersInjector */
/* loaded from: classes3.dex */
public final class SearchHotFragment_MembersInjector implements MembersInjector<SearchHotFragment> {
    private final Provider<SearchHotPresenter> mPresenterProvider;

    public SearchHotFragment_MembersInjector(Provider<SearchHotPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<SearchHotFragment> create(Provider<SearchHotPresenter> provider) {
        return new SearchHotFragment_MembersInjector(provider);
    }

    public void injectMembers(SearchHotFragment searchHotFragment) {
        BaseFragment_MembersInjector.injectMPresenter(searchHotFragment, this.mPresenterProvider.get());
    }
}
