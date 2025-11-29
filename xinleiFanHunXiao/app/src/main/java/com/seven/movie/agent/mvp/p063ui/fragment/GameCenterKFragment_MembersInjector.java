package com.seven.movie.agent.mvp.p063ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.agent.mvp.presenter.GameCenterKPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.agent.mvp.ui.fragment.GameCenterKFragment_MembersInjector */
/* loaded from: classes9.dex */
public final class GameCenterKFragment_MembersInjector implements MembersInjector<GameCenterKFragment> {
    private final Provider<GameCenterKPresenter> mPresenterProvider;

    public GameCenterKFragment_MembersInjector(Provider<GameCenterKPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<GameCenterKFragment> create(Provider<GameCenterKPresenter> provider) {
        return new GameCenterKFragment_MembersInjector(provider);
    }

    public void injectMembers(GameCenterKFragment gameCenterKFragment) {
        BaseFragment_MembersInjector.injectMPresenter(gameCenterKFragment, this.mPresenterProvider.get());
    }
}
