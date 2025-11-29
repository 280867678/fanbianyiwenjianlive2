package com.seven.movie.game.di.module;

import com.seven.movie.game.mvp.contract.GameCenterSecondBigPicListContract$Model;
import com.seven.movie.game.mvp.model.GameCenterSecondBigPicListModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class GameCenterSecondBigPicListModule_ProvideGameCenterSecondBigPicListModelFactory implements Factory<GameCenterSecondBigPicListContract$Model> {
    private final Provider<GameCenterSecondBigPicListModel> modelProvider;
    private final GameCenterSecondBigPicListModule module;

    public GameCenterSecondBigPicListModule_ProvideGameCenterSecondBigPicListModelFactory(GameCenterSecondBigPicListModule gameCenterSecondBigPicListModule, Provider<GameCenterSecondBigPicListModel> provider) {
        this.module = gameCenterSecondBigPicListModule;
        this.modelProvider = provider;
    }

    public GameCenterSecondBigPicListContract$Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static GameCenterSecondBigPicListContract$Model provideInstance(GameCenterSecondBigPicListModule gameCenterSecondBigPicListModule, Provider<GameCenterSecondBigPicListModel> provider) {
        return proxyProvideGameCenterSecondBigPicListModel(gameCenterSecondBigPicListModule, (GameCenterSecondBigPicListModel) provider.get());
    }

    public static GameCenterSecondBigPicListModule_ProvideGameCenterSecondBigPicListModelFactory create(GameCenterSecondBigPicListModule gameCenterSecondBigPicListModule, Provider<GameCenterSecondBigPicListModel> provider) {
        return new GameCenterSecondBigPicListModule_ProvideGameCenterSecondBigPicListModelFactory(gameCenterSecondBigPicListModule, provider);
    }

    public static GameCenterSecondBigPicListContract$Model proxyProvideGameCenterSecondBigPicListModel(GameCenterSecondBigPicListModule gameCenterSecondBigPicListModule, GameCenterSecondBigPicListModel gameCenterSecondBigPicListModel) {
        return (GameCenterSecondBigPicListContract$Model) Preconditions.checkNotNull(gameCenterSecondBigPicListModule.provideGameCenterSecondBigPicListModel(gameCenterSecondBigPicListModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
