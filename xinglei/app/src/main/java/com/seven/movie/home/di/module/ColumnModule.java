package com.seven.movie.home.di.module;

import com.seven.movie.home.mvp.contract.ColumnContract;
import com.seven.movie.home.mvp.model.ColumnModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes11.dex */
public abstract class ColumnModule {
    @Binds
    abstract ColumnContract.Model bindColumnModel(ColumnModel columnModel);
}
