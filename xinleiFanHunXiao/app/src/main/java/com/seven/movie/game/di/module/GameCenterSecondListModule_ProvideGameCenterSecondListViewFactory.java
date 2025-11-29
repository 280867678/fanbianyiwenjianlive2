package com.seven.movie.game.di.module;

import com.seven.movie.game.mvp.contract.GameCenterSecondListContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* loaded from: classes12.dex */
public final class GameCenterSecondListModule_ProvideGameCenterSecondListViewFactory implements Factory<GameCenterSecondListContract.View> {
    private final GameCenterSecondListModule module;

    public GameCenterSecondListModule_ProvideGameCenterSecondListViewFactory(GameCenterSecondListModule gameCenterSecondListModule) {
        this.module = gameCenterSecondListModule;
    }

    @Override // javax.inject.Provider
    public GameCenterSecondListContract.View get() {
        return provideInstance(this.module);
    }

    public static GameCenterSecondListContract.View provideInstance(GameCenterSecondListModule gameCenterSecondListModule) {
        return proxyProvideGameCenterSecondListView(gameCenterSecondListModule);
    }

    public static GameCenterSecondListModule_ProvideGameCenterSecondListViewFactory create(GameCenterSecondListModule gameCenterSecondListModule) {
        return new GameCenterSecondListModule_ProvideGameCenterSecondListViewFactory(gameCenterSecondListModule);
    }

    public static GameCenterSecondListContract.View proxyProvideGameCenterSecondListView(GameCenterSecondListModule gameCenterSecondListModule) {
        return (GameCenterSecondListContract.View) Preconditions.checkNotNull(gameCenterSecondListModule.provideGameCenterSecondListView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
