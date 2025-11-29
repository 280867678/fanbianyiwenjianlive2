package com.seven.movie.actress.di.module;

import com.seven.movie.actress.mvp.contract.ActressInfoContract$Model;
import com.seven.movie.actress.mvp.model.ActressInfoModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class ActressInfoModule {
    @Binds
    abstract ActressInfoContract$Model bindActressInfoModel(ActressInfoModel actressInfoModel);
}
