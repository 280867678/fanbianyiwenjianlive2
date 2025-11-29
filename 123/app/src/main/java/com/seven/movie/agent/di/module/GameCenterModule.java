package com.seven.movie.agent.di.module;

import com.seven.movie.agent.mvp.contract.GameCenterContract;
import com.seven.movie.agent.mvp.model.GameCenterModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes8.dex */
public abstract class GameCenterModule {
    @Binds
    abstract GameCenterContract.Model bindGameCenterModel(GameCenterModel gameCenterModel);
}
