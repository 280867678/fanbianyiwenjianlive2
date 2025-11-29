package com.seven.movie.game.p077di.module;

import com.seven.movie.game.mvp.contract.GameCenterSecondListContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.game.di.module.GameCenterSecondListModule_ProvideGameCenterSecondListViewFactory */
/* loaded from: classes12.dex */
public final class C4536x84bacc5 implements Factory<GameCenterSecondListContract.View> {
    private final GameCenterSecondListModule module;

    public C4536x84bacc5(GameCenterSecondListModule gameCenterSecondListModule) {
        this.module = gameCenterSecondListModule;
    }

    @Override // javax.inject.Provider
    public GameCenterSecondListContract.View get() {
        return provideInstance(this.module);
    }

    public static GameCenterSecondListContract.View provideInstance(GameCenterSecondListModule gameCenterSecondListModule) {
        return proxyProvideGameCenterSecondListView(gameCenterSecondListModule);
    }

    public static C4536x84bacc5 create(GameCenterSecondListModule gameCenterSecondListModule) {
        return new C4536x84bacc5(gameCenterSecondListModule);
    }

    public static GameCenterSecondListContract.View proxyProvideGameCenterSecondListView(GameCenterSecondListModule gameCenterSecondListModule) {
        return (GameCenterSecondListContract.View) Preconditions.checkNotNull(gameCenterSecondListModule.provideGameCenterSecondListView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
