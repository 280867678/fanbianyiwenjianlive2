package com.seven.movie.search.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.search.mvp.presenter.SearchCommitQPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class SearchCommitQActivity_MembersInjector implements MembersInjector<SearchCommitQActivity> {
    private final Provider<SearchCommitQPresenter> mPresenterProvider;

    public SearchCommitQActivity_MembersInjector(Provider<SearchCommitQPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<SearchCommitQActivity> create(Provider<SearchCommitQPresenter> provider) {
        return new SearchCommitQActivity_MembersInjector(provider);
    }

    public void injectMembers(SearchCommitQActivity searchCommitQActivity) {
        BaseActivity_MembersInjector.injectMPresenter(searchCommitQActivity, (IPresenter) this.mPresenterProvider.get());
    }
}
