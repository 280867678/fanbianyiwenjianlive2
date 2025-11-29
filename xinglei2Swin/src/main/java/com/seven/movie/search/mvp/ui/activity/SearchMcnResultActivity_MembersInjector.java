package com.seven.movie.search.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.search.mvp.presenter.SearchMcnResultPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class SearchMcnResultActivity_MembersInjector implements MembersInjector<SearchMcnResultActivity> {
    private final Provider<SearchMcnResultPresenter> mPresenterProvider;

    public SearchMcnResultActivity_MembersInjector(Provider<SearchMcnResultPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<SearchMcnResultActivity> create(Provider<SearchMcnResultPresenter> provider) {
        return new SearchMcnResultActivity_MembersInjector(provider);
    }

    public void injectMembers(SearchMcnResultActivity searchMcnResultActivity) {
        BaseActivity_MembersInjector.injectMPresenter(searchMcnResultActivity, (IPresenter) this.mPresenterProvider.get());
    }
}
