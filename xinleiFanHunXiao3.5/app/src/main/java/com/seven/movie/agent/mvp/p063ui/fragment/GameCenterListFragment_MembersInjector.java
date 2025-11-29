package com.seven.movie.agent.mvp.p063ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.agent.mvp.presenter.GameCenterListPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.agent.mvp.ui.fragment.GameCenterListFragment_MembersInjector */
/* loaded from: classes9.dex */
public final class GameCenterListFragment_MembersInjector implements MembersInjector<GameCenterListFragment> {
    private final Provider<GameCenterListPresenter> mPresenterProvider;

    public GameCenterListFragment_MembersInjector(Provider<GameCenterListPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<GameCenterListFragment> create(Provider<GameCenterListPresenter> provider) {
        return new GameCenterListFragment_MembersInjector(provider);
    }

    public void injectMembers(GameCenterListFragment gameCenterListFragment) {
        BaseFragment_MembersInjector.injectMPresenter(gameCenterListFragment, this.mPresenterProvider.get());
    }
}
