package com.seven.movie.agent.mvp.p063ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.seven.movie.agent.mvp.presenter.GameCenterNewMainPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.agent.mvp.ui.activity.GameCenterNewMainActivity_MembersInjector */
/* loaded from: classes9.dex */
public final class GameCenterNewMainActivity_MembersInjector implements MembersInjector<GameCenterNewMainActivity> {
    private final Provider<GameCenterNewMainPresenter> mPresenterProvider;

    public GameCenterNewMainActivity_MembersInjector(Provider<GameCenterNewMainPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<GameCenterNewMainActivity> create(Provider<GameCenterNewMainPresenter> provider) {
        return new GameCenterNewMainActivity_MembersInjector(provider);
    }

    public void injectMembers(GameCenterNewMainActivity gameCenterNewMainActivity) {
        BaseActivity_MembersInjector.injectMPresenter(gameCenterNewMainActivity, this.mPresenterProvider.get());
    }
}
