package com.seven.movie.home.p079di.module;

import com.seven.movie.home.mvp.contract.ColumnContract;
import com.seven.movie.home.mvp.model.ColumnModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.home.di.module.ColumnModule */
/* loaded from: classes12.dex */
public abstract class ColumnModule {
    @Binds
    abstract ColumnContract.Model bindColumnModel(ColumnModel columnModel);
}
