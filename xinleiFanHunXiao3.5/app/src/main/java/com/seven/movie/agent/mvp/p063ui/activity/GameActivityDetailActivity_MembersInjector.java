package com.seven.movie.agent.mvp.p063ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.agent.mvp.presenter.GameActivityDetailPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.agent.mvp.ui.activity.GameActivityDetailActivity_MembersInjector */
/* loaded from: classes9.dex */
public final class GameActivityDetailActivity_MembersInjector implements MembersInjector<GameActivityDetailActivity> {
    private final Provider<GameActivityDetailPresenter> mPresenterProvider;

    public GameActivityDetailActivity_MembersInjector(Provider<GameActivityDetailPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<GameActivityDetailActivity> create(Provider<GameActivityDetailPresenter> provider) {
        return new GameActivityDetailActivity_MembersInjector(provider);
    }

    public void injectMembers(GameActivityDetailActivity gameActivityDetailActivity) {
        BaseActivity_MembersInjector.injectMPresenter(gameActivityDetailActivity, this.mPresenterProvider.get());
    }
}
