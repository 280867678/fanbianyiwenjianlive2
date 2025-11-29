package com.seven.movie.lvideo.p092di.module;

import com.seven.movie.lvideo.mvp.contract.LVHotRankContract;
import com.seven.movie.lvideo.mvp.model.LVHotRankModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.lvideo.di.module.LVHotRankModule */
/* loaded from: classes14.dex */
public abstract class LVHotRankModule {
    @Binds
    abstract LVHotRankContract.Model bindLVHotRankModel(LVHotRankModel lVHotRankModel);
}
