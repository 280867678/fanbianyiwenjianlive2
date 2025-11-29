package com.seven.movie.agent.p062di.module;

import com.seven.movie.agent.mvp.contract.GameActivityDetailContract;
import com.seven.movie.agent.mvp.model.GameActivityDetailModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.agent.di.module.GameActivityDetailModule_ProvideGameActivityDetailModelFactory */
/* loaded from: classes9.dex */
public final class GameActivityDetailModule_ProvideGameActivityDetailModelFactory implements Factory<GameActivityDetailContract.Model> {
    private final Provider<GameActivityDetailModel> modelProvider;
    private final GameActivityDetailModule module;

    public GameActivityDetailModule_ProvideGameActivityDetailModelFactory(GameActivityDetailModule gameActivityDetailModule, Provider<GameActivityDetailModel> provider) {
        this.module = gameActivityDetailModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public GameActivityDetailContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static GameActivityDetailContract.Model provideInstance(GameActivityDetailModule gameActivityDetailModule, Provider<GameActivityDetailModel> provider) {
        return proxyProvideGameActivityDetailModel(gameActivityDetailModule, provider.get());
    }

    public static GameActivityDetailModule_ProvideGameActivityDetailModelFactory create(GameActivityDetailModule gameActivityDetailModule, Provider<GameActivityDetailModel> provider) {
        return new GameActivityDetailModule_ProvideGameActivityDetailModelFactory(gameActivityDetailModule, provider);
    }

    public static GameActivityDetailContract.Model proxyProvideGameActivityDetailModel(GameActivityDetailModule gameActivityDetailModule, GameActivityDetailModel gameActivityDetailModel) {
        return (GameActivityDetailContract.Model) Preconditions.checkNotNull(gameActivityDetailModule.provideGameActivityDetailModel(gameActivityDetailModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
