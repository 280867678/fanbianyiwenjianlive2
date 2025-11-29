package com.seven.movie.game.di.module;

import com.seven.movie.game.mvp.contract.GameCenterHorizontalContract;
import com.seven.movie.game.mvp.model.GameCenterHorizontalModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* loaded from: classes12.dex */
public final class GameCenterHorizontalModule_ProvideGameCenterHorizontalModelFactory implements Factory<GameCenterHorizontalContract.Model> {
    private final Provider<GameCenterHorizontalModel> modelProvider;
    private final GameCenterHorizontalModule module;

    public GameCenterHorizontalModule_ProvideGameCenterHorizontalModelFactory(GameCenterHorizontalModule gameCenterHorizontalModule, Provider<GameCenterHorizontalModel> provider) {
        this.module = gameCenterHorizontalModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public GameCenterHorizontalContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static GameCenterHorizontalContract.Model provideInstance(GameCenterHorizontalModule gameCenterHorizontalModule, Provider<GameCenterHorizontalModel> provider) {
        return proxyProvideGameCenterHorizontalModel(gameCenterHorizontalModule, provider.get());
    }

    public static GameCenterHorizontalModule_ProvideGameCenterHorizontalModelFactory create(GameCenterHorizontalModule gameCenterHorizontalModule, Provider<GameCenterHorizontalModel> provider) {
        return new GameCenterHorizontalModule_ProvideGameCenterHorizontalModelFactory(gameCenterHorizontalModule, provider);
    }

    public static GameCenterHorizontalContract.Model proxyProvideGameCenterHorizontalModel(GameCenterHorizontalModule gameCenterHorizontalModule, GameCenterHorizontalModel gameCenterHorizontalModel) {
        return (GameCenterHorizontalContract.Model) Preconditions.checkNotNull(gameCenterHorizontalModule.provideGameCenterHorizontalModel(gameCenterHorizontalModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
