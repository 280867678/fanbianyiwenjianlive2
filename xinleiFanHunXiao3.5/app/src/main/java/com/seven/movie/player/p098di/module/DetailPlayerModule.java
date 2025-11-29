package com.seven.movie.player.p098di.module;

import com.seven.movie.player.mvp.contract.DetailPlayerContract;
import com.seven.movie.player.mvp.model.DetailPlayerModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.player.di.module.DetailPlayerModule */
/* loaded from: classes3.dex */
public abstract class DetailPlayerModule {
    @Binds
    abstract DetailPlayerContract.Model bindDetailPlayerModel(DetailPlayerModel detailPlayerModel);
}
