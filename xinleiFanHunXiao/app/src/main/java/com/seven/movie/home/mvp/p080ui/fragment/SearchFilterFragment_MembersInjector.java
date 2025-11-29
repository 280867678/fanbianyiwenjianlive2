package com.seven.movie.home.mvp.p080ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.home.mvp.presenter.SearchFilterPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.home.mvp.ui.fragment.SearchFilterFragment_MembersInjector */
/* loaded from: classes12.dex */
public final class SearchFilterFragment_MembersInjector implements MembersInjector<SearchFilterFragment> {
    private final Provider<SearchFilterPresenter> mPresenterProvider;

    public SearchFilterFragment_MembersInjector(Provider<SearchFilterPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<SearchFilterFragment> create(Provider<SearchFilterPresenter> provider) {
        return new SearchFilterFragment_MembersInjector(provider);
    }

    public void injectMembers(SearchFilterFragment searchFilterFragment) {
        BaseFragment_MembersInjector.injectMPresenter(searchFilterFragment, this.mPresenterProvider.get());
    }
}
