package com.seven.movie.agent.p062di.module;

import com.seven.movie.agent.mvp.contract.GameCenterListContract;
import com.seven.movie.agent.mvp.model.GameCenterListModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.agent.di.module.GameCenterListModule */
/* loaded from: classes9.dex */
public abstract class GameCenterListModule {
    @Binds
    abstract GameCenterListContract.Model bindGameCenterListModel(GameCenterListModel gameCenterListModel);
}
