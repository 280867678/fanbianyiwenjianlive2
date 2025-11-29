package com.seven.movie.game.p077di.module;

import com.seven.movie.game.mvp.contract.GameCenterSecondBigPicListContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.game.di.module.GameCenterSecondBigPicListModule_ProvideGameCenterSecondBigPicListViewFactory */
/* loaded from: classes12.dex */
public final class C4534x5f43d4f1 implements Factory<GameCenterSecondBigPicListContract.View> {
    private final GameCenterSecondBigPicListModule module;

    public C4534x5f43d4f1(GameCenterSecondBigPicListModule gameCenterSecondBigPicListModule) {
        this.module = gameCenterSecondBigPicListModule;
    }

    @Override // javax.inject.Provider
    public GameCenterSecondBigPicListContract.View get() {
        return provideInstance(this.module);
    }

    public static GameCenterSecondBigPicListContract.View provideInstance(GameCenterSecondBigPicListModule gameCenterSecondBigPicListModule) {
        return proxyProvideGameCenterSecondBigPicListView(gameCenterSecondBigPicListModule);
    }

    public static C4534x5f43d4f1 create(GameCenterSecondBigPicListModule gameCenterSecondBigPicListModule) {
        return new C4534x5f43d4f1(gameCenterSecondBigPicListModule);
    }

    public static GameCenterSecondBigPicListContract.View proxyProvideGameCenterSecondBigPicListView(GameCenterSecondBigPicListModule gameCenterSecondBigPicListModule) {
        return (GameCenterSecondBigPicListContract.View) Preconditions.checkNotNull(gameCenterSecondBigPicListModule.provideGameCenterSecondBigPicListView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
