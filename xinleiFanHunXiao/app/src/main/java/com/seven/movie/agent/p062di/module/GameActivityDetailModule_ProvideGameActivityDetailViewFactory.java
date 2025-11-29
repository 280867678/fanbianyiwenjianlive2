package com.seven.movie.agent.p062di.module;

import com.seven.movie.agent.mvp.contract.GameActivityDetailContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.agent.di.module.GameActivityDetailModule_ProvideGameActivityDetailViewFactory */
/* loaded from: classes9.dex */
public final class GameActivityDetailModule_ProvideGameActivityDetailViewFactory implements Factory<GameActivityDetailContract.View> {
    private final GameActivityDetailModule module;

    public GameActivityDetailModule_ProvideGameActivityDetailViewFactory(GameActivityDetailModule gameActivityDetailModule) {
        this.module = gameActivityDetailModule;
    }

    @Override // javax.inject.Provider
    public GameActivityDetailContract.View get() {
        return provideInstance(this.module);
    }

    public static GameActivityDetailContract.View provideInstance(GameActivityDetailModule gameActivityDetailModule) {
        return proxyProvideGameActivityDetailView(gameActivityDetailModule);
    }

    public static GameActivityDetailModule_ProvideGameActivityDetailViewFactory create(GameActivityDetailModule gameActivityDetailModule) {
        return new GameActivityDetailModule_ProvideGameActivityDetailViewFactory(gameActivityDetailModule);
    }

    public static GameActivityDetailContract.View proxyProvideGameActivityDetailView(GameActivityDetailModule gameActivityDetailModule) {
        return (GameActivityDetailContract.View) Preconditions.checkNotNull(gameActivityDetailModule.provideGameActivityDetailView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
