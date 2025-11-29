package com.seven.movie.game.mvp.ui.fragment;

import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.game.mvp.presenter.GameCenterSecondBigPicListPresenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class GameCenterSecondBigPicListFragment_MembersInjector implements MembersInjector<GameCenterSecondBigPicListFragment> {
    private final Provider<GameCenterSecondBigPicListPresenter> mPresenterProvider;

    public GameCenterSecondBigPicListFragment_MembersInjector(Provider<GameCenterSecondBigPicListPresenter> provider) {
        this.mPresenterProvider = provider;
    }

    public static MembersInjector<GameCenterSecondBigPicListFragment> create(Provider<GameCenterSecondBigPicListPresenter> provider) {
        return new GameCenterSecondBigPicListFragment_MembersInjector(provider);
    }

    public void injectMembers(GameCenterSecondBigPicListFragment gameCenterSecondBigPicListFragment) {
        BaseFragment_MembersInjector.injectMPresenter(gameCenterSecondBigPicListFragment, (IPresenter) this.mPresenterProvider.get());
    }
}
