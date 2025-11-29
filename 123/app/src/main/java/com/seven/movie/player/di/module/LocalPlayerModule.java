package com.seven.movie.player.di.module;

import com.seven.movie.player.mvp.contract.LocalPlayerContract;
import com.seven.movie.player.mvp.model.LocalPlayerModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes2.dex */
public abstract class LocalPlayerModule {
    @Binds
    abstract LocalPlayerContract.Model bindLocalPlayerModel(LocalPlayerModel localPlayerModel);
}
