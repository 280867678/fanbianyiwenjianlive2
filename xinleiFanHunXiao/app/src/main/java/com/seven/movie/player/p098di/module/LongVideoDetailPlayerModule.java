package com.seven.movie.player.p098di.module;

import com.seven.movie.player.mvp.contract.LongVideoDetailPlayerContract;
import com.seven.movie.player.mvp.model.LongVideoDetailPlayerModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.player.di.module.LongVideoDetailPlayerModule */
/* loaded from: classes2.dex */
public abstract class LongVideoDetailPlayerModule {
    @Binds
    abstract LongVideoDetailPlayerContract.Model bindLongVideoDetailPlayerModel(LongVideoDetailPlayerModel longVideoDetailPlayerModel);
}
