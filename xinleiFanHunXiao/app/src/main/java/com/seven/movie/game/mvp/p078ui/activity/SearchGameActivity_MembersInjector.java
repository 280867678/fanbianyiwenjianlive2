package com.seven.movie.game.mvp.p078ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.game.mvp.presenter.SearchGamePresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.game.mvp.ui.activity.SearchGameActivity_MembersInjector */
/* loaded from: classes12.dex */
public final class SearchGameActivity_MembersInjector implements MembersInjector<SearchGameActivity> {
    private final Provider<SearchGamePresenter> mPresenterProvider;

    public SearchGameActivity_MembersInjector(Provider<SearchGamePresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<SearchGameActivity> create(Provider<SearchGamePresenter> provider) {
        return new SearchGameActivity_MembersInjector(provider);
    }

    public void injectMembers(SearchGameActivity searchGameActivity) {
        BaseActivity_MembersInjector.injectMPresenter(searchGameActivity, this.mPresenterProvider.get());
    }
}
