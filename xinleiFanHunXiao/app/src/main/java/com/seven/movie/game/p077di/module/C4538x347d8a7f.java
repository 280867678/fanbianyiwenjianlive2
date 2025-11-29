package com.seven.movie.game.p077di.module;

import com.seven.movie.game.mvp.contract.GameCenterSecondSmallPicListContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.game.di.module.GameCenterSecondSmallPicListModule_ProvideGameCenterSecondSmallPicListViewFactory */
/* loaded from: classes12.dex */
public final class C4538x347d8a7f implements Factory<GameCenterSecondSmallPicListContract.View> {
    private final GameCenterSecondSmallPicListModule module;

    public C4538x347d8a7f(GameCenterSecondSmallPicListModule gameCenterSecondSmallPicListModule) {
        this.module = gameCenterSecondSmallPicListModule;
    }

    @Override // javax.inject.Provider
    public GameCenterSecondSmallPicListContract.View get() {
        return provideInstance(this.module);
    }

    public static GameCenterSecondSmallPicListContract.View provideInstance(GameCenterSecondSmallPicListModule gameCenterSecondSmallPicListModule) {
        return proxyProvideGameCenterSecondSmallPicListView(gameCenterSecondSmallPicListModule);
    }

    public static C4538x347d8a7f create(GameCenterSecondSmallPicListModule gameCenterSecondSmallPicListModule) {
        return new C4538x347d8a7f(gameCenterSecondSmallPicListModule);
    }

    public static GameCenterSecondSmallPicListContract.View proxyProvideGameCenterSecondSmallPicListView(GameCenterSecondSmallPicListModule gameCenterSecondSmallPicListModule) {
        return (GameCenterSecondSmallPicListContract.View) Preconditions.checkNotNull(gameCenterSecondSmallPicListModule.provideGameCenterSecondSmallPicListView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
