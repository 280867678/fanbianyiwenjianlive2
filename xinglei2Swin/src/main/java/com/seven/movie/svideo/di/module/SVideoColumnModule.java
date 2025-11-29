package com.seven.movie.svideo.di.module;

import com.seven.movie.svideo.mvp.contract.SVideoColumnContract$Model;
import com.seven.movie.svideo.mvp.model.SVideoColumnModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class SVideoColumnModule {
    @Binds
    abstract SVideoColumnContract$Model bindSVideoColumnModel(SVideoColumnModel sVideoColumnModel);
}
