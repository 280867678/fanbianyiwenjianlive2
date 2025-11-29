package com.seven.movie.lvideo.p092di.module;

import com.seven.movie.lvideo.mvp.contract.LVRecommendContract;
import com.seven.movie.lvideo.mvp.model.LVRecommendModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.lvideo.di.module.LVRecommendModule */
/* loaded from: classes14.dex */
public abstract class LVRecommendModule {
    @Binds
    abstract LVRecommendContract.Model bindLVRecommendModel(LVRecommendModel lVRecommendModel);
}
