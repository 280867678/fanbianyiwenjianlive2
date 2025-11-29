package com.seven.movie.agent.p062di.module;

import com.seven.movie.agent.mvp.contract.GameCenterNewContract;
import com.seven.movie.agent.mvp.model.GameCenterNewModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.agent.di.module.GameCenterNewModule */
/* loaded from: classes9.dex */
public abstract class GameCenterNewModule {
    @Binds
    abstract GameCenterNewContract.Model bindGameCenterNewModel(GameCenterNewModel gameCenterNewModel);
}
