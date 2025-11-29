package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.LVHotContract$Model;
import com.seven.movie.lvideo.mvp.model.LVHotModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class LVHotModule {
    @Binds
    abstract LVHotContract$Model bindLVHotModel(LVHotModel lVHotModel);
}
