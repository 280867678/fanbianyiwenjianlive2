package com.seven.movie.actress.di.module;

import com.seven.movie.actress.mvp.contract.ActressDetailContract$Model;
import com.seven.movie.actress.mvp.model.ActressDetailModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class ActressDetailModule {
    @Binds
    abstract ActressDetailContract$Model bindActressDetailModel(ActressDetailModel actressDetailModel);
}
