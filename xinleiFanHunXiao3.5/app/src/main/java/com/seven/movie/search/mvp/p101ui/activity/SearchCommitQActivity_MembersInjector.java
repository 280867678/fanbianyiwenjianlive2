package com.seven.movie.search.mvp.p101ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.search.mvp.presenter.SearchCommitQPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.search.mvp.ui.activity.SearchCommitQActivity_MembersInjector */
/* loaded from: classes3.dex */
public final class SearchCommitQActivity_MembersInjector implements MembersInjector<SearchCommitQActivity> {
    private final Provider<SearchCommitQPresenter> mPresenterProvider;

    public SearchCommitQActivity_MembersInjector(Provider<SearchCommitQPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<SearchCommitQActivity> create(Provider<SearchCommitQPresenter> provider) {
        return new SearchCommitQActivity_MembersInjector(provider);
    }

    public void injectMembers(SearchCommitQActivity searchCommitQActivity) {
        BaseActivity_MembersInjector.injectMPresenter(searchCommitQActivity, this.mPresenterProvider.get());
    }
}
