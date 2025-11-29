package com.seven.movie.svideo.mvp.p109ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.svideo.mvp.presenter.SearchResultLongVideoPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.svideo.mvp.ui.fragment.SearchResultLongVideoFragment_MembersInjector */
/* loaded from: classes5.dex */
public final class SearchResultLongVideoFragment_MembersInjector implements MembersInjector<SearchResultLongVideoFragment> {
    private final Provider<SearchResultLongVideoPresenter> mPresenterProvider;

    public SearchResultLongVideoFragment_MembersInjector(Provider<SearchResultLongVideoPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<SearchResultLongVideoFragment> create(Provider<SearchResultLongVideoPresenter> provider) {
        return new SearchResultLongVideoFragment_MembersInjector(provider);
    }

    public void injectMembers(SearchResultLongVideoFragment searchResultLongVideoFragment) {
        BaseFragment_MembersInjector.injectMPresenter(searchResultLongVideoFragment, this.mPresenterProvider.get());
    }
}
