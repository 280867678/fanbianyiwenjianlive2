package com.seven.movie.search.mvp.p101ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.search.mvp.presenter.SearchApplySMoivePresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.search.mvp.ui.fragment.SearchApplySMoiveFragment_MembersInjector */
/* loaded from: classes3.dex */
public final class SearchApplySMoiveFragment_MembersInjector implements MembersInjector<SearchApplySMoiveFragment> {
    private final Provider<SearchApplySMoivePresenter> mPresenterProvider;

    public SearchApplySMoiveFragment_MembersInjector(Provider<SearchApplySMoivePresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<SearchApplySMoiveFragment> create(Provider<SearchApplySMoivePresenter> provider) {
        return new SearchApplySMoiveFragment_MembersInjector(provider);
    }

    public void injectMembers(SearchApplySMoiveFragment searchApplySMoiveFragment) {
        BaseFragment_MembersInjector.injectMPresenter(searchApplySMoiveFragment, this.mPresenterProvider.get());
    }
}
