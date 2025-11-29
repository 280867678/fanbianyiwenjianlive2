package com.seven.movie.agent.di.module;

import com.seven.movie.agent.mvp.contract.GameCenterNewContract;
import com.seven.movie.agent.mvp.model.GameCenterNewModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes8.dex */
public abstract class GameCenterNewModule {
    @Binds
    abstract GameCenterNewContract.Model bindGameCenterNewModel(GameCenterNewModel gameCenterNewModel);
}
