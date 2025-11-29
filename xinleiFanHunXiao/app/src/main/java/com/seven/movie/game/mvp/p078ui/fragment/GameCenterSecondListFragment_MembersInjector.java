package com.seven.movie.game.mvp.p078ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.game.mvp.presenter.GameCenterSecondListPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.game.mvp.ui.fragment.GameCenterSecondListFragment_MembersInjector */
/* loaded from: classes12.dex */
public final class GameCenterSecondListFragment_MembersInjector implements MembersInjector<GameCenterSecondListFragment> {
    private final Provider<GameCenterSecondListPresenter> mPresenterProvider;

    public GameCenterSecondListFragment_MembersInjector(Provider<GameCenterSecondListPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<GameCenterSecondListFragment> create(Provider<GameCenterSecondListPresenter> provider) {
        return new GameCenterSecondListFragment_MembersInjector(provider);
    }

    public void injectMembers(GameCenterSecondListFragment gameCenterSecondListFragment) {
        BaseFragment_MembersInjector.injectMPresenter(gameCenterSecondListFragment, this.mPresenterProvider.get());
    }
}
