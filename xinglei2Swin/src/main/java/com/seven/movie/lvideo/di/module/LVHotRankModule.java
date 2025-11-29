package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.LVHotRankContract$Model;
import com.seven.movie.lvideo.mvp.model.LVHotRankModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class LVHotRankModule {
    @Binds
    abstract LVHotRankContract$Model bindLVHotRankModel(LVHotRankModel lVHotRankModel);
}
