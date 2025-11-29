package com.seven.movie.player.p098di.module;

import com.seven.movie.player.mvp.contract.LocalPlayerContract;
import com.seven.movie.player.mvp.model.LocalPlayerModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.player.di.module.LocalPlayerModule */
/* loaded from: classes2.dex */
public abstract class LocalPlayerModule {
    @Binds
    abstract LocalPlayerContract.Model bindLocalPlayerModel(LocalPlayerModel localPlayerModel);
}
