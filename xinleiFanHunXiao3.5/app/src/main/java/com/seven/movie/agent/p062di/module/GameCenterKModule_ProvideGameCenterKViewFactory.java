package com.seven.movie.agent.p062di.module;

import com.seven.movie.agent.mvp.contract.GameCenterKContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.agent.di.module.GameCenterKModule_ProvideGameCenterKViewFactory */
/* loaded from: classes9.dex */
public final class GameCenterKModule_ProvideGameCenterKViewFactory implements Factory<GameCenterKContract.View> {
    private final GameCenterKModule module;

    public GameCenterKModule_ProvideGameCenterKViewFactory(GameCenterKModule gameCenterKModule) {
        this.module = gameCenterKModule;
    }

    @Override // javax.inject.Provider
    public GameCenterKContract.View get() {
        return provideInstance(this.module);
    }

    public static GameCenterKContract.View provideInstance(GameCenterKModule gameCenterKModule) {
        return proxyProvideGameCenterKView(gameCenterKModule);
    }

    public static GameCenterKModule_ProvideGameCenterKViewFactory create(GameCenterKModule gameCenterKModule) {
        return new GameCenterKModule_ProvideGameCenterKViewFactory(gameCenterKModule);
    }

    public static GameCenterKContract.View proxyProvideGameCenterKView(GameCenterKModule gameCenterKModule) {
        return (GameCenterKContract.View) Preconditions.checkNotNull(gameCenterKModule.provideGameCenterKView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
