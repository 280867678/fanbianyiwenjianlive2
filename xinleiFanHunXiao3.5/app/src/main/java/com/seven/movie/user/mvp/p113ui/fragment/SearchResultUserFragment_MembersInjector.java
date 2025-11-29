package com.seven.movie.user.mvp.p113ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.user.mvp.presenter.SearchResultUserPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.mvp.ui.fragment.SearchResultUserFragment_MembersInjector */
/* loaded from: classes6.dex */
public final class SearchResultUserFragment_MembersInjector implements MembersInjector<SearchResultUserFragment> {
    private final Provider<SearchResultUserPresenter> mPresenterProvider;

    public SearchResultUserFragment_MembersInjector(Provider<SearchResultUserPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<SearchResultUserFragment> create(Provider<SearchResultUserPresenter> provider) {
        return new SearchResultUserFragment_MembersInjector(provider);
    }

    public void injectMembers(SearchResultUserFragment searchResultUserFragment) {
        BaseFragment_MembersInjector.injectMPresenter(searchResultUserFragment, this.mPresenterProvider.get());
    }
}
