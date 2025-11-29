package com.seven.movie.agent.mvp.p063ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.agent.mvp.presenter.GameCenterPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.agent.mvp.ui.activity.GameCenterActivity_MembersInjector */
/* loaded from: classes9.dex */
public final class GameCenterActivity_MembersInjector implements MembersInjector<GameCenterActivity> {
    private final Provider<GameCenterPresenter> mPresenterProvider;

    public GameCenterActivity_MembersInjector(Provider<GameCenterPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<GameCenterActivity> create(Provider<GameCenterPresenter> provider) {
        return new GameCenterActivity_MembersInjector(provider);
    }

    public void injectMembers(GameCenterActivity gameCenterActivity) {
        BaseActivity_MembersInjector.injectMPresenter(gameCenterActivity, this.mPresenterProvider.get());
    }
}
