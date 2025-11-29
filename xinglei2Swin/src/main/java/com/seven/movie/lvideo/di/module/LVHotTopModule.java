package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.LVHotTopContract$Model;
import com.seven.movie.lvideo.mvp.model.LVHotTopModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class LVHotTopModule {
    @Binds
    abstract LVHotTopContract$Model bindLVHotTopModel(LVHotTopModel lVHotTopModel);
}
