package com.seven.movie.svideo.mvp.p109ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.svideo.mvp.presenter.SearchResultLongVideoFilterPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.svideo.mvp.ui.fragment.SearchResultLongVideoFilterFragment_MembersInjector */
/* loaded from: classes5.dex */
public final class SearchResultLongVideoFilterFragment_MembersInjector implements MembersInjector<SearchResultLongVideoFilterFragment> {
    private final Provider<SearchResultLongVideoFilterPresenter> mPresenterProvider;

    public SearchResultLongVideoFilterFragment_MembersInjector(Provider<SearchResultLongVideoFilterPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<SearchResultLongVideoFilterFragment> create(Provider<SearchResultLongVideoFilterPresenter> provider) {
        return new SearchResultLongVideoFilterFragment_MembersInjector(provider);
    }

    public void injectMembers(SearchResultLongVideoFilterFragment searchResultLongVideoFilterFragment) {
        BaseFragment_MembersInjector.injectMPresenter(searchResultLongVideoFilterFragment, this.mPresenterProvider.get());
    }
}
