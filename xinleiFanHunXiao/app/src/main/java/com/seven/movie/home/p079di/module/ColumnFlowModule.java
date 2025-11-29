package com.seven.movie.home.p079di.module;

import com.seven.movie.home.mvp.contract.ColumnFlowContract;
import com.seven.movie.home.mvp.model.ColumnFlowModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.home.di.module.ColumnFlowModule */
/* loaded from: classes11.dex */
public abstract class ColumnFlowModule {
    @Binds
    abstract ColumnFlowContract.Model bindColumnFlowModel(ColumnFlowModel columnFlowModel);
}
