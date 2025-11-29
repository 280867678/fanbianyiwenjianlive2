package com.seven.movie.player.di.module;

import com.seven.movie.player.mvp.contract.HPlayerContract;
import com.seven.movie.player.mvp.model.HPlayerModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes2.dex */
public abstract class HPlayerModule {
    @Binds
    abstract HPlayerContract.Model bindHPlayerModel(HPlayerModel hPlayerModel);
}
