package com.seven.movie.agent.mvp.p063ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.agent.mvp.presenter.GameCenterNewPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.agent.mvp.ui.fragment.GameCenterNewFragment_MembersInjector */
/* loaded from: classes9.dex */
public final class GameCenterNewFragment_MembersInjector implements MembersInjector<GameCenterNewFragment> {
    private final Provider<GameCenterNewPresenter> mPresenterProvider;

    public GameCenterNewFragment_MembersInjector(Provider<GameCenterNewPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<GameCenterNewFragment> create(Provider<GameCenterNewPresenter> provider) {
        return new GameCenterNewFragment_MembersInjector(provider);
    }

    public void injectMembers(GameCenterNewFragment gameCenterNewFragment) {
        BaseFragment_MembersInjector.injectMPresenter(gameCenterNewFragment, this.mPresenterProvider.get());
    }
}
