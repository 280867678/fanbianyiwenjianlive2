package com.seven.movie.home.di.module;

import com.seven.movie.home.mvp.contract.ColumnFlowContract$Model;
import com.seven.movie.home.mvp.model.ColumnFlowModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class ColumnFlowModule {
    @Binds
    abstract ColumnFlowContract$Model bindColumnFlowModel(ColumnFlowModel columnFlowModel);
}
