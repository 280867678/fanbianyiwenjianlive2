package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.LVRecommendContract$Model;
import com.seven.movie.lvideo.mvp.model.LVRecommendModel;
import dagger.Binds;
import dagger.Module;

@Module
public abstract class LVRecommendModule {
    @Binds
    abstract LVRecommendContract$Model bindLVRecommendModel(LVRecommendModel lVRecommendModel);
}
