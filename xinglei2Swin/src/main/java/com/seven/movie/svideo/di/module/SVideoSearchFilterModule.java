package com.seven.movie.svideo.di.module;

import com.seven.movie.svideo.mvp.contract.SVideoSearchFilterContract$Model;
import com.seven.movie.svideo.mvp.model.SVideoSearchFilterModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class SVideoSearchFilterModule {
    @Binds
    abstract SVideoSearchFilterContract$Model bindSVideoSearchFilterModel(SVideoSearchFilterModel sVideoSearchFilterModel);
}
