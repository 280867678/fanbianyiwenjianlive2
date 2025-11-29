package com.seven.movie.search.mvp.p101ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.search.mvp.presenter.SearchApplyLongMoivePresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.search.mvp.ui.fragment.SearchApplyLongMoiveFragment_MembersInjector */
/* loaded from: classes3.dex */
public final class SearchApplyLongMoiveFragment_MembersInjector implements MembersInjector<SearchApplyLongMoiveFragment> {
    private final Provider<SearchApplyLongMoivePresenter> mPresenterProvider;

    public SearchApplyLongMoiveFragment_MembersInjector(Provider<SearchApplyLongMoivePresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<SearchApplyLongMoiveFragment> create(Provider<SearchApplyLongMoivePresenter> provider) {
        return new SearchApplyLongMoiveFragment_MembersInjector(provider);
    }

    public void injectMembers(SearchApplyLongMoiveFragment searchApplyLongMoiveFragment) {
        BaseFragment_MembersInjector.injectMPresenter(searchApplyLongMoiveFragment, this.mPresenterProvider.get());
    }
}
