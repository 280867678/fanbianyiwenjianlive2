package com.seven.movie.lvideo.p092di.module;

import com.seven.movie.lvideo.mvp.contract.LVHotContract;
import com.seven.movie.lvideo.mvp.model.LVHotModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.lvideo.di.module.LVHotModule */
/* loaded from: classes13.dex */
public abstract class LVHotModule {
    @Binds
    abstract LVHotContract.Model bindLVHotModel(LVHotModel lVHotModel);
}
