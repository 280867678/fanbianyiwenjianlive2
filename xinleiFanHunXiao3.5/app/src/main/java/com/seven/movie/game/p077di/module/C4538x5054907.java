package com.seven.movie.game.p077di.module;

import com.seven.movie.game.mvp.contract.GameCenterSecondSmallPicListContract;
import com.seven.movie.game.mvp.model.GameCenterSecondSmallPicListModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.game.di.module.GameCenterSecondSmallPicListModule_ProvideGameCenterSecondSmallPicListModelFactory */
/* loaded from: classes12.dex */
public final class C4538x5054907 implements Factory<GameCenterSecondSmallPicListContract.Model> {
    private final Provider<GameCenterSecondSmallPicListModel> modelProvider;
    private final GameCenterSecondSmallPicListModule module;

    public C4538x5054907(GameCenterSecondSmallPicListModule gameCenterSecondSmallPicListModule, Provider<GameCenterSecondSmallPicListModel> provider) {
        this.module = gameCenterSecondSmallPicListModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public GameCenterSecondSmallPicListContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static GameCenterSecondSmallPicListContract.Model provideInstance(GameCenterSecondSmallPicListModule gameCenterSecondSmallPicListModule, Provider<GameCenterSecondSmallPicListModel> provider) {
        return proxyProvideGameCenterSecondSmallPicListModel(gameCenterSecondSmallPicListModule, provider.get());
    }

    public static C4538x5054907 create(GameCenterSecondSmallPicListModule gameCenterSecondSmallPicListModule, Provider<GameCenterSecondSmallPicListModel> provider) {
        return new C4538x5054907(gameCenterSecondSmallPicListModule, provider);
    }

    public static GameCenterSecondSmallPicListContract.Model proxyProvideGameCenterSecondSmallPicListModel(GameCenterSecondSmallPicListModule gameCenterSecondSmallPicListModule, GameCenterSecondSmallPicListModel gameCenterSecondSmallPicListModel) {
        return (GameCenterSecondSmallPicListContract.Model) Preconditions.checkNotNull(gameCenterSecondSmallPicListModule.provideGameCenterSecondSmallPicListModel(gameCenterSecondSmallPicListModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
