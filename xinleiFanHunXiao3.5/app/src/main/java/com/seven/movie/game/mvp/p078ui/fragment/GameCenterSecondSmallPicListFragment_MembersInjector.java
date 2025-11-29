package com.seven.movie.game.mvp.p078ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.seven.movie.game.mvp.presenter.GameCenterSecondSmallPicListPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

/* renamed from: com.seven.movie.game.mvp.ui.fragment.GameCenterSecondSmallPicListFragment_MembersInjector */
/* loaded from: classes12.dex */
public final class GameCenterSecondSmallPicListFragment_MembersInjector implements MembersInjector<GameCenterSecondSmallPicListFragment> {
    private final Provider<GameCenterSecondSmallPicListPresenter> mPresenterProvider;

    public GameCenterSecondSmallPicListFragment_MembersInjector(Provider<GameCenterSecondSmallPicListPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<GameCenterSecondSmallPicListFragment> create(Provider<GameCenterSecondSmallPicListPresenter> provider) {
        return new GameCenterSecondSmallPicListFragment_MembersInjector(provider);
    }

    public void injectMembers(GameCenterSecondSmallPicListFragment gameCenterSecondSmallPicListFragment) {
        BaseFragment_MembersInjector.injectMPresenter(gameCenterSecondSmallPicListFragment, this.mPresenterProvider.get());
    }
}
