package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.LongVideoContract$Model;
import com.seven.movie.lvideo.mvp.model.LongVideoModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class LongVideoModule {
    @Binds
    abstract LongVideoContract$Model bindLongVideoModel(LongVideoModel longVideoModel);
}
