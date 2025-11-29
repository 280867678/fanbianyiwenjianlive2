package com.seven.movie.lvideo.p092di.module;

import com.seven.movie.lvideo.mvp.contract.LVHotTopContract;
import com.seven.movie.lvideo.mvp.model.LVHotTopModel;
import dagger.Binds;
import dagger.Module;

@Module
/* renamed from: com.seven.movie.lvideo.di.module.LVHotTopModule */
/* loaded from: classes14.dex */
public abstract class LVHotTopModule {
    @Binds
    abstract LVHotTopContract.Model bindLVHotTopModel(LVHotTopModel lVHotTopModel);
}
