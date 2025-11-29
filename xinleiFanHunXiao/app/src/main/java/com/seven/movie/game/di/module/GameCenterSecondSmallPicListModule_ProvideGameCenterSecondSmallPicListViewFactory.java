package com.seven.movie.game.di.module;

import com.seven.movie.game.mvp.contract.GameCenterSecondSmallPicListContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* loaded from: classes12.dex */
public final class GameCenterSecondSmallPicListModule_ProvideGameCenterSecondSmallPicListViewFactory implements Factory<GameCenterSecondSmallPicListContract.View> {
    private final GameCenterSecondSmallPicListModule module;

    public GameCenterSecondSmallPicListModule_ProvideGameCenterSecondSmallPicListViewFactory(GameCenterSecondSmallPicListModule gameCenterSecondSmallPicListModule) {
        this.module = gameCenterSecondSmallPicListModule;
    }

    @Override // javax.inject.Provider
    public GameCenterSecondSmallPicListContract.View get() {
        return provideInstance(this.module);
    }

    public static GameCenterSecondSmallPicListContract.View provideInstance(GameCenterSecondSmallPicListModule gameCenterSecondSmallPicListModule) {
        return proxyProvideGameCenterSecondSmallPicListView(gameCenterSecondSmallPicListModule);
    }

    public static GameCenterSecondSmallPicListModule_ProvideGameCenterSecondSmallPicListViewFactory create(GameCenterSecondSmallPicListModule gameCenterSecondSmallPicListModule) {
        return new GameCenterSecondSmallPicListModule_ProvideGameCenterSecondSmallPicListViewFactory(gameCenterSecondSmallPicListModule);
    }

    public static GameCenterSecondSmallPicListContract.View proxyProvideGameCenterSecondSmallPicListView(GameCenterSecondSmallPicListModule gameCenterSecondSmallPicListModule) {
        return (GameCenterSecondSmallPicListContract.View) Preconditions.checkNotNull(gameCenterSecondSmallPicListModule.provideGameCenterSecondSmallPicListView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
