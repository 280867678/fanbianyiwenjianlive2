package com.seven.movie.game.di.module;

import com.seven.movie.game.mvp.contract.GameCenterSecondBigPicListContract$View;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

public final class GameCenterSecondBigPicListModule_ProvideGameCenterSecondBigPicListViewFactory implements Factory<GameCenterSecondBigPicListContract$View> {
    private final GameCenterSecondBigPicListModule module;

    public GameCenterSecondBigPicListModule_ProvideGameCenterSecondBigPicListViewFactory(GameCenterSecondBigPicListModule gameCenterSecondBigPicListModule) {
        this.module = gameCenterSecondBigPicListModule;
    }

    public GameCenterSecondBigPicListContract$View get() {
        return provideInstance(this.module);
    }

    public static GameCenterSecondBigPicListContract$View provideInstance(GameCenterSecondBigPicListModule gameCenterSecondBigPicListModule) {
        return proxyProvideGameCenterSecondBigPicListView(gameCenterSecondBigPicListModule);
    }

    public static GameCenterSecondBigPicListModule_ProvideGameCenterSecondBigPicListViewFactory create(GameCenterSecondBigPicListModule gameCenterSecondBigPicListModule) {
        return new GameCenterSecondBigPicListModule_ProvideGameCenterSecondBigPicListViewFactory(gameCenterSecondBigPicListModule);
    }

    public static GameCenterSecondBigPicListContract$View proxyProvideGameCenterSecondBigPicListView(GameCenterSecondBigPicListModule gameCenterSecondBigPicListModule) {
        return (GameCenterSecondBigPicListContract$View) Preconditions.checkNotNull(gameCenterSecondBigPicListModule.provideGameCenterSecondBigPicListView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
