package com.seven.movie.home.di.module;

import com.seven.movie.home.mvp.contract.GroupMoreFlowContract$Model;
import com.seven.movie.home.mvp.model.GroupMoreFlowModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class GroupMoreFlowModule {
    @Binds
    abstract GroupMoreFlowContract$Model bindGroupMoreFlowModel(GroupMoreFlowModel groupMoreFlowModel);
}
