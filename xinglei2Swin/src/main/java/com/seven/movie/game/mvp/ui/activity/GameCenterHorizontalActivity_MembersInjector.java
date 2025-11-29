package com.seven.movie.game.mvp.ui.activity;

import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.game.mvp.presenter.GameCenterHorizontalPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class GameCenterHorizontalActivity_MembersInjector implements MembersInjector<GameCenterHorizontalActivity> {
    private final Provider<GameCenterHorizontalPresenter> mPresenterProvider;

    public GameCenterHorizontalActivity_MembersInjector(Provider<GameCenterHorizontalPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<GameCenterHorizontalActivity> create(Provider<GameCenterHorizontalPresenter> provider) {
        return new GameCenterHorizontalActivity_MembersInjector(provider);
    }

    public void injectMembers(GameCenterHorizontalActivity gameCenterHorizontalActivity) {
        BaseActivity_MembersInjector.injectMPresenter(gameCenterHorizontalActivity, (IPresenter) this.mPresenterProvider.get());
    }
}
