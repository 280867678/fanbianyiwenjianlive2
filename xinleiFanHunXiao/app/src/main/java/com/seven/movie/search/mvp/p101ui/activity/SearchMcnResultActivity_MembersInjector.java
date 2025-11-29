package com.seven.movie.search.mvp.p101ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.search.mvp.presenter.SearchMcnResultPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.search.mvp.ui.activity.SearchMcnResultActivity_MembersInjector */
/* loaded from: classes3.dex */
public final class SearchMcnResultActivity_MembersInjector implements MembersInjector<SearchMcnResultActivity> {
    private final Provider<SearchMcnResultPresenter> mPresenterProvider;

    public SearchMcnResultActivity_MembersInjector(Provider<SearchMcnResultPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<SearchMcnResultActivity> create(Provider<SearchMcnResultPresenter> provider) {
        return new SearchMcnResultActivity_MembersInjector(provider);
    }

    public void injectMembers(SearchMcnResultActivity searchMcnResultActivity) {
        BaseActivity_MembersInjector.injectMPresenter(searchMcnResultActivity, this.mPresenterProvider.get());
    }
}
