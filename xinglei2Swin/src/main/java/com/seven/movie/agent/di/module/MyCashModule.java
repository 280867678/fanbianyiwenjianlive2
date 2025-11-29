package com.seven.movie.agent.di.module;

import com.seven.movie.agent.mvp.contract.MyCashContract$Model;
import com.seven.movie.agent.mvp.model.MyCashModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class MyCashModule {
    @Binds
    abstract MyCashContract$Model bindMyCashModel(MyCashModel myCashModel);
}
