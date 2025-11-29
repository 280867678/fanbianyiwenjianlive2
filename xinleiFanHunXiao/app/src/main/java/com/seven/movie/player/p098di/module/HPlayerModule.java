package com.seven.movie.player.p098di.module;

import com.seven.movie.player.mvp.contract.HPlayerContract;
import com.seven.movie.player.mvp.model.HPlayerModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.player.di.module.HPlayerModule */
/* loaded from: classes2.dex */
public abstract class HPlayerModule {
    @Binds
    abstract HPlayerContract.Model bindHPlayerModel(HPlayerModel hPlayerModel);
}
