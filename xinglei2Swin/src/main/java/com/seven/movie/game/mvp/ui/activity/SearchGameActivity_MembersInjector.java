package com.seven.movie.game.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.game.mvp.presenter.SearchGamePresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class SearchGameActivity_MembersInjector implements MembersInjector<SearchGameActivity> {
    private final Provider<SearchGamePresenter> mPresenterProvider;

    public SearchGameActivity_MembersInjector(Provider<SearchGamePresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<SearchGameActivity> create(Provider<SearchGamePresenter> provider) {
        return new SearchGameActivity_MembersInjector(provider);
    }

    public void injectMembers(SearchGameActivity searchGameActivity) {
        BaseActivity_MembersInjector.injectMPresenter(searchGameActivity, (IPresenter) this.mPresenterProvider.get());
    }
}
