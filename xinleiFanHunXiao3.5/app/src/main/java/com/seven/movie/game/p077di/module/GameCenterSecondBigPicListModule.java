package com.seven.movie.game.p077di.module;

import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.game.mvp.contract.GameCenterSecondBigPicListContract;
import com.seven.movie.game.mvp.model.GameCenterSecondBigPicListModel;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\b\u0010\t\u001a\u00020\u0003H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m104d2 = {"Lcom/seven/movie/game/di/module/GameCenterSecondBigPicListModule;", "", "view", "Lcom/seven/movie/game/mvp/contract/GameCenterSecondBigPicListContract$View;", "(Lcom/seven/movie/game/mvp/contract/GameCenterSecondBigPicListContract$View;)V", "provideGameCenterSecondBigPicListModel", "Lcom/seven/movie/game/mvp/contract/GameCenterSecondBigPicListContract$Model;", "model", "Lcom/seven/movie/game/mvp/model/GameCenterSecondBigPicListModel;", "provideGameCenterSecondBigPicListView", "module_game_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@Module
/* renamed from: com.seven.movie.game.di.module.GameCenterSecondBigPicListModule */
/* loaded from: classes12.dex */
public final class GameCenterSecondBigPicListModule {
    private final GameCenterSecondBigPicListContract.View view;

    @FragmentScope
    @Provides
    @NotNull
    public final GameCenterSecondBigPicListContract.Model provideGameCenterSecondBigPicListModel(@NotNull GameCenterSecondBigPicListModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model;
    }

    public GameCenterSecondBigPicListModule(@NotNull GameCenterSecondBigPicListContract.View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
    }

    @FragmentScope
    @Provides
    @NotNull
    public final GameCenterSecondBigPicListContract.View provideGameCenterSecondBigPicListView() {
        return this.view;
    }
}
