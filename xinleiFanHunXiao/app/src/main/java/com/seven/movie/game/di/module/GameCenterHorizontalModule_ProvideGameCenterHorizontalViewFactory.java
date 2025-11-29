package com.seven.movie.game.di.module;

import com.seven.movie.game.mvp.contract.GameCenterHorizontalContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* loaded from: classes12.dex */
public final class GameCenterHorizontalModule_ProvideGameCenterHorizontalViewFactory implements Factory<GameCenterHorizontalContract.View> {
    private final GameCenterHorizontalModule module;

    public GameCenterHorizontalModule_ProvideGameCenterHorizontalViewFactory(GameCenterHorizontalModule gameCenterHorizontalModule) {
        this.module = gameCenterHorizontalModule;
    }

    @Override // javax.inject.Provider
    public GameCenterHorizontalContract.View get() {
        return provideInstance(this.module);
    }

    public static GameCenterHorizontalContract.View provideInstance(GameCenterHorizontalModule gameCenterHorizontalModule) {
        return proxyProvideGameCenterHorizontalView(gameCenterHorizontalModule);
    }

    public static GameCenterHorizontalModule_ProvideGameCenterHorizontalViewFactory create(GameCenterHorizontalModule gameCenterHorizontalModule) {
        return new GameCenterHorizontalModule_ProvideGameCenterHorizontalViewFactory(gameCenterHorizontalModule);
    }

    public static GameCenterHorizontalContract.View proxyProvideGameCenterHorizontalView(GameCenterHorizontalModule gameCenterHorizontalModule) {
        return (GameCenterHorizontalContract.View) Preconditions.checkNotNull(gameCenterHorizontalModule.provideGameCenterHorizontalView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
