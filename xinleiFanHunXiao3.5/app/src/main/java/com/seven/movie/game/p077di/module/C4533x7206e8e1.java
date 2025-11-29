package com.seven.movie.game.p077di.module;

import com.seven.movie.game.mvp.contract.GameCenterHorizontalContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.game.di.module.GameCenterHorizontalModule_ProvideGameCenterHorizontalViewFactory */
/* loaded from: classes12.dex */
public final class C4533x7206e8e1 implements Factory<GameCenterHorizontalContract.View> {
    private final GameCenterHorizontalModule module;

    public C4533x7206e8e1(GameCenterHorizontalModule gameCenterHorizontalModule) {
        this.module = gameCenterHorizontalModule;
    }

    @Override // javax.inject.Provider
    public GameCenterHorizontalContract.View get() {
        return provideInstance(this.module);
    }

    public static GameCenterHorizontalContract.View provideInstance(GameCenterHorizontalModule gameCenterHorizontalModule) {
        return proxyProvideGameCenterHorizontalView(gameCenterHorizontalModule);
    }

    public static C4533x7206e8e1 create(GameCenterHorizontalModule gameCenterHorizontalModule) {
        return new C4533x7206e8e1(gameCenterHorizontalModule);
    }

    public static GameCenterHorizontalContract.View proxyProvideGameCenterHorizontalView(GameCenterHorizontalModule gameCenterHorizontalModule) {
        return (GameCenterHorizontalContract.View) Preconditions.checkNotNull(gameCenterHorizontalModule.provideGameCenterHorizontalView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
