package com.seven.movie.lvideo.di.module;

import com.seven.movie.lvideo.mvp.contract.LVRecommendContract;
import com.seven.movie.lvideo.mvp.model.LVRecommendModel;
import dagger.Binds;
import dagger.Module;

@Module
/* loaded from: classes13.dex */
public abstract class LVRecommendModule {
    @Binds
    abstract LVRecommendContract.Model bindLVRecommendModel(LVRecommendModel lVRecommendModel);
}
