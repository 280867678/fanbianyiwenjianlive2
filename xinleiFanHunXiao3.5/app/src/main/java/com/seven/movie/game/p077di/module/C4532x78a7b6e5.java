package com.seven.movie.game.p077di.module;

import com.seven.movie.game.mvp.contract.GameCenterHorizontalContract;
import com.seven.movie.game.mvp.model.GameCenterHorizontalModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.game.di.module.GameCenterHorizontalModule_ProvideGameCenterHorizontalModelFactory */
/* loaded from: classes12.dex */
public final class C4532x78a7b6e5 implements Factory<GameCenterHorizontalContract.Model> {
    private final Provider<GameCenterHorizontalModel> modelProvider;
    private final GameCenterHorizontalModule module;

    public C4532x78a7b6e5(GameCenterHorizontalModule gameCenterHorizontalModule, Provider<GameCenterHorizontalModel> provider) {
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

    public static C4532x78a7b6e5 create(GameCenterHorizontalModule gameCenterHorizontalModule, Provider<GameCenterHorizontalModel> provider) {
        return new C4532x78a7b6e5(gameCenterHorizontalModule, provider);
    }

    public static GameCenterHorizontalContract.Model proxyProvideGameCenterHorizontalModel(GameCenterHorizontalModule gameCenterHorizontalModule, GameCenterHorizontalModel gameCenterHorizontalModel) {
        return (GameCenterHorizontalContract.Model) Preconditions.checkNotNull(gameCenterHorizontalModule.provideGameCenterHorizontalModel(gameCenterHorizontalModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
