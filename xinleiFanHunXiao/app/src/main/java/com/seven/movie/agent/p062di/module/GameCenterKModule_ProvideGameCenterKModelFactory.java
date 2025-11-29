package com.seven.movie.agent.p062di.module;

import com.seven.movie.agent.mvp.contract.GameCenterKContract;
import com.seven.movie.agent.mvp.model.GameCenterKModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.agent.di.module.GameCenterKModule_ProvideGameCenterKModelFactory */
/* loaded from: classes9.dex */
public final class GameCenterKModule_ProvideGameCenterKModelFactory implements Factory<GameCenterKContract.Model> {
    private final Provider<GameCenterKModel> modelProvider;
    private final GameCenterKModule module;

    public GameCenterKModule_ProvideGameCenterKModelFactory(GameCenterKModule gameCenterKModule, Provider<GameCenterKModel> provider) {
        this.module = gameCenterKModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public GameCenterKContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static GameCenterKContract.Model provideInstance(GameCenterKModule gameCenterKModule, Provider<GameCenterKModel> provider) {
        return proxyProvideGameCenterKModel(gameCenterKModule, provider.get());
    }

    public static GameCenterKModule_ProvideGameCenterKModelFactory create(GameCenterKModule gameCenterKModule, Provider<GameCenterKModel> provider) {
        return new GameCenterKModule_ProvideGameCenterKModelFactory(gameCenterKModule, provider);
    }

    public static GameCenterKContract.Model proxyProvideGameCenterKModel(GameCenterKModule gameCenterKModule, GameCenterKModel gameCenterKModel) {
        return (GameCenterKContract.Model) Preconditions.checkNotNull(gameCenterKModule.provideGameCenterKModel(gameCenterKModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
