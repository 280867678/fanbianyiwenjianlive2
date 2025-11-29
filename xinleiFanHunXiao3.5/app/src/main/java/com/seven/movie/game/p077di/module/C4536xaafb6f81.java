package com.seven.movie.game.p077di.module;

import com.seven.movie.game.mvp.contract.GameCenterSecondListContract;
import com.seven.movie.game.mvp.model.GameCenterSecondListModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.game.di.module.GameCenterSecondListModule_ProvideGameCenterSecondListModelFactory */
/* loaded from: classes12.dex */
public final class C4536xaafb6f81 implements Factory<GameCenterSecondListContract.Model> {
    private final Provider<GameCenterSecondListModel> modelProvider;
    private final GameCenterSecondListModule module;

    public C4536xaafb6f81(GameCenterSecondListModule gameCenterSecondListModule, Provider<GameCenterSecondListModel> provider) {
        this.module = gameCenterSecondListModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public GameCenterSecondListContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static GameCenterSecondListContract.Model provideInstance(GameCenterSecondListModule gameCenterSecondListModule, Provider<GameCenterSecondListModel> provider) {
        return proxyProvideGameCenterSecondListModel(gameCenterSecondListModule, provider.get());
    }

    public static C4536xaafb6f81 create(GameCenterSecondListModule gameCenterSecondListModule, Provider<GameCenterSecondListModel> provider) {
        return new C4536xaafb6f81(gameCenterSecondListModule, provider);
    }

    public static GameCenterSecondListContract.Model proxyProvideGameCenterSecondListModel(GameCenterSecondListModule gameCenterSecondListModule, GameCenterSecondListModel gameCenterSecondListModel) {
        return (GameCenterSecondListContract.Model) Preconditions.checkNotNull(gameCenterSecondListModule.provideGameCenterSecondListModel(gameCenterSecondListModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
